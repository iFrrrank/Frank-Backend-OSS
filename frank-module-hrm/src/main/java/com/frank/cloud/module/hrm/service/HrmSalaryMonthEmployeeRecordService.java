package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmSalaryMonthEmployeeRecordDO;
import com.frank.cloud.module.hrm.entity.HrmSalaryTaxRuleDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryEmployeeMonthRecordPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryMonthEmployeeRecordListReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryMonthEmployeeRecordPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryMonthEmployeeRecordUpdateReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryOptionValueVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryPerformanceCoefficientReqVO;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface HrmSalaryMonthEmployeeRecordService {

    /**
     * 保存月度工资表的员工记录，并保持同一员工记录编号稳定
     *
     * @param monthRecordId   月度工资表编号
     * @param employeeRecords 员工月度工资记录集合
     */
    void saveMonthEmployeeRecordList(Long monthRecordId, Collection<HrmSalaryMonthEmployeeRecordDO> employeeRecords);

    /**
     * 批量计算员工月度工资
     *
     * @param employeeRecords        员工月度工资记录集合
     * @param employeeOptionValueMap 员工薪资项 Map
     * @param employeeTaxRuleMap     员工计税规则 Map
     * @return 员工月度工资记录列表
     */
    List<HrmSalaryMonthEmployeeRecordDO> calculateMonthEmployeeRecordList(
            List<HrmSalaryMonthEmployeeRecordDO> employeeRecords,
            Map<Long, List<HrmSalaryOptionValueVO>> employeeOptionValueMap,
            Map<Long, HrmSalaryTaxRuleDO> employeeTaxRuleMap);

    /**
     * 重新计算员工月度工资
     *
     * @param employeeRecord 员工月度工资记录
     * @param optionValues   薪资项值
     * @return 员工月度工资记录
     */
    HrmSalaryMonthEmployeeRecordDO calculateMonthEmployeeRecord(HrmSalaryMonthEmployeeRecordDO employeeRecord, List<HrmSalaryOptionValueVO> optionValues);

    /**
     * 批量修改员工工资项
     *
     * @param reqVOs 批量修改员工工资项请求
     */
    void updateMonthEmployeeRecordList(List<HrmSalaryMonthEmployeeRecordUpdateReqVO> reqVOs);

    /**
     * 删除指定月度工资表的员工记录
     *
     * @param monthRecordId 月度工资表编号
     */
    void deleteMonthEmployeeRecordListByMonthRecordId(Long monthRecordId);

    /**
     * 获取员工月度工资分页列表
     *
     * @param reqVO 员工月度工资分页请求
     * @return 员工月度工资分页列表
     */
    PageResult<HrmSalaryMonthEmployeeRecordDO> getMonthEmployeeRecordPage(HrmSalaryMonthEmployeeRecordPageReqVO reqVO);

    /**
     * 获取员工月度工资列表
     *
     * @param reqVO 获取员工月度工资列表请求
     * @return 员工月度工资列表
     */
    List<HrmSalaryMonthEmployeeRecordDO> getMonthEmployeeRecordList(HrmSalaryMonthEmployeeRecordListReqVO reqVO);

    /**
     * 获取指定月度工资表的员工记录
     *
     * @param monthRecordId 月度工资表编号
     * @return 员工月度工资记录列表
     */
    List<HrmSalaryMonthEmployeeRecordDO> getMonthEmployeeRecordListByMonthRecordId(Long monthRecordId);

    /**
     * 获取指定员工年月的工资记录
     *
     * @param employeeId 员工 Id
     * @param year       年份
     * @param month      月份
     * @return 员工月度工资记录
     */
    HrmSalaryMonthEmployeeRecordDO getMonthEmployeeRecordByEmployeeIdAndYearMonth(Long employeeId, Integer year, Integer month);

    /**
     * 获取月度工资项汇总
     *
     * @param employeeRecords 员工月度工资记录列表
     * @return 工资项汇总
     */
    List<HrmSalaryMonthEmployeeRecordDO.OptionValue> getMonthOptionSummary(List<HrmSalaryMonthEmployeeRecordDO> employeeRecords);

    /**
     * 获取工资表员工异动分类数量
     *
     * @param reqVO 获取工资表员工异动分类数量请求
     * @return 异动类型与员工数量的映射
     */
    Map<Integer, Long> getMonthEmployeeChangeCount(HrmSalaryMonthEmployeeRecordPageReqVO reqVO);

    /**
     * 获取员工绩效系数 Map
     *
     * @param reqVO 获取员工绩效系数请求
     * @return 员工 Id 与绩效系数的映射
     */
    Map<Long, BigDecimal> getPerformanceCoefficientMap(HrmSalaryPerformanceCoefficientReqVO reqVO);

    /**
     * 获取指定员工的月度工资分页列表
     *
     * @param reqVO 指定员工的月度工资分页请求
     * @return 指定员工的月度工资分页列表
     */
    PageResult<HrmSalaryMonthEmployeeRecordDO> getEmployeeMonthRecordPage(HrmSalaryEmployeeMonthRecordPageReqVO reqVO);
}
