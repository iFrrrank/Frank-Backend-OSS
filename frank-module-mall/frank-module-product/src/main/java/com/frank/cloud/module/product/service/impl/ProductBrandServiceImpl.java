package com.frank.cloud.module.product.service.impl;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.ProductBrandDO;
import com.frank.cloud.module.product.entity.convert.ProductBrandConvert;
import com.frank.cloud.module.product.entity.vo.ProductBrandCreateReqVO;
import com.frank.cloud.module.product.entity.vo.ProductBrandListReqVO;
import com.frank.cloud.module.product.entity.vo.ProductBrandPageReqVO;
import com.frank.cloud.module.product.entity.vo.ProductBrandUpdateReqVO;
import com.frank.cloud.module.product.mapper.ProductBrandMapper;
import com.frank.cloud.module.product.service.ProductBrandService;
import com.google.common.annotations.VisibleForTesting;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BRAND_DISABLED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BRAND_NAME_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BRAND_NOT_EXISTS;

@Service
public class ProductBrandServiceImpl implements ProductBrandService {

    @Resource
    private ProductBrandMapper brandMapper;

    /**
     * 创建品牌
     *
     * @param createReqVO 创建品牌请求
     * @return 品牌 Id
     */
    @Override
    public Long createBrand(ProductBrandCreateReqVO createReqVO) {
        // 校验
        validateBrandNameUnique(null, createReqVO.getName());

        // 插入
        ProductBrandDO brand = ProductBrandConvert.INSTANCE.convert(createReqVO);
        brandMapper.insert(brand);
        // 返回
        return brand.getId();
    }

    /**
     * 更新品牌
     *
     * @param updateReqVO 更新品牌请求
     */
    @Override
    public void updateBrand(ProductBrandUpdateReqVO updateReqVO) {
        // 校验品牌是否存在
        validateBrandExists(updateReqVO.getId());
        validateBrandNameUnique(updateReqVO.getId(), updateReqVO.getName());
        // 更新
        ProductBrandDO updateObj = ProductBrandConvert.INSTANCE.convert(updateReqVO);
        brandMapper.updateById(updateObj);
    }

    /**
     * 删除品牌
     *
     * @param id 品牌 Id
     */
    @Override
    public void deleteBrand(Long id) {
        // 校验存在
        validateBrandExists(id);
        // 删除
        brandMapper.deleteById(id);
    }

    /**
     * 获取品牌
     *
     * @param id 品牌 Id
     * @return 品牌
     */
    @Override
    public ProductBrandDO getBrand(Long id) {
        return brandMapper.selectById(id);
    }

    /**
     * 获取品牌精简信息列表
     *
     * @param status 品牌状态
     * @return 品牌精简信息列表
     */
    @Override
    public List<ProductBrandDO> getSimpleBrandList(Integer status) {
        return brandMapper.selectListByStatus(status);
    }

    /**
     * 获取品牌分页列表
     *
     * @param pageVO 品牌分页请求
     * @return 品牌分页列表
     */
    @Override
    public PageResult<ProductBrandDO> getBrandPage(ProductBrandPageReqVO pageVO) {
        return brandMapper.selectPage(pageVO);
    }

    /**
     * 获取品牌列表
     *
     * @param listVO 品牌列表请求
     * @return 品牌列表
     */
    @Override
    public List<ProductBrandDO> getBrandList(ProductBrandListReqVO listVO) {
        return brandMapper.selectList(listVO);
    }

    /**
     * 校验商品品牌是否合法
     *
     * @param id 品牌 Id
     */
    @Override
    public void validateProductBrand(Long id) {
        ProductBrandDO brand = brandMapper.selectById(id);
        if (brand == null) {
            throw exception(BRAND_NOT_EXISTS);
        }
        if (brand.getStatus().equals(CommonStatusEnum.DISABLE.getStatus())) {
            throw exception(BRAND_DISABLED);
        }
    }

    /**
     * 校验品牌名称是否唯一
     *
     * @param id   品牌 Id
     * @param name 品牌名称
     */
    @VisibleForTesting
    public void validateBrandNameUnique(Long id, String name) {
        ProductBrandDO brand = brandMapper.selectByName(name);
        if (brand == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的字典类型
        if (id == null) {
            throw exception(BRAND_NAME_EXISTS);
        }
        if (!brand.getId().equals(id)) {
            throw exception(BRAND_NAME_EXISTS);
        }
    }

    /**
     * 校验品牌是否存在
     *
     * @param id 品牌 Id
     */
    private void validateBrandExists(Long id) {
        if (brandMapper.selectById(id) == null) {
            throw exception(BRAND_NOT_EXISTS);
        }
    }
}
