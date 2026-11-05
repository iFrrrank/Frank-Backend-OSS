package com.frank.cloud.module.promotion.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.ProductSkuApi;
import com.frank.cloud.module.api.dto.ProductSkuRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionDiscountActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionDiscountProductDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionDiscountActivityConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiscountActivityBaseVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiscountActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiscountActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiscountActivityUpdateReqVO;
import com.frank.cloud.module.promotion.mapper.PromotionDiscountActivityMapper;
import com.frank.cloud.module.promotion.mapper.PromotionDiscountProductMapper;
import com.frank.cloud.module.promotion.service.PromotionDiscountActivityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static cn.hutool.core.collection.CollUtil.intersectionDistinct;
import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMultiMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.diffList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.newArrayList;
import static com.frank.cloud.framework.common.util.collection.MapUtils.findAndThen;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DISCOUNT_ACTIVITY_CLOSE_FAIL_STATUS_CLOSED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DISCOUNT_ACTIVITY_DELETE_FAIL_STATUS_NOT_CLOSED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DISCOUNT_ACTIVITY_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DISCOUNT_ACTIVITY_SPU_CONFLICTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DISCOUNT_ACTIVITY_UPDATE_FAIL_STATUS_CLOSED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SKU_NOT_EXISTS;

@Service
public class PromotionDiscountActivityServiceImpl implements PromotionDiscountActivityService {

    @Resource
    private PromotionDiscountActivityMapper discountActivityMapper;

    @Resource
    private PromotionDiscountProductMapper discountProductMapper;

    @Resource
    private ProductSkuApi productSkuApi;

    /**
     * 创建限时折扣活动
     *
     * @param createReqVO 创建限时折扣活动请求
     * @return 限时折扣活动 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createDiscountActivity(PromotionDiscountActivityCreateReqVO createReqVO) {
        // 校验活动商品是否存在冲突
        validateDiscountActivityProductConflicts(null, createReqVO.getProducts());
        // 校验活动商品是否都存在
        validateProductExists(createReqVO.getProducts());

        // 插入活动
        PromotionDiscountActivityDO discountActivity = PromotionDiscountActivityConvert.INSTANCE.convert(createReqVO).setStatus(CommonStatusEnum.ENABLE.getStatus());
        discountActivityMapper.insert(discountActivity);
        // 插入商品
        List<PromotionDiscountProductDO> discountProducts = BeanUtils.toBean(createReqVO.getProducts(), PromotionDiscountProductDO.class,
                product -> product.setActivityId(discountActivity.getId())
                        .setActivityName(discountActivity.getName()).setActivityStatus(discountActivity.getStatus())
                        .setActivityStartTime(createReqVO.getStartTime()).setActivityEndTime(createReqVO.getEndTime()));
        discountProductMapper.insertBatch(discountProducts);
        // 返回
        return discountActivity.getId();
    }

    /**
     * 更新限时折扣活动
     *
     * @param updateReqVO 更新限时折扣活动请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDiscountActivity(PromotionDiscountActivityUpdateReqVO updateReqVO) {
        // 校验折扣活动是否存在
        PromotionDiscountActivityDO discountActivity = validateDiscountActivityExists(updateReqVO.getId());
        if (discountActivity.getStatus().equals(CommonStatusEnum.DISABLE.getStatus())) { // 已关闭的活动，不能修改噢
            throw exception(DISCOUNT_ACTIVITY_UPDATE_FAIL_STATUS_CLOSED);
        }
        // 校验活动商品是否存在冲突
        validateDiscountActivityProductConflicts(updateReqVO.getId(), updateReqVO.getProducts());
        // 校验活动商品是否都存在
        validateProductExists(updateReqVO.getProducts());

        // 更新活动
        PromotionDiscountActivityDO updateObj = PromotionDiscountActivityConvert.INSTANCE.convert(updateReqVO);
        discountActivityMapper.updateById(updateObj);
        // 更新商品
        updateDiscountProduct(updateObj, updateReqVO.getProducts());
    }

    /**
     * 关闭限时折扣活动
     *
     * @param id 限时折扣活动 Id
     */
    @Override
    public void closeDiscountActivity(Long id) {
        // 校验折扣活动是否存在
        PromotionDiscountActivityDO activity = validateDiscountActivityExists(id);
        // 已关闭的活动，不能关闭
        if (activity.getStatus().equals(CommonStatusEnum.DISABLE.getStatus())) {
            throw exception(DISCOUNT_ACTIVITY_CLOSE_FAIL_STATUS_CLOSED);
        }

        // 更新活动状态
        discountActivityMapper.updateById(new PromotionDiscountActivityDO().setId(id).setStatus(CommonStatusEnum.DISABLE.getStatus()));
        // 更新活动商品状态
        discountProductMapper.updateByActivityId(new PromotionDiscountProductDO().setActivityId(id).setActivityStatus(CommonStatusEnum.DISABLE.getStatus()));
    }

    /**
     * 删除限时折扣活动
     *
     * @param id 限时折扣活动 Id
     */
    @Override
    public void deleteDiscountActivity(Long id) {
        // 校验折扣活动是否存在
        PromotionDiscountActivityDO activity = validateDiscountActivityExists(id);
        if (CommonStatusEnum.isEnable(activity.getStatus())) {
            throw exception(DISCOUNT_ACTIVITY_DELETE_FAIL_STATUS_NOT_CLOSED);
        }

        // 删除活动
        discountActivityMapper.deleteById(id);
        // 删除活动商品
        discountProductMapper.deleteByActivityId(id);
    }

