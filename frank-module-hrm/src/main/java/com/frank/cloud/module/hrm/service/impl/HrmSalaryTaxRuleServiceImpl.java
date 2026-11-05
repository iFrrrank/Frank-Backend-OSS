package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmSalaryTaxRuleDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryTaxRuleSaveReqVO;
import com.frank.cloud.module.hrm.mapper.HrmSalaryTaxRuleMapper;
import com.frank.cloud.module.hrm.service.HrmSalaryGroupService;
import com.frank.cloud.module.hrm.service.HrmSalaryTaxRuleService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SALARY_TAX_RULE_NAME_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SALARY_TAX_RULE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SALARY_TAX_RULE_USED;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_SALARY_TAX_RULE_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_SALARY_TAX_RULE_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_SALARY_TAX_RULE_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_SALARY_TAX_RULE_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_SALARY_TAX_RULE_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_SALARY_TAX_RULE_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_SALARY_TAX_RULE_UPDATE_SUCCESS;

@Service
@Validated
public class HrmSalaryTaxRuleServiceImpl implements HrmSalaryTaxRuleService {

    @Resource
    private HrmSalaryTaxRuleMapper salaryTaxRuleMapper;

    @Resource
    @Lazy
    private HrmSalaryGroupService salaryGroupService;

    /**
     * 创建计税规则
     *
     * @param createReqVO 创建计税规则请求
     * @return 计税规则 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_TAX_RULE_TYPE, subType = HRM_SALARY_TAX_RULE_CREATE_SUB_TYPE, bizNo = "{{#salaryTaxRule.id}}", success = HRM_SALARY_TAX_RULE_CREATE_SUCCESS)
    public Long createSalaryTaxRule(HrmSalaryTaxRuleSaveReqVO createReqVO) {
        // 1. 校验计税规则名称唯一
        validateSalaryTaxRuleNameUnique(null, createReqVO.getName());

        // 2. 创建计税规则
        HrmSalaryTaxRuleDO salaryTaxRule = BeanUtils.toBean(createReqVO, HrmSalaryTaxRuleDO.class);
        salaryTaxRuleMapper.insert(salaryTaxRule);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("salaryTaxRule", salaryTaxRule);
        return salaryTaxRule.getId();
    }

    /**
     * 修改计税规则
     *
     * @param updateReqVO 修改计税规则请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_TAX_RULE_TYPE, subType = HRM_SALARY_TAX_RULE_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = HRM_SALARY_TAX_RULE_UPDATE_SUCCESS)
    public void updateSalaryTaxRule(HrmSalaryTaxRuleSaveReqVO updateReqVO) {
        // 1. 校验计税规则
        HrmSalaryTaxRuleDO oldSalaryTaxRule = validateSalaryTaxRuleExists(updateReqVO.getId());
        validateSalaryTaxRuleNameUnique(updateReqVO.getId(), updateReqVO.getName());

        // 2. 更新计税规则
        salaryTaxRuleMapper.updateById(BeanUtils.toBean(updateReqVO, HrmSalaryTaxRuleDO.class));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("salaryTaxRule", oldSalaryTaxRule);
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(oldSalaryTaxRule, HrmSalaryTaxRuleSaveReqVO.class));
    }

    /**
     * 删除计税规则
     *
     * @param id 计税规则 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_TAX_RULE_TYPE, subType = HRM_SALARY_TAX_RULE_DELETE_SUB_TYPE, bizNo = "{{#salaryTaxRule.id}}", success = HRM_SALARY_TAX_RULE_DELETE_SUCCESS)
    public void deleteSalaryTaxRule(Long id) {
        // 1. 校验计税规则存在且未被薪资组使用
        HrmSalaryTaxRuleDO salaryTaxRule = validateSalaryTaxRuleExists(id);
        if (salaryGroupService.getSalaryGroupCountByTaxRuleId(id) > 0) {
            throw exception(SALARY_TAX_RULE_USED);
        }

        // 2. 删除计税规则
        salaryTaxRuleMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("salaryTaxRule", salaryTaxRule);
    }

    /**
     * 获取计税规则
     *
     * @param id 计税规则 Id
     * @return 计税规则详情
     */
    @Override
    public HrmSalaryTaxRuleDO getSalaryTaxRule(Long id) {
        return salaryTaxRuleMapper.selectById(id);
    }

    /**
     * 获取计税规则列表
     *
     * @return 计税规则列表
     */
    @Override
    public List<HrmSalaryTaxRuleDO> getSalaryTaxRuleList() {
        return salaryTaxRuleMapper.selectList();
    }

    /**
     * 获取计税规则列表
     *
     * @param ids 计税规则编号集合
     * @return 计税规则列表
     */
    @Override
    public List<HrmSalaryTaxRuleDO> getSalaryTaxRuleList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return salaryTaxRuleMapper.selectByIds(ids);
    }

    /**
     * 校验计税规则是否存在
     *
     * @param id 计税规则 Id
     * @return 计税规则
     */
    @Override
    public HrmSalaryTaxRuleDO validateSalaryTaxRuleExists(Long id) {
        HrmSalaryTaxRuleDO taxRule = salaryTaxRuleMapper.selectById(id);
        if (taxRule == null) {
            throw exception(SALARY_TAX_RULE_NOT_EXISTS);
        }
        return taxRule;
    }

    /**
     * 校验计税规则名称是否唯一
     *
     * @param id   计税规则 Id
     * @param name 计税规则名称
     */
    private void validateSalaryTaxRuleNameUnique(Long id, String name) {
        HrmSalaryTaxRuleDO salaryTaxRule = salaryTaxRuleMapper.selectByName(name);
        if (salaryTaxRule != null && ObjUtil.notEqual(salaryTaxRule.getId(), id)) {
            throw exception(SALARY_TAX_RULE_NAME_DUPLICATE);
        }
    }
}
