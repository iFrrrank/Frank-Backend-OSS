package com.frank.cloud.module.erp.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.erp.entity.ErpProductCategoryDO;
import com.frank.cloud.module.erp.entity.ErpProductDO;
import com.frank.cloud.module.erp.entity.ErpProductUnitDO;
import com.frank.cloud.module.erp.entity.vo.ErpProductPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpProductRespVO;
import com.frank.cloud.module.erp.entity.vo.ProductSaveReqVO;
import com.frank.cloud.module.erp.mapper.ErpProductMapper;
import com.frank.cloud.module.erp.service.ErpProductCategoryService;
import com.frank.cloud.module.erp.service.ErpProductService;
import com.frank.cloud.module.erp.service.ErpProductUnitService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_NOT_ENABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_NOT_EXISTS;

@Service
public class ErpProductServiceImpl implements ErpProductService {

    @Resource
    private ErpProductMapper productMapper;

    @Resource
    private ErpProductCategoryService productCategoryService;

    @Resource
    private ErpProductUnitService productUnitService;

    /**
     * 创建产品
     *
     * @param createReqVO 创建产品请求
     * @return 产品 Id
     */
    @Override
    public Long createProduct(ProductSaveReqVO createReqVO) {
        // 插入
        ErpProductDO product = BeanUtils.toBean(createReqVO, ErpProductDO.class);
        productMapper.insert(product);
        // 返回
        return product.getId();
    }

    /**
     * 更新产品
     *
     * @param updateReqVO 更新产品请求
     */
    @Override
    public void updateProduct(ProductSaveReqVO updateReqVO) {
        // 校验产品是否存在
        validateProductExists(updateReqVO.getId());
        // 更新
        ErpProductDO updateObj = BeanUtils.toBean(updateReqVO, ErpProductDO.class);
        productMapper.updateById(updateObj);
    }

    /**
     * 删除产品
     *
     * @param id 产品 Id
     */
    @Override
    public void deleteProduct(Long id) {
        // 校验产品是否存在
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
    public ErpProductDO getProduct(Long id) {
        return productMapper.selectById(id);
    }

    /**
     * 获取产品分页列表
     *
     * @param pageReqVO 产品分页请求
     * @return 产品分页列表
     */
    @Override
    public PageResult<ErpProductRespVO> getProductVOPage(ErpProductPageReqVO pageReqVO) {
        PageResult<ErpProductDO> pageResult = productMapper.selectPage(pageReqVO);
        return new PageResult<>(buildProductVOList(pageResult.getList()), pageResult.getTotal());
    }

    /**
     * 获取指定状态的产品列表
     *
     * @param status 产品状态
     * @return 产品列表
     */
    @Override
    public List<ErpProductRespVO> getProductVOListByStatus(Integer status) {
        List<ErpProductDO> list = productMapper.selectListByStatus(status);
        return buildProductVOList(list);
    }

    /**
     * 通过产品分类 Id 获取产品数量
     *
     * @param categoryId 产品分类 Id
     * @return 产品数量
     */
    @Override
    public Long getProductCountByCategoryId(Long categoryId) {
        return productMapper.selectCountByCategoryId(categoryId);
    }

    /**
     * 通过产品单位 Id 获取产品数量
     *
     * @param unitId 产品单位 Id
     * @return 产品数量
     */
    @Override
    public Long getProductCountByUnitId(Long unitId) {
        return productMapper.selectCountByUnitId(unitId);
    }

    /**
     * 校验产品列表的有效性
     *
     * @param ids 产品 Ids
     * @return 产品列表
     */
    @Override
    public List<ErpProductDO> validProductList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        List<ErpProductDO> list = productMapper.selectByIds(ids);
        Map<Long, ErpProductDO> productMap = convertMap(list, ErpProductDO::getId);
        for (Long id : ids) {
            ErpProductDO product = productMap.get(id);
            if (productMap.get(id) == null) {
                throw exception(PRODUCT_NOT_EXISTS);
            }
            if (CommonStatusEnum.isDisable(product.getStatus())) {
                throw exception(PRODUCT_NOT_ENABLE, product.getName());
            }
        }
        return list;
    }

    /**
     * 获取产品 VO 列表
     *
     * @param ids 产品 Ids
     * @return 产品 VO 列表
     */
    @Override
    public List<ErpProductRespVO> getProductVOList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        List<ErpProductDO> list = productMapper.selectByIds(ids);
        return buildProductVOList(list);
    }

    /**
     * 校验产品是否存在
     *
     * @param id 产品 Id
     */
    private void validateProductExists(Long id) {
        if (productMapper.selectById(id) == null) {
            throw exception(PRODUCT_NOT_EXISTS);
        }
    }

    /**
     * 构建产品列表
     *
     * @param list 产品列表
     * @return 产品列表
     */
    private List<ErpProductRespVO> buildProductVOList(List<ErpProductDO> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        Map<Long, ErpProductCategoryDO> categoryMap = productCategoryService.getProductCategoryMap(convertSet(list, ErpProductDO::getCategoryId));
        Map<Long, ErpProductUnitDO> unitMap = productUnitService.getProductUnitMap(convertSet(list, ErpProductDO::getUnitId));
        return BeanUtils.toBean(list, ErpProductRespVO.class, product -> {
            MapUtils.findAndThen(categoryMap, product.getCategoryId(), category -> product.setCategoryName(category.getName()));
            MapUtils.findAndThen(unitMap, product.getUnitId(), unit -> product.setUnitName(unit.getName()));
        });
    }
}
