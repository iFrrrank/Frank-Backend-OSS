package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.crm.entity.ProductDO;
import com.frank.cloud.module.crm.mapper.ProductMapper;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.crm.service.ProductCategoryService;
import com.frank.cloud.module.crm.service.ProductService;
import com.frank.cloud.module.enums.CrmProductStatusEnum;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_NOT_ENABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_NOT_EXISTS;

@Service
public class ProductServiceImpl implements ProductService {

    @Resource
    private ProductMapper productMapper;

    @Resource
    private ProductCategoryService productCategoryService;

    @Resource
    private PermissionService permissionService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 校验产品的有效性
     *
     * @param ids 产品 Ids
     * @return 产品列表
     */
    @Override
    public List<ProductDO> validProductList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        List<ProductDO> list = productMapper.selectByIds(ids);
        Map<Long, ProductDO> productMap = convertMap(list, ProductDO::getId);
        for (Long id : ids) {
            ProductDO product = productMap.get(id);
            if (productMap.get(id) == null) {
                throw exception(PRODUCT_NOT_EXISTS);
            }
            if (CrmProductStatusEnum.isDisable(product.getStatus())) {
                throw exception(PRODUCT_NOT_ENABLE, product.getName());
            }
        }
        return list;
    }

    /**
     * 获取产品列表
     *
     * @param ids 产品 Ids
     * @return 产品列表
     */
    @Override
    public List<ProductDO> getProductList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return productMapper.selectByIds(ids);
    }

    /**
     * 获取产品数量
     *
     * @param categoryId 产品分类 Id
     * @return 产品数量
     */
    @Override
    public Long getProductByCategoryId(Long categoryId) {
        return productMapper.selectCountByCategoryId(categoryId);
    }
}