    /**
     * 获取限时折扣活动
     *
     * @param id 限时折扣活动 Id
     * @return 限时折扣活动
     */
    @Override
    public PromotionDiscountActivityDO getDiscountActivity(Long id) {
        return discountActivityMapper.selectById(id);
    }

    /**
     * 通过限时折扣活动 Id 获取限时折扣商品
     *
     * @param id 限时折扣活动 Id
     * @return 限时折扣商品
     */
    @Override
    public List<PromotionDiscountProductDO> getDiscountProductsByActivityId(Long id) {
        return discountProductMapper.selectListByActivityId(id);
    }

    /**
     * 通过限时折扣活动 Ids 获取限时折扣商品列表
     *
     * @param activityIds 限时折扣活动 Ids
     * @return 限时折扣商品列表
     */
    @Override
    public List<PromotionDiscountProductDO> getDiscountProductsByActivityId(Collection<Long> activityIds) {
        if (CollUtil.isEmpty(activityIds)) {
            return CollUtil.newArrayList();
        }
        return discountProductMapper.selectList(PromotionDiscountProductDO::getActivityId, activityIds);
    }

    /**
     * 获取限时折扣活动分页列表
     *
     * @param pageVO 限时折扣活动分页请求
     * @return 限时折扣活动分页列表
     */
    @Override
    public PageResult<PromotionDiscountActivityDO> getDiscountActivityPage(PromotionDiscountActivityPageReqVO pageVO) {
        return discountActivityMapper.selectPage(pageVO);
    }

    /**
     * 校验活动商品是否存在冲突
     *
     * @param id       商品 Id
     * @param products 商品列表
     */
    private void validateDiscountActivityProductConflicts(Long id, List<PromotionDiscountActivityBaseVO.Product> products) {
        // 1.1 查询所有开启的折扣活动
        List<PromotionDiscountActivityDO> activityList = discountActivityMapper.selectList(PromotionDiscountActivityDO::getStatus, CommonStatusEnum.ENABLE.getStatus());
        if (id != null) {
            activityList.removeIf(item -> ObjectUtil.equal(item.getId(), id));
        }
        // 1.2 查询活动下的所有商品
        List<PromotionDiscountProductDO> productList = discountProductMapper.selectListByActivityId(convertList(activityList, PromotionDiscountActivityDO::getId));
        Map<Long, List<PromotionDiscountProductDO>> productListMap = convertMultiMap(productList, PromotionDiscountProductDO::getActivityId);

        // 2. 校验商品是否冲突
        activityList.forEach(item -> {
            findAndThen(productListMap, item.getId(), discountProducts -> {
                if (!intersectionDistinct(convertList(discountProducts, PromotionDiscountProductDO::getSpuId), convertList(products, PromotionDiscountActivityBaseVO.Product::getSpuId)).isEmpty()) {
                    throw exception(DISCOUNT_ACTIVITY_SPU_CONFLICTS, item.getName());
                }
            });
        });
    }

    /**
     * 校验活动商品是否都存在
     *
     * @param products 活动商品列表
     */
    private void validateProductExists(List<PromotionDiscountActivityBaseVO.Product> products) {
        // 1. 获取活动商品所有的 SKU
        List<ProductSkuRespDTO> skus = productSkuApi.getSkuListBySpuId(convertList(products, PromotionDiscountActivityBaseVO.Product::getSpuId)).getCheckedData();
        Map<Long, ProductSkuRespDTO> skuMap = convertMap(skus, ProductSkuRespDTO::getId);
        // 2. 校验活动商品 SKU 都存在
        products.forEach(product -> {
            if (!skuMap.containsKey(product.getSkuId())) {
                throw exception(SKU_NOT_EXISTS);
            }
        });
    }

    /**
     * 校验折扣活动是否存在
     *
     * @param id 折扣活动 Id
     * @return 折扣活动
     */
    private PromotionDiscountActivityDO validateDiscountActivityExists(Long id) {
        PromotionDiscountActivityDO discountActivity = discountActivityMapper.selectById(id);
        if (discountActivity == null) {
            throw exception(DISCOUNT_ACTIVITY_NOT_EXISTS);
        }
        return discountActivity;
    }

    /**
     * 更新折扣商品
     *
     * @param activity 折扣活动
     * @param products 参加折扣活动的商品列表
     */
    private void updateDiscountProduct(PromotionDiscountActivityDO activity, List<PromotionDiscountActivityCreateReqVO.Product> products) {
        // 第一步，对比新老数据，获取添加、修改、删除的列表
        List<PromotionDiscountProductDO> newList = BeanUtils.toBean(products, PromotionDiscountProductDO.class,
                product -> product.setActivityId(activity.getId())
                        .setActivityName(activity.getName()).setActivityStatus(activity.getStatus())
                        .setActivityStartTime(activity.getStartTime()).setActivityEndTime(activity.getEndTime()));
        List<PromotionDiscountProductDO> oldList = discountProductMapper.selectListByActivityId(activity.getId());
        List<List<PromotionDiscountProductDO>> diffList = CollectionUtils.diffList(oldList, newList, (oldVal, newVal) -> {
            boolean same = ObjectUtil.equal(oldVal.getSkuId(), newVal.getSkuId());
            if (same) {
                newVal.setId(oldVal.getId());
            }
            return same;
        });

        // 第二步，批量添加、修改、删除
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            discountProductMapper.insertBatch(diffList.get(0));
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            discountProductMapper.updateBatch(diffList.get(1));
        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            discountProductMapper.deleteByIds(convertList(diffList.get(2), PromotionDiscountProductDO::getId));
        }
    }
}
