package com.frank.cloud.module.promotion.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.module.api.ProductSkuApi;
import com.frank.cloud.module.api.ProductSpuApi;
import com.frank.cloud.module.api.dto.ProductSkuRespDTO;
import com.frank.cloud.module.api.dto.ProductSpuRespDTO;
import com.frank.cloud.module.api.dto.SeckillValidateJoinRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionSeckillActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionSeckillConfigDO;
import com.frank.cloud.module.promotion.entity.PromotionSeckillProductDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionSeckillActivityConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityUpdateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillProductBaseVO;
import com.frank.cloud.module.promotion.mapper.PromotionSeckillActivityMapper;
import com.frank.cloud.module.promotion.mapper.PromotionSeckillProductMapper;
import com.frank.cloud.module.promotion.service.PromotionSeckillActivityService;
import com.frank.cloud.module.promotion.service.PromotionSeckillConfigService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.fhs.common.utils.CheckUtils.isNotEmpty;
import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.containsAny;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.diffList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.filterList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getSumValue;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SECKILL_ACTIVITY_CLOSE_FAIL_STATUS_CLOSED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SECKILL_ACTIVITY_DELETE_FAIL_STATUS_NOT_CLOSED_OR_END;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SECKILL_ACTIVITY_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SECKILL_ACTIVITY_SPU_CONFLICTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SECKILL_ACTIVITY_UPDATE_FAIL_STATUS_CLOSED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SECKILL_ACTIVITY_UPDATE_STOCK_FAIL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SECKILL_JOIN_ACTIVITY_PRODUCT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SECKILL_JOIN_ACTIVITY_SINGLE_LIMIT_COUNT_EXCEED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SECKILL_JOIN_ACTIVITY_STATUS_CLOSED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SECKILL_JOIN_ACTIVITY_TIME_ERROR;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SKU_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SPU_NOT_EXISTS;
import static java.util.Collections.singletonList;

@Service
public class PromotionSeckillActivityServiceImpl implements PromotionSeckillActivityService {

    @Resource
    private PromotionSeckillActivityMapper seckillActivityMapper;

    @Resource
    private PromotionSeckillProductMapper seckillProductMapper;

    @Resource
    private PromotionSeckillConfigService seckillConfigService;

    @Resource
    private ProductSpuApi productSpuApi;

    @Resource
    private ProductSkuApi productSkuApi;

    /**
     * 创建秒杀活动
     *
     * @param createReqVO 创建秒杀活动请求
     * @return 秒杀活动 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createSeckillActivity(PromotionSeckillActivityCreateReqVO createReqVO) {
        // 1.1 校验秒杀商品参与的活动是否存在冲突
        validateProductConflict(createReqVO.getConfigIds(), createReqVO.getSpuId(), null);
        // 1.2 校验秒杀商品是否都存在
        validateProductExists(createReqVO.getSpuId(), createReqVO.getProducts());

        // 2.1 插入秒杀活动
        PromotionSeckillActivityDO activity = PromotionSeckillActivityConvert.INSTANCE.convert(createReqVO)
                .setStatus(CommonStatusEnum.ENABLE.getStatus())
                .setStock(getSumValue(createReqVO.getProducts(), PromotionSeckillProductBaseVO::getStock, Integer::sum));
        activity.setTotalStock(activity.getStock());
        seckillActivityMapper.insert(activity);
        // 2.2 插入商品
        List<PromotionSeckillProductDO> products = PromotionSeckillActivityConvert.INSTANCE.convertList(createReqVO.getProducts(), activity);
        seckillProductMapper.insertBatch(products);
        return activity.getId();
    }

    /**
     * 更新秒杀活动
     *
     * @param updateReqVO 更新秒杀活动请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSeckillActivity(PromotionSeckillActivityUpdateReqVO updateReqVO) {
        // 1.1 校验秒杀活动是否存在
        PromotionSeckillActivityDO activity = validateSeckillActivityExists(updateReqVO.getId());
        if (CommonStatusEnum.DISABLE.getStatus().equals(activity.getStatus())) {
            throw exception(SECKILL_ACTIVITY_UPDATE_FAIL_STATUS_CLOSED);
        }
        // 1.2 校验商品是否冲突
        validateProductConflict(updateReqVO.getConfigIds(), updateReqVO.getSpuId(), updateReqVO.getId());
        // 1.3 校验商品是否存在
        validateProductExists(updateReqVO.getSpuId(), updateReqVO.getProducts());

        // 2.1 更新活动
        PromotionSeckillActivityDO updateObj = PromotionSeckillActivityConvert.INSTANCE.convert(updateReqVO).setStock(
                getSumValue(updateReqVO.getProducts(), PromotionSeckillProductBaseVO::getStock, Integer::sum));
        // 如果更新的库存大于原来的库存，则更新总库存
        if (updateObj.getStock() > activity.getTotalStock()) {
            updateObj.setTotalStock(updateObj.getStock());
        }
        seckillActivityMapper.updateById(updateObj);
        // 2.2 更新商品
        updateSeckillProduct(updateObj, updateReqVO.getProducts());
    }

    /**
     * 关闭秒杀活动
     *
     * @param id 秒杀活动 Id
     */
    @Override
    public void closeSeckillActivity(Long id) {
        // 校验秒杀活动是否存在
        PromotionSeckillActivityDO activity = validateSeckillActivityExists(id);
        if (CommonStatusEnum.DISABLE.getStatus().equals(activity.getStatus())) {
            throw exception(SECKILL_ACTIVITY_CLOSE_FAIL_STATUS_CLOSED);
        }

        // 更新
        PromotionSeckillActivityDO updateObj = new PromotionSeckillActivityDO().setId(id).setStatus(CommonStatusEnum.DISABLE.getStatus());
        seckillActivityMapper.updateById(updateObj);
    }

