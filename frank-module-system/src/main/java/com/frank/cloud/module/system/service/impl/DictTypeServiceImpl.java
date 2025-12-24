package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.module.system.entity.DictTypeDO;
import com.frank.cloud.module.system.mapper.DictTypeMapper;
import com.frank.cloud.module.system.service.DictTypeService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class DictTypeServiceImpl implements DictTypeService {

    @Resource
    private DictTypeMapper dictTypeMapper;

    /**
     * 获取字典类型详情
     *
     * @param type 字典类型
     * @return 字典类型详情
     */
    @Override
    public DictTypeDO getDictType(String type) {
        return dictTypeMapper.selectByType(type);
    }
}
