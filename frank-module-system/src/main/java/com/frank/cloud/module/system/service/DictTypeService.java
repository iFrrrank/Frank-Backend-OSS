package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.DictTypeDO;
import com.frank.cloud.module.system.entity.vo.DictTypeSaveReqVO;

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
}
