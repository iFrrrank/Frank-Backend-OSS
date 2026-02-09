package com.frank.cloud.module.product.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.ProductPropertyDO;
import com.frank.cloud.module.product.entity.vo.ProductPropertyPageReqVO;
import com.frank.cloud.module.product.entity.vo.ProductPropertySaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface ProductPropertyService {

    /**
     * 创建属性
     *
     * @param createReqVO 创建属性请求
     * @return 属性 Id
     */
    Long createProperty(@Valid ProductPropertySaveReqVO createReqVO);

    /**
     * 更新属性
     *
     * @param updateReqVO 更新属性请求
     */
    void updateProperty(@Valid ProductPropertySaveReqVO updateReqVO);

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
    ProductPropertyDO getProperty(Long id);

    /**
     * 获取属性分页列表
     *
     * @param pageVO 属性分页列表请求
     * @return 属性分页列表
     */
    PageResult<ProductPropertyDO> getPropertyPage(@Valid ProductPropertyPageReqVO pageVO);

    /**
     * 获取属性项精简列表
     *
     * @return 属性项精简列表
     */
    List<ProductPropertyDO> getPropertySimpleList();

    /**
     * 根据属性 Ids 获取属性数组
     *
     * @param ids 属性 Ids
     * @return 属性数组
     */
    List<ProductPropertyDO> getPropertyList(Collection<Long> ids);
}
