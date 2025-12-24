package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.vo.DictDataSaveReqVO;

public interface DictDataService {

    /**
     * 创建字典数据
     *
     * @param createReqVO 字典数据信息
     * @return 字典数据编号
     */
    Long createDictData(DictDataSaveReqVO createReqVO);

    /**
     * 修改字典数据
     *
     * @param updateReqVO 修改字典数据请求
     */
    void updateDictData(DictDataSaveReqVO updateReqVO);

    /**
     * 删除字典数据
     *
     * @param id 字典数据 Id
     */
    void deleteDictData(Long id);
}
