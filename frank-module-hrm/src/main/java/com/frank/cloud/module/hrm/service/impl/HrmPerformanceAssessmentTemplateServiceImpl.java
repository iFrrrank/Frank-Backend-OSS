package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmPerformanceAssessmentTemplateDO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformanceAssessmentTemplatePageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformanceAssessmentTemplateSaveReqVO;
import com.frank.cloud.module.hrm.mapper.HrmPerformanceAssessmentTemplateMapper;
import com.frank.cloud.module.hrm.service.HrmPerformanceAssessmentTemplateService;
import com.frank.cloud.module.hrm.service.HrmPerformancePlanService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.HashSet;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PERFORMANCE_ASSESSMENT_TEMPLATE_NAME_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PERFORMANCE_ASSESSMENT_TEMPLATE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PERFORMANCE_DATA_ILLEGAL;

@Service
@Validated
public class HrmPerformanceAssessmentTemplateServiceImpl implements HrmPerformanceAssessmentTemplateService {

    @Resource
    private HrmPerformanceAssessmentTemplateMapper assessmentTemplateMapper;

    @Resource
    @Lazy
    private HrmPerformancePlanService performancePlanService;

    /**
     * 创建绩效考核模板
     *
     * @param createReqVO 创建绩效考核模板请求
     * @return 绩效考核模板 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createPerformanceAssessmentTemplate(HrmPerformanceAssessmentTemplateSaveReqVO createReqVO) {
        // 1. 校验模板名称唯一
        validateAssessmentTemplateNameUnique(null, createReqVO.getName());

        // 2. 创建考核模板
        HrmPerformanceAssessmentTemplateDO template = BeanUtils.toBean(createReqVO, HrmPerformanceAssessmentTemplateDO.class).setStatus(CommonStatusEnum.ENABLE.getStatus());
        normalizeAssessmentTemplate(template);
        assessmentTemplateMapper.insert(template);
        return template.getId();
    }

    /**
     * 更新绩效考核模板
     *
     * @param updateReqVO 更新绩效考核模板请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePerformanceAssessmentTemplate(HrmPerformanceAssessmentTemplateSaveReqVO updateReqVO) {
        // 1.1 校验模板存在
        HrmPerformanceAssessmentTemplateDO oldTemplate = validatePerformanceAssessmentTemplateEnabled(updateReqVO.getId());
        // 1.2 校验模板名称唯一
        validateAssessmentTemplateNameUnique(updateReqVO.getId(), updateReqVO.getName());

        // 2. 停用旧模板，避免修改已被绩效计划引用的模板版本
        assessmentTemplateMapper.updateById(new HrmPerformanceAssessmentTemplateDO().setId(oldTemplate.getId()).setStatus(CommonStatusEnum.DISABLE.getStatus()));

        // 3. 创建新版本，既有绩效计划继续引用旧模板编号
        HrmPerformanceAssessmentTemplateDO template = BeanUtils.toBean(updateReqVO, HrmPerformanceAssessmentTemplateDO.class)
                .setId(null).setStatus(CommonStatusEnum.ENABLE.getStatus());
        template.setCreator(oldTemplate.getCreator());
        template.setCreateTime(oldTemplate.getCreateTime());
        normalizeAssessmentTemplate(template);
        assessmentTemplateMapper.insert(template);
    }

    /**
     * 删除绩效考核模板
     *
     * @param id 绩效考核模板 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deletePerformanceAssessmentTemplate(Long id) {
        // 1.1 校验模板存在
        validatePerformanceAssessmentTemplateExists(id);
        // 1.2 校验模板未被绩效计划使用
        if (performancePlanService.getPerformancePlanCountByAssessmentTemplateId(id) > 0) {
            throw exception(PERFORMANCE_DATA_ILLEGAL);
        }

        // 2. 删除考核模板
        assessmentTemplateMapper.deleteById(id);
    }

    /**
     * 批量删除绩效考核模板
     *
     * @param ids 绩效考核模板 Ids
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deletePerformanceAssessmentTemplateList(List<Long> ids) {
        // 1.1 校验模板全部存在
        List<HrmPerformanceAssessmentTemplateDO> templates = assessmentTemplateMapper.selectByIds(ids);
        if (templates.size() != new HashSet<>(ids).size()) {
            throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_NOT_EXISTS);
        }
        // 1.2 校验模板未被绩效计划使用
        for (HrmPerformanceAssessmentTemplateDO template : templates) {
            if (performancePlanService.getPerformancePlanCountByAssessmentTemplateId(template.getId()) > 0) {
                throw exception(PERFORMANCE_DATA_ILLEGAL);
            }
        }

        // 2. 批量删除考核模板
        assessmentTemplateMapper.deleteByIds(ids);
    }

    /**
     * 获取绩效考核模板
     *
     * @param id 绩效考核模板 Id
     * @return 绩效考核模板
     */
    @Override
    public HrmPerformanceAssessmentTemplateDO getPerformanceAssessmentTemplate(Long id) {
        return assessmentTemplateMapper.selectById(id);
    }

