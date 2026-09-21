package com.frank.cloud.module.hrm.service;

import java.util.List;

public interface HrmConfigService {

    /**
     * 获取指定类型的配置值列表
     *
     * @param type 配置类型
     * @return 配置值列表
     */
    List<String> getConfigValueList(Integer type);

    /**
     * 替换指定类型的配置值列表
     *
     * @param type   配置类型
     * @param values 配置值列表
     */
    void replaceConfigValueList(Integer type, List<String> values);
}
