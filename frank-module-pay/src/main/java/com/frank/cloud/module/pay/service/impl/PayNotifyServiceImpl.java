package com.frank.cloud.module.pay.service.impl;

import cn.hutool.core.exceptions.ExceptionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.date.DateUtils;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.module.api.dto.PayOrderNotifyReqDTO;
import com.frank.cloud.module.api.dto.PayRefundNotifyReqDTO;
import com.frank.cloud.module.api.dto.PayTransferNotifyReqDTO;
import com.frank.cloud.module.enums.PayNotifyStatusEnum;
import com.frank.cloud.module.enums.PayNotifyTypeEnum;
import com.frank.cloud.module.pay.entity.PayNotifyLogDO;
import com.frank.cloud.module.pay.entity.PayNotifyTaskDO;
import com.frank.cloud.module.pay.entity.PayOrderDO;
import com.frank.cloud.module.pay.entity.PayRefundDO;
import com.frank.cloud.module.pay.entity.PayTransferDO;
import com.frank.cloud.module.pay.entity.vo.PayNotifyTaskPageReqVO;
import com.frank.cloud.module.pay.framework.redis.PayNotifyLockRedisDAO;
import com.frank.cloud.module.pay.mapper.PayNotifyLogMapper;
import com.frank.cloud.module.pay.mapper.PayNotifyTaskMapper;
import com.frank.cloud.module.pay.service.PayNotifyService;
import com.frank.cloud.module.pay.service.PayOrderService;
import com.frank.cloud.module.pay.service.PayRefundService;
import com.frank.cloud.module.pay.service.PayTransferService;
import com.google.common.annotations.VisibleForTesting;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.frank.cloud.framework.common.util.date.LocalDateTimeUtils.addTime;

@Valid
@Slf4j
@Service
public class PayNotifyServiceImpl implements PayNotifyService {

    @Resource
    private PayNotifyTaskMapper notifyTaskMapper;

    @Resource
    private PayNotifyLogMapper notifyLogMapper;

    /**
     * 通知超时时间，单位：秒
     */
    public static final int NOTIFY_TIMEOUT = 120;
    /**
     * {@link #NOTIFY_TIMEOUT} 的毫秒
     */
    public static final long NOTIFY_TIMEOUT_MILLIS = 120 * DateUtils.SECOND_MILLIS;
    @Resource
    @Lazy
    private PayOrderService orderService;
    @Resource
    @Lazy
    private PayRefundService refundService;
    @Resource
    @Lazy
    private PayTransferService transferService;
    @Resource
    private PayNotifyLockRedisDAO notifyLockCoreRedisDAO;

    /**
     * 获取回调通知
     *
     * @param id 回调通知 Id
     * @return 回调通知
     */
    @Override
    public PayNotifyTaskDO getNotifyTask(Long id) {
        return notifyTaskMapper.selectById(id);
    }

    /**
     * 获取回调日志列表
     *
     * @param taskId 任务 Id
     * @return 日志列表
     */
    @Override
    public List<PayNotifyLogDO> getNotifyLogList(Long taskId) {
        return notifyLogMapper.selectListByTaskId(taskId);
    }

    /**
     * 获取回调通知分页列表
     *
     * @param pageReqVO 回调通知分页请求
     * @return 回调通知分页列表
     */
    @Override
    public PageResult<PayNotifyTaskDO> getNotifyTaskPage(PayNotifyTaskPageReqVO pageReqVO) {
        return notifyTaskMapper.selectPage(pageReqVO);
    }

