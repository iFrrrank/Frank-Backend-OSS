package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmSalaryOptionDO;

import java.util.List;

public interface HrmSalaryOptionService {

    /**
     * 获取已启用的薪资项列表
     *
     * @param adjustable 是否只查询可调薪项
     * @return 薪资项列表
     */
    default List<HrmSalaryOptionDO> getSalaryOptionList(Boolean adjustable) {
        return getSalaryOptionList(adjustable, null);
    }

    /**
     * 获取已启用的薪资项列表
     *
     * @param adjustable 是否只查询可调薪项
     * @param visible    是否只查询显示项
     * @return 薪资项列表
     */
    List<HrmSalaryOptionDO> getSalaryOptionList(Boolean adjustable, Boolean visible);
}
