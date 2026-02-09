package com.frank.cloud.module.product.service.impl;

import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.product.entity.ProductPropertyDO;
import com.frank.cloud.module.product.entity.vo.ProductPropertyPageReqVO;
import com.frank.cloud.module.product.entity.vo.ProductPropertySaveReqVO;
import com.frank.cloud.module.product.mapper.ProductPropertyMapper;
import com.frank.cloud.module.product.service.ProductPropertyService;
import com.frank.cloud.module.product.service.ProductPropertyValueService;
import com.frank.cloud.module.product.service.ProductSkuService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROPERTY_DELETE_FAIL_VALUE_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROPERTY_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PROPERTY_NOT_EXISTS;

@Service
public class ProductPropertyServiceImpl implements ProductPropertyService {

    @Resource
    private ProductPropertyMapper propertyMapper;

    @Resource
    private ProductSkuService skuService;

    @Resource
    @Lazy
    private ProductPropertyValueService propertyValueService;

    /**
     * 创建属性
     *
     * @param createReqVO 创建属性请求
     * @return 属性 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProperty(ProductPropertySaveReqVO createReqVO) {
        // 如果已经添加过该属性项，直接返回
        ProductPropertyDO dbProperty = propertyMapper.selectByName(createReqVO.getName());
        if (dbProperty != null) {
            return dbProperty.getId();
        }

        // 插入
        ProductPropertyDO property = BeanUtils.toBean(createReqVO, ProductPropertyDO.class);
        propertyMapper.insert(property);
        return property.getId();
    }

    /**
     * 更新属性
     *
     * @param updateReqVO 更新属性请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProperty(ProductPropertySaveReqVO updateReqVO) {
        validatePropertyExists(updateReqVO.getId());
        // 校验名字重复
        ProductPropertyDO property = propertyMapper.selectByName(updateReqVO.getName());
        if (property != null && ObjUtil.notEqual(property.getId(), updateReqVO.getId())) {
            throw exception(PROPERTY_EXISTS);
        }

        // 更新
        ProductPropertyDO updateObj = BeanUtils.toBean(updateReqVO, ProductPropertyDO.class);
        propertyMapper.updateById(updateObj);
        // 更新 sku 相关属性
        skuService.updateSkuProperty(updateObj.getId(), updateObj.getName());
    }

    /**
     * 删除属性
     *
     * @param id 属性 Id
     */
    @Override
    public void deleteProperty(Long id) {
        // 校验存在
        validatePropertyExists(id);
        // 校验其下是否有规格值
        if (propertyValueService.getPropertyValueCountByPropertyId(id) > 0) {
            throw exception(PROPERTY_DELETE_FAIL_VALUE_EXISTS);
        }

        // 删除
        propertyMapper.deleteById(id);
        // 同步删除属性值
        propertyValueService.deletePropertyValueByPropertyId(id);
    }

    /**
     * 获取属性
     *
     * @param id 属性 Id
     * @return 属性
     */
    @Override
    public ProductPropertyDO getProperty(Long id) {
        return propertyMapper.selectById(id);
    }

    /**
     * 获取属性分页列表
     *
     * @param pageVO 属性分页列表请求
     * @return 属性分页列表
     */
    @Override
    public PageResult<ProductPropertyDO> getPropertyPage(ProductPropertyPageReqVO pageVO) {
        return propertyMapper.selectPage(pageVO);
    }

    /**
     * 获取属性项精简列表
     *
     * @return 属性项精简列表
     */
    @Override
    public List<ProductPropertyDO> getPropertySimpleList() {
        return propertyMapper.selectList();
    }

    /**
     * 根据属性 Ids 获取属性数组
     *
     * @param ids 属性 Ids
     * @return 属性数组
     */
    @Override
    public List<ProductPropertyDO> getPropertyList(Collection<Long> ids) {
        return propertyMapper.selectByIds(ids);
    }

    /**
     * 校验属性是否存在
     *
     * @param id 属性 Id
     */
    private void validatePropertyExists(Long id) {
        if (propertyMapper.selectById(id) == null) {
            throw exception(PROPERTY_NOT_EXISTS);
        }
    }
}
