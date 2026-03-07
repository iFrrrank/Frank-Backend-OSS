package com.frank.cloud.module.promotion.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.frank.cloud.framework.common.core.KeyValue;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.MemberUserApi;
import com.frank.cloud.module.api.ProductSkuApi;
import com.frank.cloud.module.api.ProductSpuApi;
import com.frank.cloud.module.api.SocialClientApi;
import com.frank.cloud.module.api.dto.CombinationRecordCreateReqDTO;
import com.frank.cloud.module.api.dto.CombinationValidateJoinRespDTO;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.api.dto.ProductSkuRespDTO;
import com.frank.cloud.module.api.dto.ProductSpuRespDTO;
import com.frank.cloud.module.api.dto.SocialWxaSubscribeMessageSendReqDTO;
import com.frank.cloud.module.enums.CombinationRecordStatusEnum;
import com.frank.cloud.module.promotion.entity.PromotionCombinationActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionCombinationProductDO;
import com.frank.cloud.module.promotion.entity.PromotionCombinationRecordDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionCombinationActivityConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationRecordReqPageVO;
import com.frank.cloud.module.promotion.mapper.PromotionCombinationRecordMapper;
import com.frank.cloud.module.promotion.service.PromotionCombinationActivityService;
import com.frank.cloud.module.promotion.service.PromotionCombinationRecordService;
import org.jetbrains.annotations.Nullable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.findFirst;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getSumValue;
import static com.frank.cloud.framework.common.util.date.LocalDateTimeUtils.afterNow;
import static com.frank.cloud.framework.common.util.date.LocalDateTimeUtils.beforeNow;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMBINATION_ACTIVITY_STATUS_DISABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMBINATION_ACTIVITY_UPDATE_STOCK_FAIL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMBINATION_JOIN_ACTIVITY_PRODUCT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMBINATION_RECORD_FAILED_HAVE_JOINED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMBINATION_RECORD_FAILED_SINGLE_LIMIT_COUNT_EXCEED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMBINATION_RECORD_FAILED_TIME_END;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMBINATION_RECORD_FAILED_TIME_NOT_START;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMBINATION_RECORD_FAILED_TOTAL_LIMIT_COUNT_EXCEED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMBINATION_RECORD_HEAD_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMBINATION_RECORD_USER_FULL;
import static com.frank.cloud.module.constants.MessageTemplateConstants.COMBINATION_SUCCESS;

@Service
public class PromotionCombinationRecordServiceImpl implements PromotionCombinationRecordService {

    @Resource
    private PromotionCombinationRecordMapper combinationRecordMapper;

    @Resource
    private PromotionCombinationActivityService combinationActivityService;

    @Resource
    private ProductSkuApi productSkuApi;

    @Resource
    private MemberUserApi memberUserApi;

    @Resource
    private ProductSpuApi productSpuApi;

    @Resource
    public SocialClientApi socialClientApi;

