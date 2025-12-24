package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.DictTypeDO;

public interface DictTypeService {

    /**
     * 获取字典类型详情
     *
     * @param type 字典类型
     * @return 字典类型详情
     */
    DictTypeDO getDictType(String type);
}
