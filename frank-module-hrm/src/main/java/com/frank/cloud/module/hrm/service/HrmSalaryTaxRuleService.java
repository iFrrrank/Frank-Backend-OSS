package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmSalaryTaxRuleDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryTaxRuleSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface HrmSalaryTaxRuleService {

    /**
     * 创建计税规则
     *
     * @param createReqVO 创建计税规则请求
     * @return 计税规则 Id
     */
    Long createSalaryTaxRule(@Valid HrmSalaryTaxRuleSaveReqVO createReqVO);

    /**
     * 修改计税规则
     *
     * @param updateReqVO 修改计税规则请求
     */
    void updateSalaryTaxRule(@Valid HrmSalaryTaxRuleSaveReqVO updateReqVO);

    /**
     * 删除计税规则
     *
     * @param id 计税规则 Id
     */
    void deleteSalaryTaxRule(Long id);

    /**
     * 获取计税规则
     *
     * @param id 计税规则 Id
     * @return 计税规则详情
     */
    HrmSalaryTaxRuleDO getSalaryTaxRule(Long id);


    /**
     * 获取计税规则列表
     *
     * @return 计税规则列表
     */
    List<HrmSalaryTaxRuleDO> getSalaryTaxRuleList();

    /**
     * 获取计税规则列表
     *
     * @param ids 计税规则编号集合
     * @return 计税规则列表
     */
    List<HrmSalaryTaxRuleDO> getSalaryTaxRuleList(Collection<Long> ids);

    /**
     * 获取计税规则 Map
     *
     * @param ids 计税规则编号集合
     * @return 计税规则 Map
     */
    default Map<Long, HrmSalaryTaxRuleDO> getSalaryTaxRuleMap(Collection<Long> ids) {
        return convertMap(getSalaryTaxRuleList(ids), HrmSalaryTaxRuleDO::getId);
    }

    /**
     * 校验计税规则是否存在
     *
     * @param id 计税规则 Id
     * @return 计税规则
     */
    HrmSalaryTaxRuleDO validateSalaryTaxRuleExists(Long id);
}
