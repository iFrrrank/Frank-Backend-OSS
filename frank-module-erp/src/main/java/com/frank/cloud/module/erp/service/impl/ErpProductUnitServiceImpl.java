package com.frank.cloud.module.erp.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.erp.entity.ErpProductUnitDO;
import com.frank.cloud.module.erp.entity.vo.ErpProductUnitPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpProductUnitSaveReqVO;
import com.frank.cloud.module.erp.mapper.ErpProductUnitMapper;
import com.frank.cloud.module.erp.service.ErpProductService;
import com.frank.cloud.module.erp.service.ErpProductUnitService;
import org.hibernate.validator.internal.util.stereotypes.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_UNIT_EXITS_PRODUCT;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_UNIT_NAME_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PRODUCT_UNIT_NOT_EXISTS;

@Service
public class ErpProductUnitServiceImpl implements ErpProductUnitService {

    @Resource
    private ErpProductUnitMapper productUnitMapper;

    @Resource
    @Lazy
    private ErpProductService productService;

    /**
     * 创建产品单位
     *
     * @param createReqVO 创建产品单位请求
     * @return 产品单位 Id
     */
    @Override
    public Long createProductUnit(ErpProductUnitSaveReqVO createReqVO) {
        // 1. 校验产品单位名称是否唯一
        validateProductUnitNameUnique(null, createReqVO.getName());
        // 2. 插入
        ErpProductUnitDO unit = BeanUtils.toBean(createReqVO, ErpProductUnitDO.class);
        productUnitMapper.insert(unit);
        return unit.getId();
    }

    /**
     * 更新产品单位
     *
     * @param updateReqVO 更新产品单位请求
     */
    @Override
    public void updateProductUnit(ErpProductUnitSaveReqVO updateReqVO) {
        // 1.1 校验产品单位是否存在
        validateProductUnitExists(updateReqVO.getId());
        // 1.2 校验产品单位名称是否唯一
        validateProductUnitNameUnique(updateReqVO.getId(), updateReqVO.getName());
        // 2. 更新
        ErpProductUnitDO updateObj = BeanUtils.toBean(updateReqVO, ErpProductUnitDO.class);
        productUnitMapper.updateById(updateObj);
    }

    /**
     * 删除产品单位
     *
     * @param id 产品单位 Id
     */
    @Override
    public void deleteProductUnit(Long id) {
        // 1.1 校验存在
        validateProductUnitExists(id);
        // 1.2 校验产品是否使用
        if (productService.getProductCountByUnitId(id) > 0) {
            throw exception(PRODUCT_UNIT_EXITS_PRODUCT);
        }
        // 2. 删除
        productUnitMapper.deleteById(id);
    }

    /**
     * 获取产品单位
     *
     * @param id 产品单位 Id
     * @return 产品单位
     */
    @Override
    public ErpProductUnitDO getProductUnit(Long id) {
        return productUnitMapper.selectById(id);
    }

    /**
     * 获取产品单位分页列表
     *
     * @param pageReqVO 产品单位分页请求
     * @return 产品单位分页列表
     */
    @Override
    public PageResult<ErpProductUnitDO> getProductUnitPage(ErpProductUnitPageReqVO pageReqVO) {
        return productUnitMapper.selectPage(pageReqVO);
    }

    /**
     * 获取指定状态的产品单位列表
     *
     * @param status 产品状态
     * @return 产品单位列表
     */
    @Override
    public List<ErpProductUnitDO> getProductUnitListByStatus(Integer status) {
        return productUnitMapper.selectListByStatus(status);
    }

    /**
     * 获取产品单位列表
     *
     * @param ids 产品单位 Ids
     * @return 产品单位列表
     */
    @Override
    public List<ErpProductUnitDO> getProductUnitList(Collection<Long> ids) {
        return productUnitMapper.selectByIds(ids);
    }

    /**
     * 校验产品单位名称是否唯一
     *
     * @param id   产品单位 Id
     * @param name 产品单位名称
     */
    void validateProductUnitNameUnique(Long id, String name) {
        ErpProductUnitDO unit = productUnitMapper.selectByName(name);
        if (unit == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的字典类型
        if (id == null) {
            throw exception(PRODUCT_UNIT_NAME_DUPLICATE);
        }
        if (!unit.getId().equals(id)) {
            throw exception(PRODUCT_UNIT_NAME_DUPLICATE);
        }
    }

    /**
     * 校验产品单位是否存在
     *
     * @param id 产品单位 Id
     */
    private void validateProductUnitExists(Long id) {
        if (productUnitMapper.selectById(id) == null) {
            throw exception(PRODUCT_UNIT_NOT_EXISTS);
        }
    }
}
