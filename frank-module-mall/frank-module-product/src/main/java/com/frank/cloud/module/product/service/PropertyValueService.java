package com.frank.cloud.module.product.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.PropertyValueDO;
import com.frank.cloud.module.product.entity.vo.PropertyValuePageReqVO;
import com.frank.cloud.module.product.entity.vo.PropertyValueSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface PropertyValueService {

    /**
     * 创建属性值
     * 注意，如果已经存在该属性值，直接返回它的编号即可
     *
     * @param createReqVO 创建属性值请求
     * @return 属性值 Id
     */
    Long createPropertyValue(@Valid PropertyValueSaveReqVO createReqVO);

    /**
     * 更新属性值
     *
     * @param updateReqVO 更新属性值请求
     */
    void updatePropertyValue(@Valid PropertyValueSaveReqVO updateReqVO);

    /**
     * 删除属性值
     *
     * @param id 属性值 Id
     */
    void deletePropertyValue(Long id);

    /**
     * 获取属性值
     *
     * @param id 属性值 Id
     * @return 属性值
     */
    PropertyValueDO getPropertyValue(Long id);

    /**
     * 获取属性值分页列表
     *
     * @param pageVO 属性值分页请求
     * @return 属性值分页列表
     */
    PageResult<PropertyValueDO> getPropertyValuePage(@Valid PropertyValuePageReqVO pageVO);

    /**
     * 通过属性 Ids，获取属性值列表
     *
     * @param propertyIds 属性 Ids
     * @return 属性值列表
     */
    List<PropertyValueDO> getPropertyValueListByPropertyId(Collection<Long> propertyIds);

    /**
     * 通过属性 Id 获取属性值数量
     *
     * @param propertyId 属性 Id
     * @return 属性值数量
     */
    Integer getPropertyValueCountByPropertyId(Long propertyId);

    /**
     * 通过属性 Id 删除属性值
     *
     * @param propertyId 属性 Id
     */
    void deletePropertyValueByPropertyId(Long propertyId);
}
