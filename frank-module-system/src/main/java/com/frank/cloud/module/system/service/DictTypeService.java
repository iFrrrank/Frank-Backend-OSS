package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.DictTypeDO;
import com.frank.cloud.module.system.entity.vo.DictTypePageReqVO;
import com.frank.cloud.module.system.entity.vo.DictTypeSaveReqVO;

import java.util.List;

public interface DictTypeService {

    /**
     * 创建字典类型
     *
     * @param createReqVO 创建字典类型请求
     * @return 字典类型 Id
     */
    Long createDictType(DictTypeSaveReqVO createReqVO);

    /**
     * 修改字典类型
     *
     * @param updateReqVO 修改字典类型请求
     */
    void updateDictType(DictTypeSaveReqVO updateReqVO);

    /**
     * 删除字典类型
     *
     * @param id 字典类型 Id
     */
    void deleteDictType(Long id);

    /**
     * 获取字典类型详情
     *
     * @param type 字典类型
     * @return 字典类型详情
     */
    DictTypeDO getDictType(String type);

    /**
     * 获取字典类型详情
     *
     * @param id 字典类型 Id
     * @return 字典类型详情
     */
    DictTypeDO getDictType(Long id);

    /**
     * 获取字典类型分页列表
     *
     * @param pageReqVO 分页请求
     * @return 字典类型分页列表
     */
    PageResult<DictTypeDO> getDictTypePage(DictTypePageReqVO pageReqVO);

    /**
     * 获取全部字典类型列表
     *
     * @return 全部字典类型列表
     */
    List<DictTypeDO> getDictTypeList();
}
