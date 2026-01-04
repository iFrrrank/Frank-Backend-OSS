package com.frank.cloud.module.product.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.PropertyDO;
import com.frank.cloud.module.product.entity.vo.PropertyPageReqVO;
import com.frank.cloud.module.product.entity.vo.PropertySaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface PropertyService {

    /**
     * 创建属性
     *
     * @param createReqVO 创建属性请求
     * @return 属性 Id
     */
    Long createProperty(@Valid PropertySaveReqVO createReqVO);

    /**
     * 更新属性
     *
     * @param updateReqVO 更新属性请求
     */
    void updateProperty(@Valid PropertySaveReqVO updateReqVO);

    /**
     * 删除属性
     *
     * @param id 属性 Id
     */
    void deleteProperty(Long id);

    /**
     * 获取属性
     *
     * @param id 属性 Id
     * @return 属性
     */
    PropertyDO getProperty(Long id);

    /**
     * 获取属性分页列表
     *
     * @param pageVO 属性分页列表请求
     * @return 属性分页列表
     */
    PageResult<PropertyDO> getPropertyPage(@Valid PropertyPageReqVO pageVO);

    /**
     * 获取属性项精简列表
     *
     * @return 属性项精简列表
     */
    List<PropertyDO> getPropertySimpleList();

    /**
     * 根据属性 Ids 获取属性数组
     *
     * @param ids 属性 Ids
     * @return 属性数组
     */
    List<PropertyDO> getPropertyList(Collection<Long> ids);
}
