package com.frank.cloud.module.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.product.entity.PropertyDO;
import com.frank.cloud.module.product.entity.PropertyValueDO;
import com.frank.cloud.module.product.entity.SkuDO;
import com.frank.cloud.module.product.entity.convert.SkuConvert;
import com.frank.cloud.module.product.entity.vo.SkuSaveReqVO;
import com.frank.cloud.module.product.mapper.SkuMapper;
import com.frank.cloud.module.product.service.PropertyService;
import com.frank.cloud.module.product.service.PropertyValueService;
import com.frank.cloud.module.product.service.SkuService;
import org.hibernate.validator.internal.util.stereotypes.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROPERTY_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SKU_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SKU_PROPERTIES_DUPLICATED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SPU_ATTR_NUMBERS_MUST_BE_EQUALS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SPU_SKU_NOT_DUPLICATE;

@Service
public class SkuServiceImpl implements SkuService {

    @Resource
    private SkuMapper skuMapper;

    @Resource
    @Lazy
    private PropertyService propertyService;

    @Resource
    private PropertyValueService propertyValueService;

    /**
     * 获取商品 SKU 详情
     *
     * @param id             SKU Id
     * @param includeDeleted 是否包含已删除的
     * @return 商品 SKU 详情
     */
    @Override
    public SkuDO getSku(Long id, boolean includeDeleted) {
        if (includeDeleted) {
            return skuMapper.selectByIdIncludeDeleted(id);
        }
        return getSku(id);
    }

    /**
     * 获取商品 SKU 详情
     *
     * @param id SKU Id
     * @return 商品 SKU 详情
     */
    @Override
    public SkuDO getSku(Long id) {
        return skuMapper.selectById(id);
    }

    /**
     * 更新 SKU 属性
     *
     * @param propertyId   属性 Id
     * @param propertyName 属性名
     */
    @SuppressWarnings("checkstyle:AbbreviationAsWordInName")
    @Override
    public int updateSkuProperty(Long propertyId, String propertyName) {
        // 获取所有的 sku
        List<SkuDO> skuDOList = skuMapper.selectList();
        // 处理后需要更新的 sku
        List<SkuDO> updateSkus = new ArrayList<>();
        if (CollUtil.isEmpty(skuDOList)) {
            return 0;
        }
        skuDOList.stream().filter(sku -> sku.getProperties() != null).forEach(sku -> sku.getProperties().forEach(property -> {
            if (property.getPropertyId().equals(propertyId)) {
                property.setPropertyName(propertyName);
                updateSkus.add(sku);
            }
        }));
        if (CollUtil.isEmpty(updateSkus)) {
            return 0;
        }

        skuMapper.updateBatch(updateSkus);
        return updateSkus.size();
    }

    /**
     * 更新 SKU 属性值
     *
     * @param propertyValueId   属性值 Id
     * @param propertyValueName 属性值名
     * @return 影响的行数
     */
    @SuppressWarnings("checkstyle:AbbreviationAsWordInName")
    @Override
    public int updateSkuPropertyValue(Long propertyValueId, String propertyValueName) {
        // 获取所有的 sku
        List<SkuDO> skuDOList = skuMapper.selectList();
        // 处理后需要更新的 sku
        List<SkuDO> updateSkus = new ArrayList<>();
        if (CollUtil.isEmpty(skuDOList)) {
            return 0;
        }
        skuDOList.stream().filter(sku -> sku.getProperties() != null).forEach(sku -> sku.getProperties().forEach(property -> {
            if (property.getValueId().equals(propertyValueId)) {
                property.setValueName(propertyValueName);
                updateSkus.add(sku);
            }
        }));
        if (CollUtil.isEmpty(updateSkus)) {
            return 0;
        }

        skuMapper.updateBatch(updateSkus);
        return updateSkus.size();
    }