    /**
     * 删除秒杀活动
     *
     * @param id 秒杀活动 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSeckillActivity(Long id) {
        // 校验秒杀活动是否存在
        PromotionSeckillActivityDO seckillActivity = this.validateSeckillActivityExists(id);
        if (CommonStatusEnum.ENABLE.getStatus().equals(seckillActivity.getStatus())) {
            throw exception(SECKILL_ACTIVITY_DELETE_FAIL_STATUS_NOT_CLOSED_OR_END);
        }

        // 删除活动
        seckillActivityMapper.deleteById(id);
        // 删除活动商品
        List<PromotionSeckillProductDO> products = seckillProductMapper.selectListByActivityId(id);
        seckillProductMapper.deleteByIds(convertSet(products, PromotionSeckillProductDO::getId));
    }

    /**
     * 获取秒杀活动
     *
     * @param id 秒杀活动 Id
     * @return 秒杀活动
     */
    @Override
    public PromotionSeckillActivityDO getSeckillActivity(Long id) {
        return seckillActivityMapper.selectById(id);
    }

    /**
     * 通过秒杀活动 Id 获取秒杀活动商品
     *
     * @param activityId 秒杀活动 Id
     * @return 秒杀活动商品
     */
    @Override
    public List<PromotionSeckillProductDO> getSeckillProductListByActivityId(Long activityId) {
        return seckillProductMapper.selectListByActivityId(activityId);
    }

    /**
     * 通过秒杀活动 Ids 获取秒杀活动商品
     *
     * @param activityIds 秒杀活动 Ids
     * @return 秒杀活动商品
     */
    @Override
    public List<PromotionSeckillProductDO> getSeckillProductListByActivityIds(Collection<Long> activityIds) {
        return seckillProductMapper.selectListByActivityId(activityIds);
    }

    /**
     * 获取秒杀活动分页列表
     *
     * @param pageVO 秒杀活动分页请求
     * @return 秒杀活动分页列表
     */
    @Override
    public PageResult<PromotionSeckillActivityDO> getSeckillActivityPage(PromotionSeckillActivityPageReqVO pageVO) {
        return seckillActivityMapper.selectPage(pageVO);
    }

    /**
     * 通过秒杀活动 Ids 获取秒杀活动列表
     *
     * @param ids 秒杀活动 Ids
     * @return 秒杀活动列表
     */
    @Override
    public List<PromotionSeckillActivityDO> getSeckillActivityListByIds(List<Long> ids) {
        return seckillActivityMapper.selectList(PromotionSeckillActivityDO::getId, ids);
    }

