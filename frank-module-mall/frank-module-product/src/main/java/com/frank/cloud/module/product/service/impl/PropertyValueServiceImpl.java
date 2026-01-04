package com.frank.cloud.module.product.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.product.entity.PropertyValueDO;
import com.frank.cloud.module.product.entity.vo.PropertyValuePageReqVO;
import com.frank.cloud.module.product.entity.vo.PropertyValueSaveReqVO;
import com.frank.cloud.module.product.mapper.PropertyValueMapper;
import com.frank.cloud.module.product.service.PropertyValueService;
import com.frank.cloud.module.product.service.SkuService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROPERTY_VALUE_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROPERTY_VALUE_NOT_EXISTS;

@Service
public class PropertyValueServiceImpl implements PropertyValueService {

    @Resource
    private PropertyValueMapper propertyValueMapper;

    @Resource
    @Lazy
    private SkuService skuService;

    /**
     * 创建属性值
     * 注意，如果已经存在该属性值，直接返回它的编号即可
     *
     * @param createReqVO 创建属性值请求
     * @return 属性值 Id
     */
    @Override
    public Long createPropertyValue(PropertyValueSaveReqVO createReqVO) {
        // 如果已经添加过该属性值，直接返回
        PropertyValueDO dbValue = propertyValueMapper.selectByName(createReqVO.getPropertyId(), createReqVO.getName());
        if (dbValue != null) {
            return dbValue.getId();
        }

        // 新增
        PropertyValueDO value = BeanUtils.toBean(createReqVO, PropertyValueDO.class);
        propertyValueMapper.insert(value);
        return value.getId();
    }

    /**
     * 更新属性值
     *
     * @param updateReqVO 更新属性值请求
     */
    @Override
    public void updatePropertyValue(PropertyValueSaveReqVO updateReqVO) {
        validatePropertyValueExists(updateReqVO.getId());
        // 校验名字唯一
        PropertyValueDO value = propertyValueMapper.selectByName(updateReqVO.getPropertyId(), updateReqVO.getName());
        if (value != null && !value.getId().equals(updateReqVO.getId())) {
            throw exception(PROPERTY_VALUE_EXISTS);
        }

        // 更新
        PropertyValueDO updateObj = BeanUtils.toBean(updateReqVO, PropertyValueDO.class);
        propertyValueMapper.updateById(updateObj);
        // 更新 sku 相关属性
        skuService.updateSkuPropertyValue(updateObj.getId(), updateObj.getName());
    }

    /**
     * 删除属性值
     *
     * @param id 属性值 Id
     */
    @Override
    public void deletePropertyValue(Long id) {
        validatePropertyValueExists(id);
        propertyValueMapper.deleteById(id);
    }

    /**
     * 获取属性值
     *
     * @param id 属性值 Id
     * @return 属性值
     */
    @Override
    public PropertyValueDO getPropertyValue(Long id) {
        return propertyValueMapper.selectById(id);
    }

    /**
     * 获取属性值分页列表
     *
     * @param pageVO 属性值分页请求
     * @return 属性值分页列表
     */
    @Override
    public PageResult<PropertyValueDO> getPropertyValuePage(PropertyValuePageReqVO pageVO) {
        return propertyValueMapper.selectPage(pageVO);
    }

    /**
     * 通过属性 Ids，获取属性值列表
     *
     * @param propertyIds 属性 Ids
     * @return 属性值列表
     */
    @Override
    public List<PropertyValueDO> getPropertyValueListByPropertyId(Collection<Long> propertyIds) {
        return propertyValueMapper.selectListByPropertyId(propertyIds);
    }

    /**
     * 通过属性 Id 获取属性值数量
     *
     * @param propertyId 属性 Id
     * @return 属性值数量
     */
    @Override
    public Integer getPropertyValueCountByPropertyId(Long propertyId) {
        return propertyValueMapper.selectCountByPropertyId(propertyId);
    }

    /**
     * 通过属性 Id 删除属性值
     *
     * @param propertyId 属性 Id
     */
    @Override
    public void deletePropertyValueByPropertyId(Long propertyId) {
        propertyValueMapper.deleteByPropertyId(propertyId);
    }

    /**
     * 校验属性值是否存在
     *
     * @param id 属性值 Id
     */
    private void validatePropertyValueExists(Long id) {
        if (propertyValueMapper.selectById(id) == null) {
            throw exception(PROPERTY_VALUE_NOT_EXISTS);
        }
    }
}