    /**
     * 创建拼团记录
     *
     * @param reqDTO 创建拼团记录信息
     * @return 拼团记录
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public PromotionCombinationRecordDO createCombinationRecord(CombinationRecordCreateReqDTO reqDTO) {
        // 1. 校验拼团活动
        KeyValue<PromotionCombinationActivityDO, PromotionCombinationProductDO> keyValue = validateCombinationRecord(reqDTO.getUserId(),
                reqDTO.getActivityId(), reqDTO.getHeadId(), reqDTO.getSkuId(), reqDTO.getCount());

        // 2. 组合数据创建拼团记录
        MemberUserRespDTO user = memberUserApi.getUser(reqDTO.getUserId()).getCheckedData();
        ProductSpuRespDTO spu = productSpuApi.getSpu(reqDTO.getSpuId()).getCheckedData();
        ProductSkuRespDTO sku = productSkuApi.getSku(reqDTO.getSkuId()).getCheckedData();
        PromotionCombinationRecordDO record = PromotionCombinationActivityConvert.INSTANCE.convert(reqDTO, keyValue.getKey(), user, spu, sku);
        // 2.1. 如果是团长需要设置 headId 为 CombinationRecordDO#HEAD_ID_GROUP
        if (record.getHeadId() == null) {
            record.setStartTime(LocalDateTime.now())
                    .setExpireTime(LocalDateTime.now().plusHours(keyValue.getKey().getLimitDuration()))
                    .setHeadId(PromotionCombinationRecordDO.HEAD_ID_GROUP);
        } else {
            // 2.2.有团长的情况下需要设置开始时间和过期时间为团长的
            PromotionCombinationRecordDO headRecord = combinationRecordMapper.selectByHeadId(record.getHeadId(), CombinationRecordStatusEnum.IN_PROGRESS.getStatus()); // 查询进行中的父拼团
            record.setStartTime(headRecord.getStartTime()).setExpireTime(headRecord.getExpireTime());
        }
        combinationRecordMapper.insert(record);

        // 3. 更新拼团记录
        if (ObjUtil.notEqual(PromotionCombinationRecordDO.HEAD_ID_GROUP, record.getHeadId())) {
            updateCombinationRecordWhenCreate(reqDTO.getHeadId(), keyValue.getKey());
        }
        return record;
    }

    /**
     * 【拼团活动】获取拼团记录数量 Map
     *
     * @param activityIds 活动记录 Ids
     * @param status      拼团状态，允许空
     * @param headId      团长 Id，允许空。目的 headId 设置为 {@link PromotionCombinationRecordDO#HEAD_ID_GROUP} 时，可以设置为空
     * @return 拼团记录数量 Map
     */
    @Override
    public Map<Long, Integer> getCombinationRecordCountMapByActivity(Collection<Long> activityIds, @Nullable Integer status, @Nullable Long headId) {
        return combinationRecordMapper.selectCombinationRecordCountMapByActivityIdAndStatusAndHeadId(activityIds, status, headId);
    }

    /**
     * 获取拼团记录分页列表
     *
     * @param pageVO 拼团记录分页请求
     * @return 拼团记录分页列表
     */
    @Override
    public PageResult<PromotionCombinationRecordDO> getCombinationRecordPage(PromotionCombinationRecordReqPageVO pageVO) {
        return combinationRecordMapper.selectPage(pageVO);
    }

    /**
     * 查询用户拼团记录（去重），即查询会员表中的用户有多少人参与过拼团活动，每个人只统计一次
     *
     * @return 参加过拼团的用户人数
     */
    @Override
    public Long getCombinationUserCount() {
        return combinationRecordMapper.selectUserCount();
    }

    /**
     * 获取拼团记录数量
     *
     * @param status       拼团状态，允许为空
     * @param virtualGroup 是否虚拟成团，允许为空
     * @param headId       团长 Id，允许空。目的 headId 设置为 {@link PromotionCombinationRecordDO#HEAD_ID_GROUP} 时，可以设置为空
     * @return 拼团记录数量
     */
    @Override
    public Long getCombinationRecordCount(@Nullable Integer status, @Nullable Boolean virtualGroup, Long headId) {
        return combinationRecordMapper.selectCountByHeadAndStatusAndVirtualGroup(status, virtualGroup, headId);
    }

    /**
     * 获取指定团长 Id 的拼团记录
     *
     * @param headId 团长 Id
     * @return 拼团记录列表
     */
    @Override
    public List<PromotionCombinationRecordDO> getCombinationRecordListByHeadId(Long headId) {
        return combinationRecordMapper.selectList(PromotionCombinationRecordDO::getHeadId, headId);
    }

