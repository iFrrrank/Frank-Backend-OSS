package com.frank.cloud.module.erp.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.erp.entity.ErpWarehouseDO;
import com.frank.cloud.module.erp.entity.vo.ErpWarehousePageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpWarehouseSaveReqVO;
import com.frank.cloud.module.erp.mapper.ErpWarehouseMapper;
import com.frank.cloud.module.erp.service.ErpWarehouseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.module.constants.ErrorCodeConstants.WAREHOUSE_NOT_ENABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.WAREHOUSE_NOT_EXISTS;

@Service
public class ErpWarehouseServiceImpl implements ErpWarehouseService {

    @Resource
    private ErpWarehouseMapper warehouseMapper;

    /**
     * 创建仓库
     *
     * @param createReqVO 创建仓库请求
     * @return 仓库 Id
     */
    @Override
    public Long createWarehouse(ErpWarehouseSaveReqVO createReqVO) {
        // 插入
        ErpWarehouseDO warehouse = BeanUtils.toBean(createReqVO, ErpWarehouseDO.class);
        warehouseMapper.insert(warehouse);
        // 返回
        return warehouse.getId();
    }

    /**
     * 更新仓库
     *
     * @param updateReqVO 更新仓库请求
     */
    @Override
    public void updateWarehouse(ErpWarehouseSaveReqVO updateReqVO) {
        // 校验仓库是否存在
        validateWarehouseExists(updateReqVO.getId());
        // 更新
        ErpWarehouseDO updateObj = BeanUtils.toBean(updateReqVO, ErpWarehouseDO.class);
        warehouseMapper.updateById(updateObj);
    }

    /**
     * 更新仓库默认状态
     *
     * @param id            仓库 Id
     * @param defaultStatus 仓库默认状态
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateWarehouseDefaultStatus(Long id, Boolean defaultStatus) {
        // 1. 校验仓库是否存在
        validateWarehouseExists(id);

        // 2.1 如果开启，则需要关闭所有其它的默认
        if (defaultStatus) {
            ErpWarehouseDO warehouse = warehouseMapper.selectByDefaultStatus();
            if (warehouse != null) {
                warehouseMapper.updateById(new ErpWarehouseDO().setId(warehouse.getId()).setDefaultStatus(false));
            }
        }
        // 2.2 更新对应的默认状态
        warehouseMapper.updateById(new ErpWarehouseDO().setId(id).setDefaultStatus(defaultStatus));
    }

    /**
     * 删除仓库
     *
     * @param id 仓库 Id
     */
    @Override
    public void deleteWarehouse(Long id) {
        // 校验仓库是否存在
        validateWarehouseExists(id);
        // 删除
        warehouseMapper.deleteById(id);
    }

    /**
     * 获取仓库
     *
     * @param id 仓库 Id
     * @return 仓库
     */
    @Override
    public ErpWarehouseDO getWarehouse(Long id) {
        return warehouseMapper.selectById(id);
    }

    /**
     * 获取仓库分页列表
     *
     * @param pageReqVO 仓库分页请求
     * @return 仓库分页列表
     */
    @Override
    public PageResult<ErpWarehouseDO> getWarehousePage(ErpWarehousePageReqVO pageReqVO) {
        return warehouseMapper.selectPage(pageReqVO);
    }

    /**
     * 获取指定状态的仓库列表
     *
     * @param status 仓库状态
     * @return 仓库列表
     */
    @Override
    public List<ErpWarehouseDO> getWarehouseListByStatus(Integer status) {
        return warehouseMapper.selectListByStatus(status);
    }

    /**
     * 校验仓库列表的有效性
     *
     * @param ids 仓库列表 Ids
     * @return 仓库列表
     */
    @Override
    public List<ErpWarehouseDO> validWarehouseList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        List<ErpWarehouseDO> list = warehouseMapper.selectByIds(ids);
        Map<Long, ErpWarehouseDO> warehouseMap = convertMap(list, ErpWarehouseDO::getId);
        for (Long id : ids) {
            ErpWarehouseDO warehouse = warehouseMap.get(id);
            if (warehouseMap.get(id) == null) {
                throw exception(WAREHOUSE_NOT_EXISTS);
            }
            if (CommonStatusEnum.isDisable(warehouse.getStatus())) {
                throw exception(WAREHOUSE_NOT_ENABLE, warehouse.getName());
            }
        }
        return list;
    }

    /**
     * 获取仓库列表
     *
     * @param ids 仓库 Ids
     * @return 仓库列表
     */
    @Override
    public List<ErpWarehouseDO> getWarehouseList(Collection<Long> ids) {
        return warehouseMapper.selectByIds(ids);
    }

    /**
     * 校验仓库是否存在
     *
     * @param id 仓库 Id
     */
    private void validateWarehouseExists(Long id) {
        if (warehouseMapper.selectById(id) == null) {
            throw exception(WAREHOUSE_NOT_EXISTS);
        }
    }
}
