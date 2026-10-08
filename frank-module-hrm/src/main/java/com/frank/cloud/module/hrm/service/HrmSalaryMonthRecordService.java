package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmSalaryMonthRecordDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryMonthRecordCreateReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryMonthRecordPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryPayrollReadinessRespVO;

import java.util.List;
import java.util.Map;

public interface HrmSalaryMonthRecordService {

    /**
     * 创建月度工资表
     *
     * @param reqVO 创建信息
     * @return 月度工资表 Id
     */
    Long createMonthRecord(HrmSalaryMonthRecordCreateReqVO reqVO);

    /**
     * 创建下月工资表
     *
     * @return 下月工资表 Id
     */
    Long createNextMonthRecord();

    /**
     * 核算月度工资表
     *
     * @param id 月度工资表 Id
     */
    void computeMonthRecord(Long id);

    /**
     * 使用导入数据核算月度工资表
     *
     * @param id                      月度工资表 Id
     * @param attendanceRows          考勤导入数据
     * @param additionalDeductionRows 专项附加扣除导入数据
     * @param cumulativeTaxRows       累计个税导入数据
     */
    void computeMonthRecord(Long id, List<Map<Integer, String>> attendanceRows,
                            List<Map<Integer, String>> additionalDeductionRows,
                            List<Map<Integer, String>> cumulativeTaxRows);

    /**
     * 核算月度工资表
     *
     * @param id                      月度工资表 Id
     * @param syncInsuranceData       是否同步社保数据
     * @param syncAttendanceData      是否同步考勤数据
     * @param attendanceRows          考勤导入数据
     * @param additionalDeductionRows 专项附加扣除导入数据
     * @param cumulativeTaxRows       累计个税导入数据
     */
    void computeMonthRecord(Long id, boolean syncInsuranceData, boolean syncAttendanceData,
                            List<Map<Integer, String>> attendanceRows,
                            List<Map<Integer, String>> additionalDeductionRows,
                            List<Map<Integer, String>> cumulativeTaxRows);

    /**
     * 删除月度工资表
     *
     * @param id 月度工资表 Id
     */
    void deleteMonthRecord(Long id);

    /**
     * 获取月度工资表
     *
     * @param id 月度工资表 Id
     * @return 月度工资表详情
     */
    HrmSalaryMonthRecordDO getMonthRecord(Long id);

    /**
     * 获取指定年月的月度工资表
     *
     * @param year  年份
     * @param month 月份
     * @return 月度工资表
     */
    HrmSalaryMonthRecordDO getMonthRecordByYearMonth(Integer year, Integer month);

    /**
     * 获取最近月度工资表
     *
     * @return 最近月度工资表
     */
    HrmSalaryMonthRecordDO getLastMonthRecord();

    /**
     * 获取工资核算准备情况
     *
     * @param monthRecordId 月度工资表 Id
     * @return 工资核算准备情况
     */
    HrmSalaryPayrollReadinessRespVO getPayrollReadiness(Long monthRecordId);

    /**
     * 获取计薪员工列表
     *
     * @param monthRecord 月度工资表
     * @return 员工列表
     */
    List<HrmEmployeeDO> getPayrollEmployeeList(HrmSalaryMonthRecordDO monthRecord);

    /**
     * 获取月度工资表分页列表
     *
     * @param reqVO 月度工资表分页请求
     * @return 月度工资表分页列表
     */
    PageResult<HrmSalaryMonthRecordDO> getMonthRecordPage(HrmSalaryMonthRecordPageReqVO reqVO);

    /**
     * 获取指定状态的月度工资表列表
     *
     * @param status 状态
     * @return 月度工资表列表
     */
    List<HrmSalaryMonthRecordDO> getMonthRecordListByStatus(Integer status);

    /**
     * 校验月度工资表是否存在
     *
     * @param id 月度工资表 Id
     * @return 月度工资表
     */
    HrmSalaryMonthRecordDO validateMonthRecordExists(Long id);

    /**
     * 校验月度工资表是否存在，并锁定当前记录
     *
     * @param id 月度工资表 Id
     * @return 月度工资表
     */
    HrmSalaryMonthRecordDO validateMonthRecordExistsForUpdate(Long id);

    /**
     * 校验月度工资表是否可编辑
     *
     * @param id 月度工资表 Id
     * @return 月度工资表
     */
    HrmSalaryMonthRecordDO validateMonthRecordEditable(Long id);

    /**
     * 校验月度工资表是否可编辑，并锁定当前记录
     *
     * @param id 月度工资表 Id
     * @return 月度工资表
     */
    HrmSalaryMonthRecordDO validateMonthRecordEditableForUpdate(Long id);

    /**
     * 更新月度工资表汇总
     *
     * @param id 月度工资表 Id
     */
    void updateMonthRecordSummary(Long id);
}