    /**
     * 【下单前】校验是否满足拼团活动条件
     * 如果校验失败，则抛出业务异常
     *
     * @param userId     用户 Id
     * @param activityId 活动 Id
     * @param headId     团长 Id
     * @param skuId      SKU Id
     * @param count      下单数量
     */
    @Override
    public KeyValue<PromotionCombinationActivityDO, PromotionCombinationProductDO> validateCombinationRecord(Long userId, Long activityId, Long headId, Long skuId, Integer count) {
        // 1. 校验拼团活动是否存在
        PromotionCombinationActivityDO activity = combinationActivityService.validateCombinationActivityExists(activityId);
        // 1.1 校验活动是否开启
        if (ObjUtil.equal(activity.getStatus(), CommonStatusEnum.DISABLE.getStatus())) {
            throw exception(COMBINATION_ACTIVITY_STATUS_DISABLE);
        }
        // 1.2. 校验活动开始时间
        if (afterNow(activity.getStartTime())) {
            throw exception(COMBINATION_RECORD_FAILED_TIME_NOT_START);
        }
        // 1.3 校验是否超出单次限购数量
        if (count > activity.getSingleLimitCount()) {
            throw exception(COMBINATION_RECORD_FAILED_SINGLE_LIMIT_COUNT_EXCEED);
        }

        // 2. 父拼团是否存在，是否已经满了
        if (headId != null) {
            // 2.1. 查询进行中的父拼团
            PromotionCombinationRecordDO record = combinationRecordMapper.selectByHeadId(headId, CombinationRecordStatusEnum.IN_PROGRESS.getStatus());
            if (record == null) {
                throw exception(COMBINATION_RECORD_HEAD_NOT_EXISTS);
            }
            // 2.2. 校验拼团是否已满
            if (ObjUtil.equal(record.getUserCount(), record.getUserSize())) {
                throw exception(COMBINATION_RECORD_USER_FULL);
            }
            // 2.3 校验拼团是否过期（有父拼团的时候只校验父拼团的过期时间）
            if (beforeNow(record.getExpireTime())) {
                throw exception(COMBINATION_RECORD_FAILED_TIME_END);
            }
        } else {
            // 3. 校验当前活动是否结束(自己是父拼团的时候才校验活动是否结束)
            if (beforeNow(activity.getEndTime())) {
                throw exception(COMBINATION_RECORD_FAILED_TIME_END);
            }
        }

        // 4.1 校验活动商品是否存在
        PromotionCombinationProductDO product = combinationActivityService.selectByActivityIdAndSkuId(activityId, skuId);
        if (product == null) {
            throw exception(COMBINATION_JOIN_ACTIVITY_PRODUCT_NOT_EXISTS);
        }
        // 4.2 校验 SKU 是否存在
        ProductSkuRespDTO sku = productSkuApi.getSku(skuId).getCheckedData();
        if (sku == null) {
            throw exception(COMBINATION_JOIN_ACTIVITY_PRODUCT_NOT_EXISTS);
        }
        // 4.3 校验库存是否充足
        if (count >= sku.getStock()) {
            throw exception(COMBINATION_ACTIVITY_UPDATE_STOCK_FAIL);
        }

        // 6.1 校验是否有拼团记录
        List<PromotionCombinationRecordDO> recordList = combinationRecordMapper.selectListByUserIdAndActivityId(userId, activityId);
        // 取消的订单，不算数
        recordList.removeIf(record -> CombinationRecordStatusEnum.isFailed(record.getStatus()));
        // 如果为空，说明可以参与，直接返回
        if (CollUtil.isEmpty(recordList)) {
            return new KeyValue<>(activity, product);
        }
        // 6.2 校验用户是否有该活动正在进行的拼团
        PromotionCombinationRecordDO inProgressRecord = findFirst(recordList, record -> CombinationRecordStatusEnum.isInProgress(record.getStatus()));
        if (inProgressRecord != null) {
            throw exception(COMBINATION_RECORD_FAILED_HAVE_JOINED);
        }
        // 6.3 校验是否超出总限购数量
        Integer sumValue = getSumValue(recordList, PromotionCombinationRecordDO::getCount, Integer::sum);
        if (sumValue != null && sumValue + count > activity.getTotalLimitCount()) {
            throw exception(COMBINATION_RECORD_FAILED_TOTAL_LIMIT_COUNT_EXCEED);
        }
        return new KeyValue<>(activity, product);
    }

