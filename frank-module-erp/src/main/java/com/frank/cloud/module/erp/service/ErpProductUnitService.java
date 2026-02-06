package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpProductUnitDO;
import com.frank.cloud.module.erp.entity.vo.ErpProductUnitPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpProductUnitSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface ErpProductUnitService {

    /**
     * 创建产品单位
     *
     * @param createReqVO 创建产品单位请求
     * @return 产品单位 Id
     */
    Long createProductUnit(@Valid ErpProductUnitSaveReqVO createReqVO);

    /**
     * 更新产品单位
     *
     * @param updateReqVO 更新产品单位请求
     */
    void updateProductUnit(@Valid ErpProductUnitSaveReqVO updateReqVO);

    /**
     * 删除产品单位
     *
     * @param id 产品单位 Id
     */
    void deleteProductUnit(Long id);

    /**
     * 获取产品单位
     *
     * @param id 产品单位 Id
     * @return 产品单位
     */
    ErpProductUnitDO getProductUnit(Long id);

    /**
     * 获取产品单位分页列表
     *
     * @param pageReqVO 产品单位分页请求
     * @return 产品单位分页列表
     */
    PageResult<ErpProductUnitDO> getProductUnitPage(@Valid ErpProductUnitPageReqVO pageReqVO);

    /**
     * 获取指定状态的产品单位列表
     *
     * @param status 产品状态
     * @return 产品单位列表
     */
    List<ErpProductUnitDO> getProductUnitListByStatus(Integer status);

    /**
     * 获取产品单位 Map
     *
     * @param ids 产品单位 Ids
     * @return 产品单位 Map
     */
    default Map<Long, ErpProductUnitDO> getProductUnitMap(Collection<Long> ids) {
        return convertMap(getProductUnitList(ids), ErpProductUnitDO::getId);
    }

    /**
     * 获取产品单位列表
     *
     * @param ids 产品单位 Ids
     * @return 产品单位列表
     */
    List<ErpProductUnitDO> getProductUnitList(Collection<Long> ids);
}
