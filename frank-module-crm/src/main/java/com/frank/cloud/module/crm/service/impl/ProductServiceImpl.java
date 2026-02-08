package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.crm.entity.ProductCategoryDO;
import com.frank.cloud.module.crm.entity.ProductDO;
import com.frank.cloud.module.crm.entity.bo.PermissionCreateReqBO;
import com.frank.cloud.module.crm.entity.vo.ProductPageReqVO;
import com.frank.cloud.module.crm.entity.vo.ProductSaveReqVO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
import com.frank.cloud.module.crm.mapper.ProductMapper;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.crm.service.ProductCategoryService;
import com.frank.cloud.module.crm.service.ProductService;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import com.frank.cloud.module.enums.CrmProductStatusEnum;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_CATEGORY_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_NOT_ENABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_NO_EXISTS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_PRODUCT_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_PRODUCT_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_PRODUCT_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_PRODUCT_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_PRODUCT_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_PRODUCT_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_PRODUCT_UPDATE_SUCCESS;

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
     * 创建产品
     *
     * @param createReqVO 创建产品请求
     * @return 产品 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_PRODUCT_TYPE, subType = CRM_PRODUCT_CREATE_SUB_TYPE, bizNo = "{{#productId}}", success = CRM_PRODUCT_CREATE_SUCCESS)
    public Long createProduct(ProductSaveReqVO createReqVO) {
        // 1. 校验产品
        adminUserApi.validateUserList(Collections.singleton(createReqVO.getOwnerUserId())).checkError();
        validateProductNoDuplicate(null, createReqVO.getNo());
        validateProductCategoryExists(createReqVO.getCategoryId());

        // 2. 插入产品
        ProductDO product = BeanUtils.toBean(createReqVO, ProductDO.class);
        productMapper.insert(product);

        // 3. 插入数据权限
        permissionService.createPermission(new PermissionCreateReqBO().setUserId(product.getOwnerUserId())
                .setBizType(CrmBizTypeEnum.CRM_PRODUCT.getType()).setBizId(product.getId())
                .setLevel(CrmPermissionLevelEnum.OWNER.getLevel()));

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("productId", product.getId());
        return product.getId();
    }

    /**
     * 更新产品
     *
     * @param updateReqVO 更新产品请求
     */
    @Override
    @LogRecord(type = CRM_PRODUCT_TYPE, subType = CRM_PRODUCT_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = CRM_PRODUCT_UPDATE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_PRODUCT, bizId = "#updateReqVO.id", level = CrmPermissionLevelEnum.WRITE)
    public void updateProduct(ProductSaveReqVO updateReqVO) {
        // 1. 校验产品
        // 不修改负责人
        updateReqVO.setOwnerUserId(null);
        ProductDO crmProductDO = validateProductExists(updateReqVO.getId());
        validateProductNoDuplicate(updateReqVO.getId(), updateReqVO.getNo());
        validateProductCategoryExists(updateReqVO.getCategoryId());

        // 2. 更新产品
        ProductDO updateObj = BeanUtils.toBean(updateReqVO, ProductDO.class);
        productMapper.updateById(updateObj);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(crmProductDO, ProductSaveReqVO.class));

    }

    /**
     * 删除产品
     *
     * @param id 产品 Id
     */
    @Override
    @LogRecord(type = CRM_PRODUCT_TYPE, subType = CRM_PRODUCT_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = CRM_PRODUCT_DELETE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_PRODUCT, bizId = "#id", level = CrmPermissionLevelEnum.OWNER)
    public void deleteProduct(Long id) {
        // 校验存在
        validateProductExists(id);
        // 删除
        productMapper.deleteById(id);
    }

    /**
     * 获取产品
     *
     * @param id 产品 Id
     * @return 产品
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_PRODUCT, bizId = "#id", level = CrmPermissionLevelEnum.READ)
    public ProductDO getProduct(Long id) {
        return productMapper.selectById(id);
    }

    /**
     * 获取指定状态的产品列表
     *
     * @param status 产品状态
     * @return 产品列表
     */
    @Override
    public List<ProductDO> getProductListByStatus(Integer status) {
        return productMapper.selectListByStatus(status);
    }

    /**
     * 获取产品分页列表
     *
     * @param pageVO 产品分页请求
     * @return 产品分页列表
     */
    @Override
    public PageResult<ProductDO> getProductPage(ProductPageReqVO pageVO) {
        return productMapper.selectPage(pageVO);
    }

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

    /**
     * 校验产品编号是否重复
     *
     * @param id 产品 Id
     * @param no 产品 编号
     */
    private void validateProductNoDuplicate(Long id, String no) {
        ProductDO product = productMapper.selectByNo(no);
        if (product == null
                || product.getId().equals(id)) {
            return;
        }
        throw exception(PRODUCT_NO_EXISTS);
    }

    /**
     * 校验产品分类是否存在
     *
     * @param categoryId 产品分类 Id
     */
    private void validateProductCategoryExists(Long categoryId) {
        ProductCategoryDO category = productCategoryService.getProductCategory(categoryId);
        if (category == null) {
            throw exception(PRODUCT_CATEGORY_NOT_EXISTS);
        }
    }

    /**
     * 校验产品是否存在
     *
     * @param id 产品 Id
     * @return 产品
     */
    private ProductDO validateProductExists(Long id) {
        ProductDO product = productMapper.selectById(id);
        if (product == null) {
            throw exception(PRODUCT_NOT_EXISTS);
        }
        return product;
    }
}