    /**
     * 创建回调通知任务
     *
     * @param type   类型
     * @param dataId 数据编号
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createPayNotifyTask(Integer type, Long dataId) {
        PayNotifyTaskDO task = new PayNotifyTaskDO().setType(type).setDataId(dataId);
        task.setStatus(PayNotifyStatusEnum.WAITING.getStatus()).setNextNotifyTime(LocalDateTime.now()).setNotifyTimes(0).setMaxNotifyTimes(PayNotifyTaskDO.NOTIFY_FREQUENCY.length + 1);
        // 补充 appId + notifyUrl + merchant* 字段
        if (Objects.equals(task.getType(), PayNotifyTypeEnum.ORDER.getType())) {
            // 不进行非空判断，有问题直接异常
            PayOrderDO order = orderService.getOrder(task.getDataId());
            task.setAppId(order.getAppId()).setNotifyUrl(order.getNotifyUrl()).setMerchantOrderId(order.getMerchantOrderId());
        } else if (Objects.equals(task.getType(), PayNotifyTypeEnum.REFUND.getType())) {
            PayRefundDO refund = refundService.getRefund(task.getDataId());
            task.setAppId(refund.getAppId()).setNotifyUrl(refund.getNotifyUrl()).setMerchantOrderId(refund.getMerchantOrderId()).setMerchantRefundId(refund.getMerchantRefundId());
        } else if (Objects.equals(task.getType(), PayNotifyTypeEnum.TRANSFER.getType())) {
            PayTransferDO transfer = transferService.getTransfer(task.getDataId());
            task.setAppId(transfer.getAppId()).setNotifyUrl(transfer.getNotifyUrl()).setMerchantTransferId(transfer.getMerchantTransferId());
        }

        // 执行插入
        notifyTaskMapper.insert(task);

        // 必须在事务提交后，在发起任务，否则 PayNotifyTaskDO 还没入库，就提前回调接入的业务
        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {

            @Override
            public void afterCommit() {
                // 异步的原因：避免阻塞当前事务，无需等待结果
                getSelf().executeNotifyAsync(task);
            }
        });
    }

    /**
     * 获取自身的代理对象，解决 AOP 生效问题
     *
     * @return 自己
     */
    private PayNotifyServiceImpl getSelf() {
        return SpringUtil.getBean(getClass());
    }

    /**
     * 异步执行单个支付通知
     *
     * @param task 支付通知任务
     */
    @Async
    public void executeNotifyAsync(PayNotifyTaskDO task) {
        executeNotify(task);
    }

    /**
     * 【加锁】执行单个支付通知
     *
     * @param task 通知任务
     */
    public void executeNotify(PayNotifyTaskDO task) {
        // 分布式锁，避免并发问题
        notifyLockCoreRedisDAO.lock(task.getId(), NOTIFY_TIMEOUT_MILLIS, () -> {
            // 校验，当前任务是否已经被通知过
            // 虽然已经通过分布式加锁，但是可能同时满足通知的条件，然后都去获得锁。此时，第一个执行完后，第二个还是能拿到锁，然后会再执行一次。
            // 因此，此处我们通过第 notifyTimes 通知次数是否匹配来判断
            PayNotifyTaskDO dbTask = notifyTaskMapper.selectById(task.getId());
            if (ObjectUtil.notEqual(task.getNotifyTimes(), dbTask.getNotifyTimes())) {
                log.warn("[executeNotifySync][task({})任务被忽略，原因是它的通知不是第 ({}) 次，可能是因为并发执行了]", JsonUtils.toJsonString(task), dbTask.getNotifyTimes());
                return;
            }

            // 执行通知
            getSelf().executeNotify0(dbTask);
        });
    }

    /**
     * 执行通知任务
     *
     * @param task 通知任务
     */
    @Transactional(rollbackFor = Exception.class)
    public void executeNotify0(PayNotifyTaskDO task) {
        // 发起回调
        CommonResult<?> invokeResult = null;
        Throwable invokeException = null;
        try {
            invokeResult = executeNotifyInvoke(task);
        } catch (Throwable e) {
            invokeException = e;
        }

        // 处理结果
        Integer newStatus = processNotifyResult(task, invokeResult, invokeException);

        // 记录 PayNotifyLog 日志
        String response = invokeException != null ? ExceptionUtil.getRootCauseMessage(invokeException) : JsonUtils.toJsonString(invokeResult);
        notifyLogMapper.insert(PayNotifyLogDO.builder().taskId(task.getId()).notifyTimes(task.getNotifyTimes() + 1).status(newStatus).response(response).build());
    }

