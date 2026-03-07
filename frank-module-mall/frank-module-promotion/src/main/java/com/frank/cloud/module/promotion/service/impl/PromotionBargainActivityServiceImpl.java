package com.frank.cloud.module.promotion.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.module.api.ProductSkuApi;
import com.frank.cloud.module.api.dto.ProductSkuRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionBargainActivityDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionBargainActivityConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainActivityUpdateReqVO;
import com.frank.cloud.module.promotion.mapper.PromotionBargainActivityMapper;
import com.frank.cloud.module.promotion.service.PromotionBargainActivityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Set;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.anyMatch;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BARGAIN_ACTIVITY_DELETE_FAIL_STATUS_NOT_CLOSED_OR_END;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BARGAIN_ACTIVITY_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BARGAIN_ACTIVITY_SPU_CONFLICTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BARGAIN_ACTIVITY_STATUS_CLOSED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BARGAIN_ACTIVITY_STATUS_DISABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BARGAIN_ACTIVITY_STOCK_NOT_ENOUGH;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BARGAIN_ACTIVITY_TIME_END;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SKU_NOT_EXISTS;

@Service
public class PromotionBargainActivityServiceImpl implements PromotionBargainActivityService {

    @Resource
    private PromotionBargainActivityMapper bargainActivityMapper;

    @Resource
    private ProductSkuApi productSkuApi;

    /**
     * 创建砍价活动
     *
     * @param createReqVO 创建砍价活动请求
     * @return 砍价活动 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createBargainActivity(PromotionBargainActivityCreateReqVO createReqVO) {
        // 校验商品 SPU 是否存在是否参加的别的活动
        validateBargainConflict(createReqVO.getSpuId(), null);
        // 校验商品 SKU 是否存在
        validateSku(createReqVO.getSkuId());

        // 插入砍价活动
        PromotionBargainActivityDO activityDO = PromotionBargainActivityConvert.INSTANCE.convert(createReqVO)
                .setTotalStock(createReqVO.getStock())
                .setStatus(CommonStatusEnum.ENABLE.getStatus());
        bargainActivityMapper.insert(activityDO);
        return activityDO.getId();
    }

    /**
     * 更新砍价活动
     *
     * @param updateReqVO 更新砍价活动请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateBargainActivity(PromotionBargainActivityUpdateReqVO updateReqVO) {
        // 校验砍价活动是否存在
        PromotionBargainActivityDO activity = validateBargainActivityExists(updateReqVO.getId());
        // 校验状态
        if (ObjectUtil.equal(activity.getStatus(), CommonStatusEnum.DISABLE.getStatus())) {
            throw exception(BARGAIN_ACTIVITY_STATUS_DISABLE);
        }
        // 校验商品冲突
        validateBargainConflict(updateReqVO.getSpuId(), updateReqVO.getId());
        // 校验商品 SKU 是否存在
        validateSku(updateReqVO.getSkuId());

        // 更新
        PromotionBargainActivityDO updateObj = PromotionBargainActivityConvert.INSTANCE.convert(updateReqVO);
        // 如果更新的库存大于原来的库存，则更新总库存
        if (updateObj.getStock() > activity.getTotalStock()) {
            updateObj.setTotalStock(updateObj.getStock());
        }
        bargainActivityMapper.updateById(updateObj);
    }

    /**
     * 更新砍价活动库存
     * 如果更新失败（库存不足），则抛出业务异常
     *
     * @param id    砍价活动 Id
     * @param count 购买数量（扣减的库存数量）
     */
    @Override
    public void updateBargainActivityStock(Long id, Integer count) {
        if (count < 0) {
            // 更新库存。如果更新失败，则抛出异常
            int updateCount = bargainActivityMapper.updateStock(id, count);
            if (updateCount == 0) {
                throw exception(BARGAIN_ACTIVITY_STOCK_NOT_ENOUGH);
            }
        } else if (count > 0) {
            bargainActivityMapper.updateStock(id, count);
        }
    }