    /**
     * 更新秒杀库存（减少）
     *
     * @param id    活动 Id
     * @param skuId SKU Id
     * @param count 扣减的库存数量（正数）
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSeckillStockDecr(Long id, Long skuId, Integer count) {
        // 1.1 校验活动库存是否充足
        PromotionSeckillActivityDO seckillActivity = validateSeckillActivityExists(id);
        if (count > seckillActivity.getStock()) {
            throw exception(SECKILL_ACTIVITY_UPDATE_STOCK_FAIL);
        }
        // 1.2 校验商品库存是否充足
        PromotionSeckillProductDO product = seckillProductMapper.selectByActivityIdAndSkuId(id, skuId);
        if (product == null || count > product.getStock()) {
            throw exception(SECKILL_ACTIVITY_UPDATE_STOCK_FAIL);
        }

        // 2.1 更新活动商品库存
        int updateCount = seckillProductMapper.updateStockDecr(product.getId(), count);
        if (updateCount == 0) {
            throw exception(SECKILL_ACTIVITY_UPDATE_STOCK_FAIL);
        }

        // 2.2 更新活动库存
        updateCount = seckillActivityMapper.updateStockDecr(seckillActivity.getId(), count);
        if (updateCount == 0) {
            throw exception(SECKILL_ACTIVITY_UPDATE_STOCK_FAIL);
        }
    }

    /**
     * 更新秒杀库存（增加）
     *
     * @param id    活动 Id
     * @param skuId SKU Id
     * @param count 扣减的库存数量（正数）
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSeckillStockIncr(Long id, Long skuId, Integer count) {
        PromotionSeckillProductDO product = seckillProductMapper.selectByActivityIdAndSkuId(id, skuId);
        // 更新活动商品库存
        seckillProductMapper.updateStockIncr(product.getId(), count);
        // 更新活动库存
        seckillActivityMapper.updateStockIncr(id, count);
    }

    /**
     * 校验是否参与秒杀商品
     * 如果校验失败，则抛出业务异常
     *
     * @param activityId 活动 Id
     * @param skuId      SKU Id
     * @param count      扣减的库存数量
     * @return 秒杀活动详情
     */
    @Override
    public SeckillValidateJoinRespDTO validateJoinSeckill(Long activityId, Long skuId, Integer count) {
        // 1.1 校验秒杀活动是否存在
        PromotionSeckillActivityDO activity = validateSeckillActivityExists(activityId);
        if (CommonStatusEnum.isDisable(activity.getStatus())) {
            throw exception(SECKILL_JOIN_ACTIVITY_STATUS_CLOSED);
        }
        // 1.2 是否在活动时间范围内
        if (!LocalDateTimeUtils.isBetween(activity.getStartTime(), activity.getEndTime())) {
            throw exception(SECKILL_JOIN_ACTIVITY_TIME_ERROR);
        }
        PromotionSeckillConfigDO config = seckillConfigService.getCurrentSeckillConfig();
        if (config == null || !CollectionUtil.contains(activity.getConfigIds(), config.getId()) || !LocalDateTimeUtils.isBetween(config.getStartTime(), config.getEndTime())) {
            throw exception(SECKILL_JOIN_ACTIVITY_TIME_ERROR);
        }
        // 1.3 超过单次购买限制
        if (count > activity.getSingleLimitCount()) {
            throw exception(SECKILL_JOIN_ACTIVITY_SINGLE_LIMIT_COUNT_EXCEED);
        }

        // 2.1 校验秒杀商品是否存在
        PromotionSeckillProductDO product = seckillProductMapper.selectByActivityIdAndSkuId(activityId, skuId);
        if (product == null) {
            throw exception(SECKILL_JOIN_ACTIVITY_PRODUCT_NOT_EXISTS);
        }
        // 2.2 校验库存是否充足
        if (count > product.getStock()) {
            throw exception(SECKILL_ACTIVITY_UPDATE_STOCK_FAIL);
        }
        return PromotionSeckillActivityConvert.INSTANCE.convert(activity, product);
    }

