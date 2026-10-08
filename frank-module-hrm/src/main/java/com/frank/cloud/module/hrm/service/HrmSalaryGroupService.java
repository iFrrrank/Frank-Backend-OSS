package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmSalaryGroupDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryGroupPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryGroupSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public interface HrmSalaryGroupService {

    /**
     * 创建薪资组
     *
     * @param createReqVO 创建薪资组请求
     * @return 薪资组 Id
     */
    Long createSalaryGroup(@Valid HrmSalaryGroupSaveReqVO createReqVO);

    /**
     * 更新薪资组
     *
     * @param updateReqVO 更新薪资组请求
     */
    void updateSalaryGroup(@Valid HrmSalaryGroupSaveReqVO updateReqVO);

    /**
     * 删除薪资组
     *
     * @param id 薪资组 Id
     */
    void deleteSalaryGroup(Long id);

    /**
     * 获取薪资组
     *
     * @param id 薪资组 Id
     * @return 薪资组详情
     */
    HrmSalaryGroupDO getSalaryGroup(Long id);

    /**
     * 获取薪资组分页列表
     *
     * @param pageReqVO 薪资组分页请求
     * @return 薪资组分页列表
     */
    PageResult<HrmSalaryGroupDO> getSalaryGroupPage(HrmSalaryGroupPageReqVO pageReqVO);

    /**
     * 获取薪资组列表
     *
     * @return 薪资组列表
     */
    List<HrmSalaryGroupDO> getSalaryGroupList();

    /**
     * 获取员工适用的薪资组 Map
     * 员工单独配置优先于部门配置，部门配置向下覆盖子部门
     *
     * @param employees 员工列表
     * @return 员工编号与薪资组的映射
     */
    Map<Long, HrmSalaryGroupDO> getEmployeeSalaryGroupMap(Collection<HrmEmployeeDO> employees);

    /**
     * 获取使用指定计税规则的薪资组数量
     *
     * @param taxRuleId 计税规则编号
     * @return 薪资组数量
     */
    default long getSalaryGroupCountByTaxRuleId(Long taxRuleId) {
        return getSalaryGroupCountMapByTaxRuleIds(Collections.singleton(taxRuleId)).getOrDefault(taxRuleId, 0L);
    }

    /**
     * 获取计税规则使用的薪资组数量 Map
     *
     * @param taxRuleIds 计税规则编号集合
     * @return 计税规则编号与薪资组数量的映射
     */
    Map<Long, Long> getSalaryGroupCountMapByTaxRuleIds(Collection<Long> taxRuleIds);
}
