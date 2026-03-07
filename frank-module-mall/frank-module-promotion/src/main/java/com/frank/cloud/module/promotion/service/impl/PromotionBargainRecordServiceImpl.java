package com.frank.cloud.module.promotion.service.impl;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.BargainValidateJoinRespDTO;
import com.frank.cloud.module.enums.BargainRecordStatusEnum;
import com.frank.cloud.module.promotion.entity.PromotionBargainActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionBargainRecordDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainRecordPageReqVO;
import com.frank.cloud.module.promotion.mapper.PromotionBargainRecordMapper;
import com.frank.cloud.module.promotion.service.PromotionBargainActivityService;
import com.frank.cloud.module.promotion.service.PromotionBargainRecordService;
import org.jetbrains.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BARGAIN_JOIN_RECORD_ALREADY_ORDER;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BARGAIN_JOIN_RECORD_NOT_SUCCESS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BARGAIN_RECORD_NOT_EXISTS;

@Service
public class PromotionBargainRecordServiceImpl implements PromotionBargainRecordService {

    @Resource
    private PromotionBargainRecordMapper bargainRecordMapper;

    @Resource
    private PromotionBargainActivityService bargainActivityService;

    /**
     * 获取砍价人数 Map
     *
     * @param activityIds 砍价活动 Id
     * @param status      砍价记录状态
     * @return 砍价人数 Map
     */
    @Override
    public Map<Long, Integer> getBargainRecordUserCountMap(Collection<Long> activityIds, @Nullable Integer status) {
        return bargainRecordMapper.selectUserCountByActivityIdsAndStatus(activityIds, status);
    }

    /**
     * 获取砍价记录分页列表
     *
     * @param pageVO 砍价记录分页请求
     * @return 砍价记录分页列表
     */
    @Override
    public PageResult<PromotionBargainRecordDO> getBargainRecordPage(PromotionBargainRecordPageReqVO pageVO) {
        return bargainRecordMapper.selectPage(pageVO);
    }

    /**
     * 【下单前】校验是否参与砍价活动
     * 如果校验失败，则抛出业务异常
     *
     * @param userId          用户 Id
     * @param bargainRecordId 砍价活动 Id
     * @param skuId           砍价商品 SKU Id
     * @return 砍价信息
     */
    @Override
    public BargainValidateJoinRespDTO validateJoinBargain(Long userId, Long bargainRecordId, Long skuId) {
        // 1.1 砍价记录不存在
        PromotionBargainRecordDO record = bargainRecordMapper.selectByIdAndUserId(bargainRecordId, userId);
        if (record == null) {
            throw exception(BARGAIN_RECORD_NOT_EXISTS);
        }
        // 1.2 砍价记录未在进行中
        if (ObjUtil.notEqual(record.getStatus(), BargainRecordStatusEnum.SUCCESS.getStatus())) {
            throw exception(BARGAIN_JOIN_RECORD_NOT_SUCCESS);
        }
        // 1.3 砍价记录已经下单
        if (record.getOrderId() != null) {
            throw exception(BARGAIN_JOIN_RECORD_ALREADY_ORDER);
        }

        // 2. 校验砍价活动（包括库存）
        PromotionBargainActivityDO activity = bargainActivityService.validateBargainActivityCanJoin(record.getActivityId());
        Assert.isTrue(Objects.equals(skuId, activity.getSkuId()), "砍价商品不匹配"); // 防御性校验
        return new BargainValidateJoinRespDTO().setActivityId(activity.getId()).setName(activity.getName()).setBargainPrice(record.getBargainPrice());
    }

    /**
     * 更新砍价记录的订单编号
     * 在砍价成功后，用户发起订单后，会记录该订单编号
     *
     * @param id      砍价记录 Id
     * @param orderId 订单编号
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateBargainRecordOrderId(Long id, Long orderId) {
        // 更新失败，说明已经下单
        int updateCount = bargainRecordMapper.updateOrderIdById(id, orderId);
        if (updateCount == 0) {
            throw exception(BARGAIN_JOIN_RECORD_ALREADY_ORDER);
        }
    }
}
