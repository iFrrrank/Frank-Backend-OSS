package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmPerformanceResultTemplateDO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformanceResultTemplatePageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformanceResultTemplateSaveReqVO;
import com.frank.cloud.module.hrm.mapper.HrmPerformanceResultTemplateMapper;
import com.frank.cloud.module.hrm.service.HrmPerformancePlanService;
import com.frank.cloud.module.hrm.service.HrmPerformanceResultTemplateService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.HashSet;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PERFORMANCE_DATA_ILLEGAL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PERFORMANCE_RESULT_TEMPLATE_NAME_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PERFORMANCE_RESULT_TEMPLATE_NOT_EXISTS;

@Service
@Validated
public class HrmPerformanceResultTemplateServiceImpl implements HrmPerformanceResultTemplateService {

    @Resource
    private HrmPerformanceResultTemplateMapper resultTemplateMapper;

    @Resource
    @Lazy
    private HrmPerformancePlanService performancePlanService;

    /**
     * 创建绩效结果模板
     *
     * @param createReqVO 创建绩效结果模板请求
     * @return 绩效结果模板 Id
     */
    @Override
    public Long createPerformanceResultTemplate(HrmPerformanceResultTemplateSaveReqVO createReqVO) {
        // 1. 校验结果模板名称唯一
        validateResultTemplateNameUnique(null, createReqVO.getName());

        // 2. 创建结果模板
        HrmPerformanceResultTemplateDO template = BeanUtils.toBean(createReqVO, HrmPerformanceResultTemplateDO.class).setStatus(CommonStatusEnum.ENABLE.getStatus());
        resultTemplateMapper.insert(template);
        return template.getId();
    }

    /**
     * 更新绩效结果模板
     *
     * @param updateReqVO 更新绩效结果模板请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePerformanceResultTemplate(HrmPerformanceResultTemplateSaveReqVO updateReqVO) {
        // 1.1 校验结果模板存在
        HrmPerformanceResultTemplateDO oldTemplate = validatePerformanceResultTemplateEnabled(updateReqVO.getId());
        // 1.2 校验结果模板名称唯一
        validateResultTemplateNameUnique(updateReqVO.getId(), updateReqVO.getName());

        // 2. 停用旧模板，避免修改已被绩效计划引用的模板版本
        resultTemplateMapper.updateById(new HrmPerformanceResultTemplateDO().setId(oldTemplate.getId()).setStatus(CommonStatusEnum.DISABLE.getStatus()));

        // 3. 创建新版本，既有绩效计划继续引用旧模板编号和结果配置快照
        HrmPerformanceResultTemplateDO template = BeanUtils.toBean(updateReqVO, HrmPerformanceResultTemplateDO.class).setId(null).setStatus(CommonStatusEnum.ENABLE.getStatus());
        template.setCreator(oldTemplate.getCreator());
        template.setCreateTime(oldTemplate.getCreateTime());
        resultTemplateMapper.insert(template);
    }

    /**
     * 删除绩效结果模板
     *
     * @param id 绩效结果模板 Id
     */
    @Override
    public void deletePerformanceResultTemplate(Long id) {
        // 1.1 校验结果模板存在
        validatePerformanceResultTemplateExists(id);
        // 1.2 校验结果模板未被绩效计划使用
        if (performancePlanService.getPerformancePlanCountByResultTemplateId(id) > 0) {
            throw exception(PERFORMANCE_DATA_ILLEGAL);
        }

        // 2. 删除结果模板
        resultTemplateMapper.deleteById(id);
    }

    /**
     * 批量删除绩效结果模板
     *
     * @param ids 绩效结果模板 Ids
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deletePerformanceResultTemplateList(List<Long> ids) {
        // 1.1 校验结果模板全部存在
        List<HrmPerformanceResultTemplateDO> templates = resultTemplateMapper.selectByIds(ids);
        if (templates.size() != new HashSet<>(ids).size()) {
            throw exception(PERFORMANCE_RESULT_TEMPLATE_NOT_EXISTS);
        }
        // 1.2 校验结果模板未被绩效计划使用
        for (HrmPerformanceResultTemplateDO template : templates) {
            if (performancePlanService.getPerformancePlanCountByResultTemplateId(template.getId()) > 0) {
                throw exception(PERFORMANCE_DATA_ILLEGAL);
            }
        }

        // 2. 批量删除结果模板
        resultTemplateMapper.deleteByIds(ids);
    }

    /**
     * 获取绩效结果模板
     *
     * @param id 绩效结果模板 Id
     * @return 绩效结果模板
     */
    @Override
    public HrmPerformanceResultTemplateDO getPerformanceResultTemplate(Long id) {
        return resultTemplateMapper.selectById(id);
    }

    /**
     * 获取绩效结果模板分页列表
     *
     * @param pageReqVO 绩效结果模板分页请求
     * @return 绩效结果模板分页列表
     */
    @Override
    public PageResult<HrmPerformanceResultTemplateDO> getPerformanceResultTemplatePage(HrmPerformanceResultTemplatePageReqVO pageReqVO) {
        return resultTemplateMapper.selectPage(pageReqVO);
    }

    /**
     * 获取绩效结果模板列表
     *
     * @param status 状态
     * @return 绩效结果模板列表
     */
    @Override
    public List<HrmPerformanceResultTemplateDO> getPerformanceResultTemplateList(Integer status) {
        return resultTemplateMapper.selectListByStatus(status);
    }

    /**
     * 校验绩效结果模板存在
     *
     * @param id 绩效结果模板 Id
     * @return 绩效结果模板
     */
    @Override
    public HrmPerformanceResultTemplateDO validatePerformanceResultTemplateExists(Long id) {
        HrmPerformanceResultTemplateDO template = resultTemplateMapper.selectById(id);
        if (template == null) {
            throw exception(PERFORMANCE_RESULT_TEMPLATE_NOT_EXISTS);
        }
        return template;
    }

    /**
     * 校验绩效结果模板存在
     *
     * @param id 绩效结果模板 Id
     * @return 绩效结果模板
     */
    @Override
    public HrmPerformanceResultTemplateDO validatePerformanceResultTemplateEnabled(Long id) {
        HrmPerformanceResultTemplateDO template = validatePerformanceResultTemplateExists(id);
        if (ObjectUtil.notEqual(template.getStatus(), CommonStatusEnum.ENABLE.getStatus())) {
            throw exception(PERFORMANCE_RESULT_TEMPLATE_NOT_EXISTS);
        }
        return template;
    }

    /**
     * 校验绩效结果模板名称唯一
     *
     * @param id   绩效结果模板 Id
     * @param name 绩效结果模板名称
     */
    private void validateResultTemplateNameUnique(Long id, String name) {
        HrmPerformanceResultTemplateDO template = resultTemplateMapper.selectByName(name);
        if (template != null && ObjectUtil.notEqual(template.getId(), id)) {
            throw exception(PERFORMANCE_RESULT_TEMPLATE_NAME_DUPLICATE);
        }
    }
}