    /**
     * 获取绩效考核模板分页列表
     *
     * @param pageReqVO 绩效考核模板分页请求
     * @return 绩效考核模板分页列表
     */
    @Override
    public PageResult<HrmPerformanceAssessmentTemplateDO> getPerformanceAssessmentTemplatePage(HrmPerformanceAssessmentTemplatePageReqVO pageReqVO) {
        return assessmentTemplateMapper.selectPage(pageReqVO);
    }

    /**
     * 获取指定状态的绩效考核模板列表
     *
     * @param status 状态
     * @return 绩效考核模板列表
     */
    @Override
    public List<HrmPerformanceAssessmentTemplateDO> getPerformanceAssessmentTemplateListByStatus(Integer status) {
        return assessmentTemplateMapper.selectListByStatus(status);
    }

    /**
     * 校验绩效考核模板是否存在
     *
     * @param id 绩效考核模板 Id
     * @return 绩效考核模板
     */
    @Override
    public HrmPerformanceAssessmentTemplateDO validatePerformanceAssessmentTemplateExists(Long id) {
        HrmPerformanceAssessmentTemplateDO template = assessmentTemplateMapper.selectById(id);
        if (template == null) {
            throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_NOT_EXISTS);
        }
        return template;
    }

    /**
     * 校验绩效考核模板是否有效
     *
     * @param id 绩效考核模板 Id
     * @return 绩效考核模板
     */
    @Override
    public HrmPerformanceAssessmentTemplateDO validatePerformanceAssessmentTemplateEnabled(Long id) {
        HrmPerformanceAssessmentTemplateDO template = validatePerformanceAssessmentTemplateExists(id);
        if (ObjectUtil.notEqual(template.getStatus(), CommonStatusEnum.ENABLE.getStatus())) {
            throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_NOT_EXISTS);
        }
        return template;
    }

    /**
     * 校验绩效模板名称是否唯一
     *
     * @param id   绩效模板 Id
     * @param name 绩效模板名称
     */
    private void validateAssessmentTemplateNameUnique(Long id, String name) {
        HrmPerformanceAssessmentTemplateDO template = assessmentTemplateMapper.selectByName(name);
        if (template != null && ObjectUtil.notEqual(template.getId(), id)) {
            throw exception(PERFORMANCE_ASSESSMENT_TEMPLATE_NAME_DUPLICATE);
        }
    }

    /**
     * 规范化考核模板，并重新计算维度、指标数量
     *
     * @param template 考核模板
     */
    private void normalizeAssessmentTemplate(HrmPerformanceAssessmentTemplateDO template) {
        template.setName(template.getName().trim()).setIllustrate(StringUtils.trimToNull(template.getIllustrate()));
        int quotaCount = 0;
        for (HrmPerformanceAssessmentTemplateDO.Dimension dimension : template.getDimensions()) {
            dimension.setName(dimension.getName().trim()).setRemark(StringUtils.trimToNull(dimension.getRemark()))
                    .setAllowEdit(Boolean.TRUE.equals(dimension.getAllowEdit()));
            for (HrmPerformanceAssessmentTemplateDO.Quota quota : dimension.getQuotas()) {
                quota.setName(quota.getName().trim()).setIllustrate(StringUtils.trimToNull(quota.getIllustrate()))
                        .setStandard(StringUtils.trimToNull(quota.getStandard()));
                quotaCount++;
            }
        }
        template.setDimensionCount(template.getDimensions().size()).setQuotaCount(quotaCount);
    }
}
