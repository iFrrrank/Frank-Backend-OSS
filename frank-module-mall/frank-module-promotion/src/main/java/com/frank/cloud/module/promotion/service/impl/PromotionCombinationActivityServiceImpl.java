package com.frank.cloud.module.promotion.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.api.ProductSkuApi;
import com.frank.cloud.module.api.ProductSpuApi;
import com.frank.cloud.module.api.dto.ProductSkuRespDTO;
import com.frank.cloud.module.api.dto.ProductSpuRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionCombinationActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionCombinationProductDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionCombinationActivityConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityUpdateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationProductBaseVO;
import com.frank.cloud.module.promotion.mapper.PromotionCombinationActivityMapper;
import com.frank.cloud.module.promotion.mapper.PromotionCombinationProductMapper;
import com.frank.cloud.module.promotion.service.PromotionCombinationActivityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.filterList;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMBINATION_ACTIVITY_DELETE_FAIL_STATUS_NOT_CLOSED_OR_END;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMBINATION_ACTIVITY_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMBINATION_ACTIVITY_SPU_CONFLICTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMBINATION_ACTIVITY_STATUS_DISABLE_NOT_UPDATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SKU_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SPU_NOT_EXISTS;
import static java.util.Collections.singletonList;

@Service
public class PromotionCombinationActivityServiceImpl implements PromotionCombinationActivityService {

    @Resource
    private PromotionCombinationActivityMapper combinationActivityMapper;

    @Resource
    private PromotionCombinationProductMapper combinationProductMapper;

    @Resource
    private ProductSpuApi productSpuApi;

    @Resource
    private ProductSkuApi productSkuApi;

    /**
     * 创建拼团活动
     *
     * @param createReqVO 创建拼团活动请求
     * @return 拼团活动 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createCombinationActivity(PromotionCombinationActivityCreateReqVO createReqVO) {
        // 校验拼团商品参与的活动是否存在冲突
        validateProductConflict(createReqVO.getSpuId(), null);
        // 校验拼团商品是否存在
        validateProductExists(createReqVO.getSpuId(), createReqVO.getProducts());

        // 插入拼团活动
        PromotionCombinationActivityDO activity = PromotionCombinationActivityConvert.INSTANCE.convert(createReqVO).setStatus(CommonStatusEnum.ENABLE.getStatus());
        combinationActivityMapper.insert(activity);
        // 插入商品
        List<PromotionCombinationProductDO> products = PromotionCombinationActivityConvert.INSTANCE.convertList(createReqVO.getProducts(), activity);
        combinationProductMapper.insertBatch(products);
        return activity.getId();
    }

    /**
     * 更新拼团活动
     *
     * @param updateReqVO 更新拼团活动请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCombinationActivity(PromotionCombinationActivityUpdateReqVO updateReqVO) {
        // 校验存在
        PromotionCombinationActivityDO activityDO = validateCombinationActivityExists(updateReqVO.getId());
        // 校验状态
        if (ObjectUtil.equal(activityDO.getStatus(), CommonStatusEnum.DISABLE.getStatus())) {
            throw exception(COMBINATION_ACTIVITY_STATUS_DISABLE_NOT_UPDATE);
        }
        // 校验商品冲突
        validateProductConflict(updateReqVO.getSpuId(), updateReqVO.getId());
        // 校验商品是否存在
        validateProductExists(updateReqVO.getSpuId(), updateReqVO.getProducts());

        // 更新活动
        PromotionCombinationActivityDO updateObj = PromotionCombinationActivityConvert.INSTANCE.convert(updateReqVO);
        combinationActivityMapper.updateById(updateObj);
        // 更新商品
        updateCombinationProduct(updateObj, updateReqVO.getProducts());
    }

    /**
     * 校验拼团活动是否存在
     *
     * @param id 拼团活动 Id
     * @return 拼团活动
     */
    @Override
    public PromotionCombinationActivityDO validateCombinationActivityExists(Long id) {
        PromotionCombinationActivityDO activityDO = combinationActivityMapper.selectById(id);
        if (activityDO == null) {
            throw exception(COMBINATION_ACTIVITY_NOT_EXISTS);
        }
        return activityDO;
    }

    /**
     * 关闭拼团活动
     *
     * @param id 拼团活动 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void closeCombinationActivityById(Long id) {
        // 校验拼团活动是否存在
        PromotionCombinationActivityDO activity = validateCombinationActivityExists(id);
        if (CommonStatusEnum.isDisable(activity.getStatus())) {
            throw exception(COMBINATION_ACTIVITY_STATUS_DISABLE_NOT_UPDATE);
        }

        // 关闭活动
        combinationActivityMapper.updateById(new PromotionCombinationActivityDO().setId(id).setStatus(CommonStatusEnum.DISABLE.getStatus()));
    }

    /**
     * 删除拼团活动
     *
     * @param id 拼团活动 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteCombinationActivity(Long id) {
        // 校验拼团活动是否存在
        PromotionCombinationActivityDO activity = validateCombinationActivityExists(id);
        // 校验拼团活动状态
        if (CommonStatusEnum.isEnable(activity.getStatus())) {
            throw exception(COMBINATION_ACTIVITY_DELETE_FAIL_STATUS_NOT_CLOSED_OR_END);
        }

        // 删除
        combinationActivityMapper.deleteById(id);
    }

    /**
     * 获取拼团活动
     *
     * @param id 拼团活动 Id
     * @return 拼团活动
     */
    @Override
    public PromotionCombinationActivityDO getCombinationActivity(Long id) {
        return validateCombinationActivityExists(id);
    }

