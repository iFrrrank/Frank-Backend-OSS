package com.frank.cloud.module.pay.service.impl;

import cn.hutool.extra.spring.SpringUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.PayRefundCreateReqDTO;
import com.frank.cloud.module.enums.PayNotifyTypeEnum;
import com.frank.cloud.module.enums.PayOrderStatusEnum;
import com.frank.cloud.module.enums.PayRefundStatusEnum;
import com.frank.cloud.module.pay.entity.PayAppDO;
import com.frank.cloud.module.pay.entity.PayChannelDO;
import com.frank.cloud.module.pay.entity.PayOrderDO;
import com.frank.cloud.module.pay.entity.PayRefundDO;
import com.frank.cloud.module.pay.entity.convert.PayRefundConvert;
import com.frank.cloud.module.pay.entity.vo.PayRefundExportReqVO;
import com.frank.cloud.module.pay.entity.vo.PayRefundPageReqVO;
import com.frank.cloud.module.pay.framework.pay.config.PayProperties;
import com.frank.cloud.module.pay.framework.pay.core.client.PayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.refund.PayRefundRespDTO;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.refund.PayRefundUnifiedReqDTO;
import com.frank.cloud.module.pay.framework.redis.PayNoRedisDAO;
import com.frank.cloud.module.pay.mapper.PayRefundMapper;
import com.frank.cloud.module.pay.service.PayAppService;
import com.frank.cloud.module.pay.service.PayChannelService;
import com.frank.cloud.module.pay.service.PayNotifyService;
import com.frank.cloud.module.pay.service.PayOrderService;
import com.frank.cloud.module.pay.service.PayRefundService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.json.JsonUtils.toJsonString;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CHANNEL_NOT_FOUND;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PAY_ORDER_NOT_FOUND;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PAY_ORDER_REFUND_FAIL_STATUS_ERROR;
import static com.frank.cloud.module.constants.ErrorCodeConstants.REFUND_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.REFUND_HAS_REFUNDING;
import static com.frank.cloud.module.constants.ErrorCodeConstants.REFUND_NOT_FOUND;
import static com.frank.cloud.module.constants.ErrorCodeConstants.REFUND_PRICE_EXCEED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.REFUND_STATUS_IS_NOT_WAITING;

@Slf4j
@Service
@Validated
public class PayRefundServiceImpl implements PayRefundService {

    @Resource
    private PayProperties payProperties;

    @Resource
    private PayNoRedisDAO noRedisDAO;

    @Resource
    private PayRefundMapper refundMapper;

    @Resource
    private PayChannelService channelService;

    @Resource
    private PayAppService appService;

    @Resource
    private PayOrderService orderService;

    @Resource
    private PayNotifyService notifyService;

    /**
     * 创建退款申请
     *
     * @param reqDTO 退款申请请求
     * @return 退款单号
     */
    @Override
    public Long createRefund(PayRefundCreateReqDTO reqDTO) {
        // 1.1 校验 App
        PayAppDO app = appService.validPayApp(reqDTO.getAppKey());
        // 1.2 校验支付订单
        PayOrderDO order = validatePayOrderCanRefund(reqDTO, app.getId());
        // 1.3 校验支付渠道是否有效
        PayChannelDO channel = channelService.validPayChannel(order.getChannelId());
        PayClient<?> client = channelService.getPayClient(channel.getId());
        if (client == null) {
            log.error("[refund][渠道编号({}) 找不到对应的支付客户端]", channel.getId());
            throw exception(CHANNEL_NOT_FOUND);
        }
        // 1.4 校验退款订单是否已经存在
        PayRefundDO refund = refundMapper.selectByAppIdAndMerchantRefundId(app.getId(), reqDTO.getMerchantRefundId());
        if (refund != null) {
            throw exception(REFUND_EXISTS);
        }

        // 2.1 插入退款单
        String no = noRedisDAO.generate(payProperties.getRefundNoPrefix());
        refund = PayRefundConvert.INSTANCE.convert(reqDTO)
                .setNo(no).setAppId(app.getId()).setOrderId(order.getId()).setOrderNo(order.getNo())
                .setChannelId(order.getChannelId()).setChannelCode(order.getChannelCode())
                // 商户相关的字段
                .setNotifyUrl(app.getRefundNotifyUrl())
                // 渠道相关字段
                .setChannelOrderNo(order.getChannelOrderNo())
                // 退款相关字段
                .setStatus(PayRefundStatusEnum.WAITING.getStatus())
                .setPayPrice(order.getPrice()).setRefundPrice(reqDTO.getPrice());
        refundMapper.insert(refund);
        try {
            // 2.2 向渠道发起退款申请
            PayRefundUnifiedReqDTO unifiedReqDTO = new PayRefundUnifiedReqDTO()
                    .setPayPrice(order.getPrice())
                    .setRefundPrice(reqDTO.getPrice())
                    .setOutTradeNo(order.getNo())
                    .setOutRefundNo(refund.getNo())
                    .setNotifyUrl(genChannelRefundNotifyUrl(channel))
                    .setReason(reqDTO.getReason());
            PayRefundRespDTO refundRespDTO = client.unifiedRefund(unifiedReqDTO);
            // 2.3 处理退款返回
            getSelf().notifyRefund(channel, refundRespDTO);
        } catch (Throwable e) {
            // 注意：这里仅打印异常，不进行抛出。
            // 原因是：虽然调用支付渠道进行退款发生异常（网络请求超时），实际退款成功。这个结果，后续通过退款回调、或者退款轮询补偿可以拿到。
            // 最终，在异常的情况下，支付中心会异步回调业务的退款回调接口，提供退款结果
            log.error("[createPayRefund][退款 id({}) requestDTO({}) 发生异常]", refund.getId(), reqDTO, e);
        }

        // 返回退款编号
        return refund.getId();
    }