    /**
     * 关闭砍价活动
     *
     * @param id 砍价活动 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void closeBargainActivityById(Long id) {
        // 校验砍价活动是否存在
        PromotionBargainActivityDO activity = validateBargainActivityExists(id);
        if (CommonStatusEnum.isDisable(activity.getStatus())) {
            throw exception(BARGAIN_ACTIVITY_STATUS_DISABLE);
        }

        bargainActivityMapper.updateById(new PromotionBargainActivityDO().setId(id).setStatus(CommonStatusEnum.DISABLE.getStatus()));
    }

    /**
     * 删除砍价活动
     *
     * @param id 砍价活动 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteBargainActivity(Long id) {
        // 校验砍价活动是否存在
        PromotionBargainActivityDO activityDO = validateBargainActivityExists(id);
        // 校验状态
        if (CommonStatusEnum.isEnable(activityDO.getStatus())) {
            throw exception(BARGAIN_ACTIVITY_DELETE_FAIL_STATUS_NOT_CLOSED_OR_END);
        }

        // 删除
        bargainActivityMapper.deleteById(id);
    }

    /**
     * 获取砍价活动
     *
     * @param id 砍价活动 Id
     * @return 砍价活动
     */
    @Override
    public PromotionBargainActivityDO getBargainActivity(Long id) {
        return bargainActivityMapper.selectById(id);
    }

    /**
     * 获取砍价活动分页列表
     *
     * @param pageVO 砍价活动分页请求
     * @return 砍价活动分页列表
     */
    @Override
    public PageResult<PromotionBargainActivityDO> getBargainActivityPage(PromotionBargainActivityPageReqVO pageVO) {
        return bargainActivityMapper.selectPage(pageVO);
    }

    /**
     * 获取砍价活动列表
     *
     * @param ids 砍价活动 Ids
     * @return 砍价活动列表
     */
    @Override
    public List<PromotionBargainActivityDO> getBargainActivityList(Set<Long> ids) {
        return bargainActivityMapper.selectByIds(ids);
    }

    /**
     * 校验砍价活动是否可以参与（发起砍价、下单、帮好友砍价）
     *
     * @param id 砍价活动 Id
     * @return 砍价活动
     */
    @Override
    public PromotionBargainActivityDO validateBargainActivityCanJoin(Long id) {
        PromotionBargainActivityDO activity = bargainActivityMapper.selectById(id);
        if (activity == null) {
            throw exception(BARGAIN_ACTIVITY_NOT_EXISTS);
        }
        if (CommonStatusEnum.isDisable(activity.getStatus())) {
            throw exception(BARGAIN_ACTIVITY_STATUS_CLOSED);
        }
        if (activity.getStock() <= 0) {
            throw exception(BARGAIN_ACTIVITY_STOCK_NOT_ENOUGH);
        }
        if (!LocalDateTimeUtils.isBetween(activity.getStartTime(), activity.getEndTime())) {
            throw exception(BARGAIN_ACTIVITY_TIME_END);
        }
        return activity;
    }

    /**
     * 校验商品 SPU 是否存在是否参加的别的活动
     *
     * @param spuId      商品 SPU Id
     * @param activityId 促销活动 Id
     */
    private void validateBargainConflict(Long spuId, Long activityId) {
        // 查询所有开启的砍价活动
        List<PromotionBargainActivityDO> activityList = bargainActivityMapper.selectListByStatus(CommonStatusEnum.ENABLE.getStatus());
        // 更新时排除自己
        if (activityId != null) {
            activityList.removeIf(item -> ObjectUtil.equal(item.getId(), activityId));
        }
        // 校验商品 SPU 是否参加了其它活动
        if (anyMatch(activityList, activity -> ObjectUtil.equal(activity.getSpuId(), spuId))) {
            throw exception(BARGAIN_ACTIVITY_SPU_CONFLICTS);
        }
    }

    /**
     * 校验商品 SKU 是否存在
     *
     * @param skuId 商品 SKU Id
     */
    private void validateSku(Long skuId) {
        ProductSkuRespDTO sku = productSkuApi.getSku(skuId).getCheckedData();
        if (sku == null) {
            throw exception(SKU_NOT_EXISTS);
        }
    }

    /**
     * 校验砍价活动是否存在
     *
     * @param id 砍价活动 Id
     * @return 砍价活动
     */
    private PromotionBargainActivityDO validateBargainActivityExists(Long id) {
        PromotionBargainActivityDO activityDO = bargainActivityMapper.selectById(id);
        if (activityDO == null) {
            throw exception(BARGAIN_ACTIVITY_NOT_EXISTS);
        }
        return activityDO;
    }
}
