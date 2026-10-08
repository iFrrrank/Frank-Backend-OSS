package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmSalaryOptionDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryOptionSaveReqVO;

import java.util.List;

public interface HrmSalaryOptionService {

    /**
     * 创建薪资项
     *
     * @param createReqVO 创建薪资项请求
     * @return 薪资项 Id
     */
    Long createSalaryOption(HrmSalaryOptionSaveReqVO createReqVO);

    /**
     * 更新薪资项启用状态
     *
     * @param id      薪资项 Id
     * @param enabled 是否启用
     */
    void updateSalaryOptionEnabled(Long id, Boolean enabled);

    /**
     * 更新薪资项显示状态
     *
     * @param id      薪资项 Id
     * @param visible 是否显示
     */
    void updateSalaryOptionVisible(Long id, Boolean visible);

    /**
     * 删除薪资项
     *
     * @param id 薪资项 Id
     */
    void deleteSalaryOption(Long id);

    /**
     * 同步标准薪资项
     */
    void syncSalaryOption();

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

    /**
     * 获取薪资项列表
     *
     * @return 薪资项列表
     */
    List<HrmSalaryOptionDO> getSalaryOptionList();
}