    /**
     * 获取指定支付应用的退款数量
     *
     * @param appId 支付应用 Id
     * @return 退款数量
     */
    @Override
    public Long getRefundCountByAppId(Long appId) {
        return refundMapper.selectCountByAppId(appId);
    }

    /**
     * 支付渠道的退款通知
     *
     * @param channelId 支付渠道 Id
     * @param notify    通知
     */
    @Override
    public void notifyRefund(Long channelId, PayRefundRespDTO notify) {
        // 校验支付渠道是否有效
        PayChannelDO channel = channelService.validPayChannel(channelId);
        // TODO: 更新退款订单
        // TenantUtils.execute(channel.getTenantId(), () -> getSelf().notifyRefund(channel, notify));
    }

    /**
     * 通知并更新订单的退款结果
     *
     * @param channel 支付渠道
     * @param notify  通知
     */
    // 注意，如果是方法内调用该方法，需要通过 getSelf().notifyRefund(channel, notify) 调用，否则事务不生效
    @Transactional(rollbackFor = Exception.class)
    public void notifyRefund(PayChannelDO channel, PayRefundRespDTO notify) {
        // 情况一：退款成功
        if (PayRefundStatusEnum.isSuccess(notify.getStatus())) {
            notifyRefundSuccess(channel, notify);
            return;
        }
        // 情况二：退款失败
        if (PayRefundStatusEnum.isFailure(notify.getStatus())) {
            notifyRefundFailure(channel, notify);
        }
    }

    /**
     * 获取退款订单
     *
     * @param id 订单号
     * @return 退款订单
     */
    @Override
    public PayRefundDO getRefund(Long id) {
        return refundMapper.selectById(id);
    }

    /**
     * 获取退款订单
     *
     * @param no 外部退款单号
     * @return 退款订单
     */
    @Override
    public PayRefundDO getRefundByNo(String no) {
        return refundMapper.selectByNo(no);
    }

    /**
     * 获取退款订单分页列表
     *
     * @param pageVO 退款订单分页请求
     * @return 退款订单分页列表
     */
    @Override
    public PageResult<PayRefundDO> getRefundPage(PayRefundPageReqVO pageVO) {
        return refundMapper.selectPage(pageVO);
    }

    /**
     * 获取退款订单列表
     *
     * @param exportReqVO 导出退款订单
     * @return 退款订单列表
     */
    @Override
    public List<PayRefundDO> getRefundList(PayRefundExportReqVO exportReqVO) {
        return refundMapper.selectList(exportReqVO);
    }

    /**
     * 校验支付订单是否可以退款
     *
     * @param reqDTO 退款申请信息
     * @return 支付订单
     */
    private PayOrderDO validatePayOrderCanRefund(PayRefundCreateReqDTO reqDTO, Long appId) {
        PayOrderDO order = orderService.getOrder(appId, reqDTO.getMerchantOrderId());
        if (order == null) {
            throw exception(PAY_ORDER_NOT_FOUND);
        }
        // 校验状态，必须是已支付、或者已退款
        if (!PayOrderStatusEnum.isSuccessOrRefund(order.getStatus())) {
            throw exception(PAY_ORDER_REFUND_FAIL_STATUS_ERROR);
        }

        // 校验金额，退款金额不能大于原定的金额
        if (reqDTO.getPrice() + order.getRefundPrice() > order.getPrice()) {
            throw exception(REFUND_PRICE_EXCEED);
        }
        // 是否有退款中的订单
        if (refundMapper.selectCountByAppIdAndOrderId(appId, order.getId(), PayRefundStatusEnum.WAITING.getStatus()) > 0) {
            throw exception(REFUND_HAS_REFUNDING);
        }
        return order;
    }

