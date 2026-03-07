package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.core.KeyValue;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.CombinationRecordCreateReqDTO;
import com.frank.cloud.module.api.dto.CombinationValidateJoinRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionCombinationActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionCombinationProductDO;
import com.frank.cloud.module.promotion.entity.PromotionCombinationRecordDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationRecordReqPageVO;

import javax.annotation.Nullable;
import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface PromotionCombinationRecordService {

    /**
     * 创建拼团记录
     *
     * @param reqDTO 创建拼团记录信息
     * @return 拼团记录
     */
    PromotionCombinationRecordDO createCombinationRecord(CombinationRecordCreateReqDTO reqDTO);

    /**
     * 【拼团活动】获取拼团记录数量 Map
     *
     * @param activityIds 活动记录 Ids
     * @param status      拼团状态，允许空
     * @param headId      团长 Id，允许空。目的 headId 设置为 {@link PromotionCombinationRecordDO#HEAD_ID_GROUP} 时，可以设置为空
     * @return 拼团记录数量 Map
     */
    Map<Long, Integer> getCombinationRecordCountMapByActivity(Collection<Long> activityIds, @Nullable Integer status, @Nullable Long headId);

    /**
     * 获取拼团记录分页列表
     *
     * @param pageVO 拼团记录分页请求
     * @return 拼团记录分页列表
     */
    PageResult<PromotionCombinationRecordDO> getCombinationRecordPage(@Valid PromotionCombinationRecordReqPageVO pageVO);

    /**
     * 查询用户拼团记录（去重），即查询会员表中的用户有多少人参与过拼团活动，每个人只统计一次
     *
     * @return 参加过拼团的用户人数
     */
    Long getCombinationUserCount();

    /**
     * 获取拼团记录数量
     *
     * @param status       拼团状态，允许为空
     * @param virtualGroup 是否虚拟成团，允许为空
     * @param headId       团长 Id，允许空。目的 headId 设置为 {@link PromotionCombinationRecordDO#HEAD_ID_GROUP} 时，可以设置为空
     * @return 拼团记录数量
     */
    Long getCombinationRecordCount(@Nullable Integer status, @Nullable Boolean virtualGroup, Long headId);

    /**
     * 获取指定团长 Id 的拼团记录
     *
     * @param headId 团长 Id
     * @return 拼团记录列表
     */
    List<PromotionCombinationRecordDO> getCombinationRecordListByHeadId(Long headId);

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
    KeyValue<PromotionCombinationActivityDO, PromotionCombinationProductDO> validateCombinationRecord(Long userId, Long activityId, Long headId, Long skuId, Integer count);

    /**
     * 获取拼团记录
     *
     * @param userId  用户 Id
     * @param orderId 订单编号
     * @return 拼团记录
     */
    PromotionCombinationRecordDO getCombinationRecord(Long userId, Long orderId);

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
    CombinationValidateJoinRespDTO validateJoinCombination(Long userId, Long activityId, Long headId, Long skuId, Integer count);
}
