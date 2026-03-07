package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.BargainValidateJoinRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionBargainRecordDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainRecordPageReqVO;

import javax.annotation.Nullable;
import javax.validation.Valid;
import java.util.Collection;
import java.util.Map;

public interface PromotionBargainRecordService {

    /**
     * 获取砍价人数 Map
     *
     * @param activityIds 砍价活动 Id
     * @param status      砍价记录状态
     * @return 砍价人数 Map
     */
    Map<Long, Integer> getBargainRecordUserCountMap(Collection<Long> activityIds, @Nullable Integer status);

    /**
     * 获取砍价记录分页列表
     *
     * @param pageVO 砍价记录分页请求
     * @return 砍价记录分页列表
     */
    PageResult<PromotionBargainRecordDO> getBargainRecordPage(@Valid PromotionBargainRecordPageReqVO pageVO);

    /**
     * 【下单前】校验是否参与砍价活动
     * 如果校验失败，则抛出业务异常
     *
     * @param userId          用户 Id
     * @param bargainRecordId 砍价活动 Id
     * @param skuId           砍价商品 SKU Id
     * @return 砍价信息
     */
    BargainValidateJoinRespDTO validateJoinBargain(Long userId, Long bargainRecordId, Long skuId);

    /**
     * 更新砍价记录的订单编号
     * 在砍价成功后，用户发起订单后，会记录该订单编号
     *
     * @param id      砍价记录 Id
     * @param orderId 订单编号
     */
    void updateBargainRecordOrderId(Long id, Long orderId);
}