    /**
     * 根据支付渠道编码，生成支付渠道的回调地址
     *
     * @param channel 支付渠道
     * @return 支付渠道的回调地址：配置地址 + "/" + channel id
     */
    private String genChannelRefundNotifyUrl(PayChannelDO channel) {
        return payProperties.getRefundNotifyUrl() + "/" + channel.getId();
    }

    /**
     * 退款成功
     *
     * @param channel 退款渠道
     * @param notify  退款通知
     */
    private void notifyRefundSuccess(PayChannelDO channel, PayRefundRespDTO notify) {
        // 1.1 查询 PayRefundDO
        PayRefundDO refund = refundMapper.selectByAppIdAndNo(channel.getAppId(), notify.getOutRefundNo());
        if (refund == null) {
            throw exception(REFUND_NOT_FOUND);
        }
        if (PayRefundStatusEnum.isSuccess(refund.getStatus())) { // 如果已经是成功，直接返回，不用重复更新
            log.info("[notifyRefundSuccess][退款订单({}) 已经是退款成功，无需更新]", refund.getId());
            return;
        }
        if (!PayRefundStatusEnum.WAITING.getStatus().equals(refund.getStatus())) {
            throw exception(REFUND_STATUS_IS_NOT_WAITING);
        }
        // 1.2 更新 PayRefundDO
        PayRefundDO updateRefundObj = new PayRefundDO()
                .setSuccessTime(notify.getSuccessTime())
                .setChannelRefundNo(notify.getChannelRefundNo())
                .setStatus(PayRefundStatusEnum.SUCCESS.getStatus())
                .setChannelNotifyData(toJsonString(notify));
        int updateCounts = refundMapper.updateByIdAndStatus(refund.getId(), refund.getStatus(), updateRefundObj);
        if (updateCounts == 0) { // 校验状态，必须是等待状态
            throw exception(REFUND_STATUS_IS_NOT_WAITING);
        }
        log.info("[notifyRefundSuccess][退款订单({}) 更新为退款成功]", refund.getId());

        // 2. 更新订单
        orderService.updateOrderRefundPrice(refund.getOrderId(), refund.getRefundPrice());

        // 3. 插入退款通知记录
        notifyService.createPayNotifyTask(PayNotifyTypeEnum.REFUND.getType(), refund.getId());
    }

    /**
     * 退款失败
     *
     * @param channel 退款渠道
     * @param notify  退款通知
     */
    private void notifyRefundFailure(PayChannelDO channel, PayRefundRespDTO notify) {
        // 1.1 查询 PayRefundDO
        PayRefundDO refund = refundMapper.selectByAppIdAndNo(channel.getAppId(), notify.getOutRefundNo());
        if (refund == null) {
            throw exception(REFUND_NOT_FOUND);
        }
        if (PayRefundStatusEnum.isFailure(refund.getStatus())) { // 如果已经是成功，直接返回，不用重复更新
            log.info("[notifyRefundSuccess][退款订单({}) 已经是退款关闭，无需更新]", refund.getId());
            return;
        }
        if (!PayRefundStatusEnum.WAITING.getStatus().equals(refund.getStatus())) {
            throw exception(REFUND_STATUS_IS_NOT_WAITING);
        }
        // 1.2 更新 PayRefundDO
        PayRefundDO updateRefundObj = new PayRefundDO()
                .setChannelRefundNo(notify.getChannelRefundNo())
                .setStatus(PayRefundStatusEnum.FAILURE.getStatus())
                .setChannelNotifyData(toJsonString(notify))
                .setChannelErrorCode(notify.getChannelErrorCode()).setChannelErrorMsg(notify.getChannelErrorMsg());
        int updateCounts = refundMapper.updateByIdAndStatus(refund.getId(), refund.getStatus(), updateRefundObj);
        if (updateCounts == 0) { // 校验状态，必须是等待状态
            throw exception(REFUND_STATUS_IS_NOT_WAITING);
        }
        log.info("[notifyRefundFailure][退款订单({}) 更新为退款失败]", refund.getId());

        // 2. 插入退款通知记录
        notifyService.createPayNotifyTask(PayNotifyTypeEnum.REFUND.getType(), refund.getId());
    }

    /**
     * 获取自身的代理对象，解决 AOP 生效问题
     *
     * @return 自己
     */
    private PayRefundServiceImpl getSelf() {
        return SpringUtil.getBean(getClass());
    }
}