    /**
     * 对 SKU 的组合的属性进行合法性校验
     *
     * @param skuList  SKU 组合的集合
     * @param specType 是否是默认属性
     */
    @Override
    public void validateSkuList(List<SkuSaveReqVO> skuList, Boolean specType) {
        // 0、校验 skuList 是否为空
        if (CollUtil.isEmpty(skuList)) {
            throw exception(SKU_NOT_EXISTS);
        }
        // 单规格，赋予单规格默认属性
        if (ObjectUtil.equal(specType, false)) {
            SkuSaveReqVO skuVO = skuList.get(0);
            List<SkuSaveReqVO.Property> properties = new ArrayList<>();
            SkuSaveReqVO.Property property = new SkuSaveReqVO.Property()
                    .setPropertyId(PropertyDO.ID_DEFAULT).setPropertyName(PropertyDO.NAME_DEFAULT)
                    .setValueId(PropertyValueDO.ID_DEFAULT).setValueName(PropertyValueDO.NAME_DEFAULT);
            properties.add(property);
            skuVO.setProperties(properties);
            return; // 单规格不需要后续的校验
        }

        // 1、校验属性项存在
        Set<Long> propertyIds = skuList.stream().filter(p -> p.getProperties() != null)
                // 遍历多个 Property 属性
                .flatMap(p -> p.getProperties().stream())
                // 将每个 Property 转换成对应的 propertyId，最后形成集合
                .map(SkuSaveReqVO.Property::getPropertyId).collect(Collectors.toSet());
        List<PropertyDO> propertyList = propertyService.getPropertyList(propertyIds);
        if (propertyList.size() != propertyIds.size()) {
            throw exception(PROPERTY_NOT_EXISTS);
        }

        // 2. 校验，一个 SKU 下，没有重复的属性。校验方式是，遍历每个 SKU ，看看是否有重复的属性 propertyId
        Map<Long, PropertyValueDO> propertyValueMap = convertMap(propertyValueService.getPropertyValueListByPropertyId(propertyIds), PropertyValueDO::getId);
        skuList.forEach(sku -> {
            Set<Long> skuPropertyIds = convertSet(sku.getProperties(), propertyItem -> propertyValueMap.get(propertyItem.getValueId()).getPropertyId());
            if (skuPropertyIds.size() != sku.getProperties().size()) {
                throw exception(SKU_PROPERTIES_DUPLICATED);
            }
        });

        // 3. 再校验，每个 Sku 的属性值的数量，是一致的。
        int attrValueIdsSize = skuList.get(0).getProperties().size();
        for (int i = 1; i < skuList.size(); i++) {
            if (attrValueIdsSize != skuList.get(i).getProperties().size()) {
                throw exception(SPU_ATTR_NUMBERS_MUST_BE_EQUALS);
            }
        }

        // 4. 最后校验，每个 Sku 之间不是重复的
        // 每个元素，都是一个 Sku 的 attrValueId 集合。这样，通过最外层的 Set，判断是否有重复的.
        Set<Set<Long>> skuAttrValues = new HashSet<>();
        for (SkuSaveReqVO sku : skuList) {
            // 添加失败，说明重复
            if (!skuAttrValues.add(convertSet(sku.getProperties(), SkuSaveReqVO.Property::getValueId))) {
                throw exception(SPU_SKU_NOT_DUPLICATE);
            }
        }
    }

    /**
     * 批量创建 SKU
     *
     * @param spuId 商品 SPU Id
     * @param list  SKU 集合
     */
    @Override
    public void createSkuList(Long spuId, List<SkuSaveReqVO> list) {
        List<SkuDO> skus = BeanUtils.toBean(list, SkuDO.class, sku -> sku.setSpuId(spuId));
        skuMapper.insertBatch(skus);
    }

    /**
     * 批量更新 SKU
     *
     * @param spuId 商品 SPU Id
     * @param list  SKU 集合
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSkuList(Long spuId, List<SkuSaveReqVO> list) {
        // 构建属性与 SKU 的映射关系
        Map<String, Long> existsSkuMap = convertMap(skuMapper.selectListBySpuId(spuId), SkuConvert.INSTANCE::buildPropertyKey, SkuDO::getId);

        // 拆分三个集合，新插入的、需要更新的、需要删除的
        List<SkuDO> insertSkus = new ArrayList<>();
        List<SkuDO> updateSkus = new ArrayList<>();
        List<SkuDO> allUpdateSkus = BeanUtils.toBean(list, SkuDO.class, sku -> sku.setSpuId(spuId));
        allUpdateSkus.forEach(sku -> {
            String propertiesKey = SkuConvert.INSTANCE.buildPropertyKey(sku);
            // 1、找得到的，进行更新
            Long existsSkuId = existsSkuMap.remove(propertiesKey);
            if (existsSkuId != null) {
                sku.setId(existsSkuId);
                updateSkus.add(sku);
                return;
            }
            // 2、找不到，进行插入
            sku.setSpuId(spuId);
            insertSkus.add(sku);
        });

        // 执行最终的批量操作
        if (CollUtil.isNotEmpty(insertSkus)) {
            skuMapper.insertBatch(insertSkus);
        }
        if (CollUtil.isNotEmpty(updateSkus)) {
            updateSkus.forEach(sku -> skuMapper.updateById(sku));
        }
        if (CollUtil.isNotEmpty(existsSkuMap)) {
            skuMapper.deleteByIds(existsSkuMap.values());
        }
    }

    /**
     * 通过 SPU Id 删除 SKU
     *
     * @param spuId 商品 SPU Id
     */
    @Override
    public void deleteSkuBySpuId(Long spuId) {
        skuMapper.deleteBySpuId(spuId);
    }

    /**
     * 获取商品 SKU 列表
     *
     * @param id 商品 SKU Id
     * @return 商品 SKU 列表
     */
    @Override
    public List<SkuDO> getSkuListBySpuId(Long id) {
        return skuMapper.selectListBySpuId(id);
    }

    /**
     * 获得 SPU 对应的 SKU 集合
     *
     * @param spuIds 商品 SPU Ids
     * @return 商品 SKU 集合
     */
    @Override
    public List<SkuDO> getSkuListBySpuId(Collection<Long> spuIds) {
        if (CollUtil.isEmpty(spuIds)) {
            return Collections.emptyList();
        }
        return skuMapper.selectListBySpuId(spuIds);
    }
}