    /**
     * 校验秒杀商品参与的活动是否存在冲突
     * 1. 校验秒杀配置是否存在
     * 2. 秒杀商品是否参加其它活动
     *
     * @param configIds  秒杀配置 Ids
     * @param spuId      商品 SPU Id
     * @param activityId 秒杀活动 Id
     */
    private void validateProductConflict(List<Long> configIds, Long spuId, Long activityId) {
        // 1. 校验秒杀配置是否存在
        seckillConfigService.validateSeckillConfigExists(configIds);

        // 2.1 查询所有开启的秒杀活动
        List<PromotionSeckillActivityDO> activityList = seckillActivityMapper.selectListBySpuIdAndStatus(spuId, CommonStatusEnum.ENABLE.getStatus());
        if (activityId != null) { // 排除自己
            activityList.removeIf(item -> ObjectUtil.equal(item.getId(), activityId));
        }
        // 2.2 过滤出所有 configIds 有交集的活动，判断是否存在重叠
        List<PromotionSeckillActivityDO> conflictActivityList = filterList(activityList, s -> containsAny(s.getConfigIds(), configIds));
        if (isNotEmpty(conflictActivityList)) {
            throw exception(SECKILL_ACTIVITY_SPU_CONFLICTS);
        }
    }

    /**
     * 校验秒杀商品是否都存在
     *
     * @param spuId    商品 SPU Id
     * @param products 秒杀商品列表
     */
    private void validateProductExists(Long spuId, List<PromotionSeckillProductBaseVO> products) {
        // 1. 校验商品 SPU 是否存在
        ProductSpuRespDTO spu = productSpuApi.getSpu(spuId).getCheckedData();
        if (spu == null) {
            throw exception(SPU_NOT_EXISTS);
        }

        // 2. 校验商品 sku 都存在
        List<ProductSkuRespDTO> skus = productSkuApi.getSkuListBySpuId(singletonList(spuId)).getCheckedData();
        Map<Long, ProductSkuRespDTO> skuMap = convertMap(skus, ProductSkuRespDTO::getId);
        products.forEach(product -> {
            if (!skuMap.containsKey(product.getSkuId())) {
                throw exception(SKU_NOT_EXISTS);
            }
        });
    }

    /**
     * 校验秒杀活动是否存在
     *
     * @param id 秒杀活动 Id
     * @return 秒杀活动
     */
    private PromotionSeckillActivityDO validateSeckillActivityExists(Long id) {
        PromotionSeckillActivityDO seckillActivity = seckillActivityMapper.selectById(id);
        if (seckillActivity == null) {
            throw exception(SECKILL_ACTIVITY_NOT_EXISTS);
        }
        return seckillActivity;
    }

    /**
     * 更新秒杀商品
     *
     * @param activity 秒杀活动
     * @param products 秒杀活动的最新商品配置
     */
    private void updateSeckillProduct(PromotionSeckillActivityDO activity, List<PromotionSeckillProductBaseVO> products) {
        // 第一步，对比新老数据，获得添加、修改、删除的列表
        List<PromotionSeckillProductDO> newList = PromotionSeckillActivityConvert.INSTANCE.convertList(products, activity);
        List<PromotionSeckillProductDO> oldList = seckillProductMapper.selectListByActivityId(activity.getId());
        List<List<PromotionSeckillProductDO>> diffList = diffList(oldList, newList, (oldVal, newVal) -> {
            boolean same = ObjectUtil.equal(oldVal.getSkuId(), newVal.getSkuId());
            if (same) {
                newVal.setId(oldVal.getId());
            }
            return same;
        });

        // 第二步，批量添加、修改、删除
        if (isNotEmpty(diffList.get(0))) {
            seckillProductMapper.insertBatch(diffList.get(0));
        }
        if (isNotEmpty(diffList.get(1))) {
            seckillProductMapper.updateBatch(diffList.get(1));
        }
        if (isNotEmpty(diffList.get(2))) {
            seckillProductMapper.deleteByIds(convertList(diffList.get(2), PromotionSeckillProductDO::getId));
        }
    }
}
