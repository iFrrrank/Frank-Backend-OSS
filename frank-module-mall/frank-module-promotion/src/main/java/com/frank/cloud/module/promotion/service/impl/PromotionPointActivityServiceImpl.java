package com.frank.cloud.module.promotion.service.impl;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.ProductSkuApi;
import com.frank.cloud.module.api.ProductSpuApi;
import com.frank.cloud.module.api.dto.PointValidateJoinRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionPointActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionPointProductDO;
import com.frank.cloud.module.promotion.mapper.PromotionPointActivityMapper;
import com.frank.cloud.module.promotion.mapper.PromotionPointProductMapper;
import com.frank.cloud.module.promotion.service.PromotionPointActivityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.POINT_ACTIVITY_JOIN_ACTIVITY_PRODUCT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.POINT_ACTIVITY_JOIN_ACTIVITY_SINGLE_LIMIT_COUNT_EXCEED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.POINT_ACTIVITY_JOIN_ACTIVITY_STATUS_CLOSED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.POINT_ACTIVITY_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.POINT_ACTIVITY_UPDATE_STOCK_FAIL;

@Service
@Validated
public class PromotionPointActivityServiceImpl implements PromotionPointActivityService {

    @Resource
    private PromotionPointActivityMapper pointActivityMapper;

    @Resource
    private PromotionPointProductMapper pointProductMapper;

    @Resource
    private ProductSpuApi productSpuApi;

    @Resource
    private ProductSkuApi productSkuApi;

    /**
     * 【下单前】校验是否参与积分商城活动
     * 如果校验失败，则抛出业务异常
     *
     * @param activityId 活动 Id
     * @param skuId      SKU Id
     * @param count      扣减的库存数量
     * @return 积分商城商品信息
     */
    @Override
    public PointValidateJoinRespDTO validateJoinPointActivity(Long activityId, Long skuId, Integer count) {
        // 1. 校验积分商城活动是否存在
        PromotionPointActivityDO activity = validatePointActivityExists(activityId);
        if (CommonStatusEnum.isDisable(activity.getStatus())) {
            throw exception(POINT_ACTIVITY_JOIN_ACTIVITY_STATUS_CLOSED);
        }

        // 2.1 校验积分商城商品是否存在
        PromotionPointProductDO product = pointProductMapper.selectListByActivityIdAndSkuId(activityId, skuId);
        if (product == null) {
            throw exception(POINT_ACTIVITY_JOIN_ACTIVITY_PRODUCT_NOT_EXISTS);
        }
        // 2.2 超过单次购买限制
        if (count > product.getCount()) {
            throw exception(POINT_ACTIVITY_JOIN_ACTIVITY_SINGLE_LIMIT_COUNT_EXCEED);
        }
        // 2.2 校验库存是否充足
        if (count > product.getStock()) {
            throw exception(POINT_ACTIVITY_UPDATE_STOCK_FAIL);
        }
        return BeanUtils.toBean(product, PointValidateJoinRespDTO.class);
    }

    /**
     * 更新积分商城商品库存（减少）
     *
     * @param id    活动 Id
     * @param skuId SKU Id
     * @param count 扣减的库存数量（正数）
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePointStockDecr(Long id, Long skuId, Integer count) {
        // 1.1 校验活动库存是否充足
        PromotionPointActivityDO activity = validatePointActivityExists(id);
        if (count > activity.getStock()) {
            throw exception(POINT_ACTIVITY_UPDATE_STOCK_FAIL);
        }
        // 1.2 校验商品库存是否充足
        PromotionPointProductDO product = pointProductMapper.selectListByActivityIdAndSkuId(id, skuId);
        if (product == null || count > product.getStock()) {
            throw exception(POINT_ACTIVITY_UPDATE_STOCK_FAIL);
        }

        // 2.1 更新活动商品库存
        int updateCount = pointProductMapper.updateStockDecr(product.getId(), count);
        if (updateCount == 0) {
            throw exception(POINT_ACTIVITY_UPDATE_STOCK_FAIL);
        }

        // 2.2 更新活动库存
        updateCount = pointActivityMapper.updateStockDecr(id, count);
        if (updateCount == 0) {
            throw exception(POINT_ACTIVITY_UPDATE_STOCK_FAIL);
        }
    }

    /**
     * 更新积分商城商品库存（增加）
     *
     * @param id    活动 Id
     * @param skuId SKU Id
     * @param count 扣减的库存数量（正数）
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePointStockIncr(Long id, Long skuId, Integer count) {
        PromotionPointProductDO product = pointProductMapper.selectListByActivityIdAndSkuId(id, skuId);
        // 更新活动商品库存
        pointProductMapper.updateStockIncr(product.getId(), count);
        // 更新活动库存
        pointActivityMapper.updateStockIncr(id, count);
    }

    /**
     * 校验积分商场活动是否存在
     *
     * @param id 积分商场活动 Id
     * @return 积分商场活动
     */
    private PromotionPointActivityDO validatePointActivityExists(Long id) {
        PromotionPointActivityDO pointActivityDO = pointActivityMapper.selectById(id);
        if (pointActivityDO == null) {
            throw exception(POINT_ACTIVITY_NOT_EXISTS);
        }
        return pointActivityDO;
    }
}