    /**
     * 获取拼团活动商品列表
     *
     * @param activityIds 拼团活动 Ids
     * @return 拼团活动商品列表
     */
    @Override
    public List<PromotionCombinationProductDO> getCombinationProductListByActivityIds(Collection<Long> activityIds) {
        return combinationProductMapper.selectListByActivityIds(activityIds);
    }

    /**
     * 获取拼团活动列表
     *
     * @param ids 拼团活动 Ids
     * @return 拼团活动列表
     */
    @Override
    public List<PromotionCombinationActivityDO> getCombinationActivityListByIds(Collection<Long> ids) {
        return combinationActivityMapper.selectList(PromotionCombinationActivityDO::getId, ids);
    }

    /**
     * 获得拼团活动分页列表
     *
     * @param pageVO 拼团活动分页请求
     * @return 拼团活动分页列表
     */
    @Override
    public PageResult<PromotionCombinationActivityDO> getCombinationActivityPage(PromotionCombinationActivityPageReqVO pageVO) {
        return combinationActivityMapper.selectPage(pageVO);
    }

    /**
     * 获取指定活动、指定 SKU Id 的商品
     *
     * @param activityId 活动 Id
     * @param skuId      SKU Id
     * @return 活动商品信息
     */
    @Override
    public PromotionCombinationProductDO selectByActivityIdAndSkuId(Long activityId, Long skuId) {
        return combinationProductMapper.selectOne(PromotionCombinationProductDO::getActivityId, activityId, PromotionCombinationProductDO::getSkuId, skuId);
    }

    /**
     * 校验拼团商品参与的活动是否存在冲突
     *
     * @param spuId      商品 SPU Id
     * @param activityId 拼团活动 Id
     */
    private void validateProductConflict(Long spuId, Long activityId) {
        // 查询所有开启的拼团活动
        List<PromotionCombinationActivityDO> activityList = combinationActivityMapper.selectListByStatus(CommonStatusEnum.ENABLE.getStatus());
        if (activityId != null) {
            activityList.removeIf(item -> ObjectUtil.equal(item.getId(), activityId));
        }
        // 查找是否有其它活动，选择了该产品
        List<PromotionCombinationActivityDO> matchActivityList = filterList(activityList, activity -> ObjectUtil.equal(activity.getSpuId(), spuId));
        if (CollUtil.isNotEmpty(matchActivityList)) {
            throw exception(COMBINATION_ACTIVITY_SPU_CONFLICTS);
        }
    }

    /**
     * 校验拼团商品是否存在
     *
     * @param spuId    商品 SPU Id
     * @param products 拼团商品
     */
    private void validateProductExists(Long spuId, List<PromotionCombinationProductBaseVO> products) {
        // 1. 校验商品 SPU 是否存在
        // TODO：Duplicated code
        ProductSpuRespDTO spu = productSpuApi.getSpu(spuId).getCheckedData();
        if (spu == null) {
            throw exception(SPU_NOT_EXISTS);
        }

        // 2. 校验商品 SKU 都存在
        List<ProductSkuRespDTO> skus = productSkuApi.getSkuListBySpuId(singletonList(spuId)).getCheckedData();
        Map<Long, ProductSkuRespDTO> skuMap = convertMap(skus, ProductSkuRespDTO::getId);
        products.forEach(product -> {
            if (!skuMap.containsKey(product.getSkuId())) {
                throw exception(SKU_NOT_EXISTS);
            }
        });
    }

    /**
     * 更新拼团商品
     *
     * @param activity 拼团活动
     * @param products 拼团商品
     */
    private void updateCombinationProduct(PromotionCombinationActivityDO activity, List<PromotionCombinationProductBaseVO> products) {
        // 第一步，对比新老数据，获得添加、修改、删除的列表
        List<PromotionCombinationProductDO> newList = PromotionCombinationActivityConvert.INSTANCE.convertList(products, activity);
        List<PromotionCombinationProductDO> oldList = combinationProductMapper.selectListByActivityIds(CollUtil.newArrayList(activity.getId()));
        List<List<PromotionCombinationProductDO>> diffList = CollectionUtils.diffList(oldList, newList, (oldVal, newVal) -> {
            boolean same = ObjectUtil.equal(oldVal.getSkuId(), newVal.getSkuId());
            if (same) {
                newVal.setId(oldVal.getId());
            }
            return same;
        });

        // 第二步，批量添加、修改、删除
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            combinationProductMapper.insertBatch(diffList.get(0));
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            combinationProductMapper.updateBatch(diffList.get(1));
        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            combinationProductMapper.deleteByIds(CollectionUtils.convertList(diffList.get(2), PromotionCombinationProductDO::getId));
        }
    }
}
