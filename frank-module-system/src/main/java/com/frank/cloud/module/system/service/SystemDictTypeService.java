package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemDictTypeDO;
import com.frank.cloud.module.system.entity.vo.SystemDictTypePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemDictTypeSaveReqVO;

import java.util.List;

public interface SystemDictTypeService {

    /**
     * 创建字典类型
     *
     * @param createReqVO 创建字典类型请求
     * @return 字典类型 Id
     */
    Long createDictType(SystemDictTypeSaveReqVO createReqVO);

    /**
     * 修改字典类型
     *
     * @param updateReqVO 修改字典类型请求
     */
    void updateDictType(SystemDictTypeSaveReqVO updateReqVO);

    /**
     * 删除字典类型
     *
     * @param id 字典类型 Id
     */
    void deleteDictType(Long id);

    /**
     * 批量删除字典类型
     *
     * @param ids 字典类型 Ids
     */
    void deleteDictTypeList(List<Long> ids);

    /**
     * 获取字典类型详情
     *
     * @param type 字典类型
     * @return 字典类型详情
     */
    SystemDictTypeDO getDictType(String type);

    /**
     * 获取字典类型详情
     *
     * @param id 字典类型 Id
     * @return 字典类型详情
     */
    SystemDictTypeDO getDictType(Long id);

    /**
     * 获取字典类型的分页列表
     *
     * @param pageReqVO 字典类型分页请求
     * @return 字典类型的分页列表
     */
    PageResult<SystemDictTypeDO> getDictTypePage(SystemDictTypePageReqVO pageReqVO);

    /**
     * 获取全部字典类型列表
     *
     * @return 全部字典类型列表
     */
    List<SystemDictTypeDO> getDictTypeList();
}
