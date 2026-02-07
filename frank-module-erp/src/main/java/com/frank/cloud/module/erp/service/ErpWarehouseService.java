package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpWarehouseDO;
import com.frank.cloud.module.erp.entity.vo.ErpWarehousePageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpWarehouseSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface ErpWarehouseService {

    /**
     * 创建仓库
     *
     * @param createReqVO 创建仓库请求
     * @return 仓库 Id
     */
    Long createWarehouse(@Valid ErpWarehouseSaveReqVO createReqVO);

    /**
     * 更新仓库
     *
     * @param updateReqVO 更新仓库请求
     */
    void updateWarehouse(@Valid ErpWarehouseSaveReqVO updateReqVO);

    /**
     * 更新仓库默认状态
     *
     * @param id            仓库 Id
     * @param defaultStatus 仓库默认状态
     */
    void updateWarehouseDefaultStatus(Long id, Boolean defaultStatus);

    /**
     * 删除仓库
     *
     * @param id 仓库 Id
     */
    void deleteWarehouse(Long id);

    /**
     * 获取仓库
     *
     * @param id 仓库 Id
     * @return 仓库
     */
    ErpWarehouseDO getWarehouse(Long id);

    /**
     * 获取仓库分页列表
     *
     * @param pageReqVO 仓库分页请求
     * @return 仓库分页列表
     */
    PageResult<ErpWarehouseDO> getWarehousePage(@Valid ErpWarehousePageReqVO pageReqVO);

    /**
     * 获取指定状态的仓库列表
     *
     * @param status 仓库状态
     * @return 仓库列表
     */
    List<ErpWarehouseDO> getWarehouseListByStatus(Integer status);

    /**
     * 校验仓库列表的有效性
     *
     * @param ids 仓库列表 Ids
     * @return 仓库列表
     */
    List<ErpWarehouseDO> validWarehouseList(Collection<Long> ids);

    /**
     * 获取仓库 Map
     *
     * @param ids 仓库 Ids
     * @return 仓库 Map
     */
    default Map<Long, ErpWarehouseDO> getWarehouseMap(Collection<Long> ids) {
        return convertMap(getWarehouseList(ids), ErpWarehouseDO::getId);
    }

    /**
     * 获取仓库列表
     *
     * @param ids 仓库 Ids
     * @return 仓库列表
     */
    List<ErpWarehouseDO> getWarehouseList(Collection<Long> ids);
}
