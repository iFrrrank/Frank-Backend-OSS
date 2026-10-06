package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmPerformanceResultTemplateDO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformanceResultTemplatePageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformanceResultTemplateSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface HrmPerformanceResultTemplateService {

    /**
     * 创建绩效结果模板
     *
     * @param createReqVO 创建绩效结果模板请求
     * @return 绩效结果模板 Id
     */
    Long createPerformanceResultTemplate(@Valid HrmPerformanceResultTemplateSaveReqVO createReqVO);

    /**
     * 更新绩效结果模板
     *
     * @param updateReqVO 更新绩效结果模板请求
     */
    void updatePerformanceResultTemplate(@Valid HrmPerformanceResultTemplateSaveReqVO updateReqVO);

    /**
     * 删除绩效结果模板
     *
     * @param id 绩效结果模板 Id
     */
    void deletePerformanceResultTemplate(Long id);

    /**
     * 批量删除绩效结果模板
     *
     * @param ids 绩效结果模板 Ids
     */
    void deletePerformanceResultTemplateList(List<Long> ids);

    /**
     * 获取绩效结果模板
     *
     * @param id 绩效结果模板 Id
     * @return 绩效结果模板
     */
    HrmPerformanceResultTemplateDO getPerformanceResultTemplate(Long id);

    /**
     * 获取绩效结果模板分页
     *
     * @param pageReqVO 分页查询
     * @return 绩效结果模板分页
     */
    PageResult<HrmPerformanceResultTemplateDO> getPerformanceResultTemplatePage(HrmPerformanceResultTemplatePageReqVO pageReqVO);

    /**
     * 获取绩效结果模板列表
     *
     * @param status 状态
     * @return 绩效结果模板列表
     */
    List<HrmPerformanceResultTemplateDO> getPerformanceResultTemplateList(Integer status);

    /**
     * 校验绩效结果模板存在
     *
     * @param id 绩效结果模板 Id
     * @return 绩效结果模板
     */
    HrmPerformanceResultTemplateDO validatePerformanceResultTemplateExists(Long id);

    /**
     * 校验绩效结果模板已启用
     *
     * @param id 绩效结果模板 Id
     * @return 绩效结果模板
     */
    HrmPerformanceResultTemplateDO validatePerformanceResultTemplateEnabled(Long id);
}