    /**
     * 执行单个支付任务的 HTTP 调用
     *
     * @param task 通知任务
     * @return HTTP 响应
     */
    private CommonResult<?> executeNotifyInvoke(PayNotifyTaskDO task) {
        // 拼接 body 参数
        Object request;
        if (Objects.equals(task.getType(), PayNotifyTypeEnum.ORDER.getType())) {
            request = PayOrderNotifyReqDTO.builder().merchantOrderId(task.getMerchantOrderId()).payOrderId(task.getDataId()).build();
        } else if (Objects.equals(task.getType(), PayNotifyTypeEnum.REFUND.getType())) {
            request = PayRefundNotifyReqDTO.builder().merchantOrderId(task.getMerchantOrderId()).merchantRefundId(task.getMerchantRefundId()).payRefundId(task.getDataId()).build();
        } else if (Objects.equals(task.getType(), PayNotifyTypeEnum.TRANSFER.getType())) {
            request = PayTransferNotifyReqDTO.builder().merchantTransferId(task.getMerchantTransferId()).payTransferId(task.getDataId()).build();
        } else {
            throw new RuntimeException("未知的通知任务类型：" + JsonUtils.toJsonString(task));
        }
        // 拼接 header 参数
        Map<String, String> headers = new HashMap<>();
        // TenantUtils.addTenantHeader(headers, task.getTenantId());

        // 发起请求
        try (HttpResponse response = HttpUtil.createPost(task.getNotifyUrl()).body(JsonUtils.toJsonString(request)).addHeaders(headers).timeout((int) NOTIFY_TIMEOUT_MILLIS).execute()) {
            // 解析结果
            return JsonUtils.parseObject(response.body(), CommonResult.class);
        }
    }

    /**
     * 处理并更新通知结果
     *
     * @param task            通知任务
     * @param invokeResult    通知结果
     * @param invokeException 通知异常
     * @return 最终任务的状态
     */
    @VisibleForTesting
    Integer processNotifyResult(PayNotifyTaskDO task, CommonResult<?> invokeResult, Throwable invokeException) {
        // 设置通用的更新 PayNotifyTaskDO 的字段
        PayNotifyTaskDO updateTask = new PayNotifyTaskDO().setId(task.getId()).setLastExecuteTime(LocalDateTime.now()).setNotifyTimes(task.getNotifyTimes() + 1);

        // 情况一：调用成功
        if (invokeResult != null && invokeResult.isSuccess()) {
            updateTask.setStatus(PayNotifyStatusEnum.SUCCESS.getStatus());
            notifyTaskMapper.updateById(updateTask);
            return updateTask.getStatus();
        }

        // 情况二：调用失败、调用异常
        // 2.1 超过最大回调次数
        if (updateTask.getNotifyTimes() >= PayNotifyTaskDO.NOTIFY_FREQUENCY.length) {
            updateTask.setStatus(PayNotifyStatusEnum.FAILURE.getStatus());
            notifyTaskMapper.updateById(updateTask);
            return updateTask.getStatus();
        }
        // 2.2 未超过最大回调次数
        updateTask.setNextNotifyTime(addTime(Duration.ofSeconds(PayNotifyTaskDO.NOTIFY_FREQUENCY[updateTask.getNotifyTimes()])));
        updateTask.setStatus(invokeException != null ? PayNotifyStatusEnum.REQUEST_FAILURE.getStatus() : PayNotifyStatusEnum.REQUEST_SUCCESS.getStatus());
        notifyTaskMapper.updateById(updateTask);
        return updateTask.getStatus();
    }
}
