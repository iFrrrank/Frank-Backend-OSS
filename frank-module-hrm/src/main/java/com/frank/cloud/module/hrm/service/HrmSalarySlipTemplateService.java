package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmSalarySlipTemplateDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalarySlipTemplateOptionVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalarySlipTemplateSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface HrmSalarySlipTemplateService {

    /**
     * 创建工资条模板
     *
     * @param createReqVO 创建工资条模板请求
     * @return 工资条模板 Id
     */
    Long createSalarySlipTemplate(@Valid HrmSalarySlipTemplateSaveReqVO createReqVO);

    /**
     * 更新工资条模板
     *
     * @param updateReqVO 更新工资条模板请求
     */
    void updateSalarySlipTemplate(@Valid HrmSalarySlipTemplateSaveReqVO updateReqVO);

    /**
     * 删除工资条模板
     *
     * @param id 工资条模板 Id
     */
    void deleteSalarySlipTemplate(Long id);

    /**
     * 获取工资条模板
     *
     * @param id 工资条模板 Id
     * @return 工资条模板详情
     */
    HrmSalarySlipTemplateDO getSalarySlipTemplate(Long id);

    /**
     * 获取工资条模板列表
     *
     * @return 工资条模板列表
     */
    List<HrmSalarySlipTemplateDO> getSalarySlipTemplateList();

    /**
     * 构建工资条模板快照
     *
     * @param hideEmpty 是否隐藏空值
     * @param options   工资条模板项
     * @return 工资条模板快照
     */
    HrmSalarySlipTemplateDO buildSalarySlipTemplateSnapshot(Boolean hideEmpty, List<HrmSalarySlipTemplateOptionVO> options);
}
