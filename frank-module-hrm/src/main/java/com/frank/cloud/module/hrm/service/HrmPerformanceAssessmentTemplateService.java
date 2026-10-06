package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmPerformanceAssessmentTemplateDO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformanceAssessmentTemplatePageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformanceAssessmentTemplateSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface HrmPerformanceAssessmentTemplateService {

    /**
     * 创建绩效考核模板
     *
     * @param createReqVO 创建绩效考核模板请求
     * @return 绩效考核模板 Id
     */
    Long createPerformanceAssessmentTemplate(@Valid HrmPerformanceAssessmentTemplateSaveReqVO createReqVO);

    /**
     * 更新绩效考核模板
     *
     * @param updateReqVO 更新绩效考核模板请求
     */
    void updatePerformanceAssessmentTemplate(@Valid HrmPerformanceAssessmentTemplateSaveReqVO updateReqVO);

    /**
     * 删除绩效考核模板
     *
     * @param id 绩效考核模板 Id
     */
    void deletePerformanceAssessmentTemplate(Long id);

    /**
     * 批量删除绩效考核模板
     *
     * @param ids 绩效考核模板 Ids
     */
    void deletePerformanceAssessmentTemplateList(List<Long> ids);

    /**
     * 获取绩效考核模板
     *
     * @param id 绩效考核模板 Id
     * @return 绩效考核模板
     */
    HrmPerformanceAssessmentTemplateDO getPerformanceAssessmentTemplate(Long id);

    /**
     * 获取绩效考核模板分页列表
     *
     * @param pageReqVO 绩效考核模板分页请求
     * @return 绩效考核模板分页列表
     */
    PageResult<HrmPerformanceAssessmentTemplateDO> getPerformanceAssessmentTemplatePage(HrmPerformanceAssessmentTemplatePageReqVO pageReqVO);

    /**
     * 获取指定状态的绩效考核模板列表
     *
     * @param status 状态
     * @return 绩效考核模板列表
     */
    List<HrmPerformanceAssessmentTemplateDO> getPerformanceAssessmentTemplateListByStatus(Integer status);

    /**
     * 校验绩效考核模板是否存在
     *
     * @param id 绩效考核模板 Id
     * @return 绩效考核模板
     */
    HrmPerformanceAssessmentTemplateDO validatePerformanceAssessmentTemplateExists(Long id);

    /**
     * 校验绩效考核模板是否有效
     *
     * @param id 绩效考核模板 Id
     * @return 绩效考核模板
     */
    HrmPerformanceAssessmentTemplateDO validatePerformanceAssessmentTemplateEnabled(Long id);
}