    /**
     * 获取拼团记录
     *
     * @param userId  用户 Id
     * @param orderId 订单编号
     * @return 拼团记录
     */
    @Override
    public PromotionCombinationRecordDO getCombinationRecord(Long userId, Long orderId) {
        return combinationRecordMapper.selectByUserIdAndOrderId(userId, orderId);
    }

    /**
     * 【下单前】校验是否满足拼团活动条件
     * 如果校验失败，则抛出业务异常
     *
     * @param userId     用户 Id
     * @param activityId 活动 Id
     * @param headId     团长 Id
     * @param skuId      SKU Id
     * @param count      下单数量
     * @return 拼团信息
     */
    @Override
    public CombinationValidateJoinRespDTO validateJoinCombination(Long userId, Long activityId, Long headId, Long skuId, Integer count) {
        KeyValue<PromotionCombinationActivityDO, PromotionCombinationProductDO> keyValue = validateCombinationRecord(userId, activityId, headId, skuId, count);
        return new CombinationValidateJoinRespDTO().setActivityId(keyValue.getKey().getId()).setName(keyValue.getKey().getName()).setCombinationPrice(keyValue.getValue().getCombinationPrice());
    }

    /**
     * 当新增拼团时，更新拼团记录的进展
     *
     * @param headId   团长 Id
     * @param activity 砍价活动
     */
    private void updateCombinationRecordWhenCreate(Long headId, PromotionCombinationActivityDO activity) {
        // 1. 团长 + 团员
        List<PromotionCombinationRecordDO> records = getCombinationRecordListByHeadId(headId);
        if (CollUtil.isEmpty(records)) {
            return;
        }
        PromotionCombinationRecordDO headRecord = combinationRecordMapper.selectById(headId);

        // 2. 批量更新记录
        List<PromotionCombinationRecordDO> updateRecords = new ArrayList<>();
        // 加入团长，团长也需要更新
        records.add(headRecord);
        boolean isFull = records.size() >= activity.getUserSize();
        LocalDateTime now = LocalDateTime.now();
        records.forEach(item -> {
            PromotionCombinationRecordDO updateRecord = new PromotionCombinationRecordDO();
            updateRecord.setId(item.getId()).setUserCount(records.size());
            if (isFull) {
                updateRecord.setStatus(CombinationRecordStatusEnum.SUCCESS.getStatus());
                updateRecord.setEndTime(now);
            }
            updateRecords.add(updateRecord);
        });
        Boolean updateSuccess = combinationRecordMapper.updateBatch(updateRecords);

        // 3. 拼团成功发送订阅消息
        if (updateSuccess && isFull) {
            records.forEach(item -> getSelf().sendCombinationResultMessage(item));
        }
    }

    /**
     * 构建并发送模版消息
     *
     * @param record 拼团记录
     */
    @Async
    public void sendCombinationResultMessage(PromotionCombinationRecordDO record) {
        // 构建并发送模版消息
        socialClientApi.sendWxaSubscribeMessage(new SocialWxaSubscribeMessageSendReqDTO()
                .setUserId(record.getUserId()).setUserType(UserTypeEnum.MEMBER.getValue())
                .setTemplateTitle(COMBINATION_SUCCESS)
                .setPage("pages/order/detail?id=" + record.getOrderId()) // 订单详情页
                .addMessage("thing1", "商品拼团活动") // 活动标题
                .addMessage("thing2", "恭喜您拼团成功！我们将尽快为您发货。")).checkError(); // 温馨提示
    }

    /**
     * 获取自身的代理对象，解决 AOP 生效问题
     *
     * @return 自己
     */
    private PromotionCombinationRecordServiceImpl getSelf() {
        return SpringUtil.getBean(getClass());
    }
}
