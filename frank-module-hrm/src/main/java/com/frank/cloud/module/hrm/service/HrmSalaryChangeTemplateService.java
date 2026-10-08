package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmSalaryChangeTemplateDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryChangeTemplateSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface HrmSalaryChangeTemplateService {

    /**
     * 创建调薪模板
     *
     * @param createReqVO 创建调薪模板请求
     * @return 调薪模板 Id
     */
    Long createSalaryChangeTemplate(@Valid HrmSalaryChangeTemplateSaveReqVO createReqVO);

    /**
     * 更新调薪模板
     *
     * @param updateReqVO 更新调薪模板请求
     */
    void updateSalaryChangeTemplate(@Valid HrmSalaryChangeTemplateSaveReqVO updateReqVO);

    /**
     * 删除调薪模板
     *
     * @param id 调薪模板 Id
     */
    void deleteSalaryChangeTemplate(Long id);

    /**
     * 获取调薪模板
     *
     * @param id 调薪模板 Id
     * @return 调薪模板
     */
    HrmSalaryChangeTemplateDO getSalaryChangeTemplate(Long id);

    /**
     * 获取调薪模板列表
     *
     * @return 调薪模板列表
     */
    List<HrmSalaryChangeTemplateDO> getSalaryChangeTemplateList();
}
