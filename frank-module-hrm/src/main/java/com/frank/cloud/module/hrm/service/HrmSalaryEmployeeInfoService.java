package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmSalaryEmployeeInfoDO;
import com.frank.cloud.module.hrm.entity.HrmSalaryOptionDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryEmployeeInfoImportRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryEmployeeInfoPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryEmployeeInfoUpdateListReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryEmployeeInfoUpdateListRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryEmployeeInfoUpdateReqVO;

import javax.validation.Valid;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface HrmSalaryEmployeeInfoService {

    /**
     * 获取员工薪资信息分页列表
     *
     * @param reqVO 员工薪资信息分页请求
     * @return 员工薪资信息分页列表
     */
    PageResult<HrmEmployeeDO> getSalaryEmployeeInfoPage(HrmSalaryEmployeeInfoPageReqVO reqVO);

    /**
     * 获取员工薪资信息状态数量
     *
     * @param reqVO 获取员工薪资信息状态数量请求
     * @return 状态与员工数量的映射
     */
    Map<Integer, Long> getSalaryEmployeeInfoStatusCount(HrmSalaryEmployeeInfoPageReqVO reqVO);

    /**
     * 修改员工薪资信息
     * 首次定薪时创建当前薪资信息；立即调薪时更新当前薪资信息；延迟调薪时创建待生效记录
     *
     * @param reqVO 修改员工薪资信息请求（员工定薪或调薪信息）
     * @return 定薪或调薪记录 Id
     */
    Long updateSalaryEmployeeInfo(@Valid HrmSalaryEmployeeInfoUpdateReqVO reqVO);

    /**
     * 批量更新员工薪资信息
     *
     * @param reqVO 批量调薪请求
     * @return 批量调薪结果
     */
    HrmSalaryEmployeeInfoUpdateListRespVO updateSalaryEmployeeInfoList(@Valid HrmSalaryEmployeeInfoUpdateListReqVO reqVO);

    /**
     * 获取员工薪资信息
     *
     * @param employeeId 员工 Id
     * @return 员工薪资信息
     */
    HrmSalaryEmployeeInfoDO getSalaryEmployeeInfoByEmployeeId(Long employeeId);

    /**
     * 获取员工薪资信息列表
     *
     * @param employeeIds 员工 Ids
     * @return 员工薪资信息列表
     */
    List<HrmSalaryEmployeeInfoDO> getSalaryEmployeeInfoList(Collection<Long> employeeIds);

    /**
     * 获取员工薪资信息 Map
     *
     * @param employeeIds 员工 Ids
     * @return 员工编号与薪资信息的映射
     */
    default Map<Long, HrmSalaryEmployeeInfoDO> getSalaryEmployeeInfoMap(Collection<Long> employeeIds) {
        return convertMap(getSalaryEmployeeInfoList(employeeIds), HrmSalaryEmployeeInfoDO::getEmployeeId);
    }

    /**
     * 应用指定日期前已到期的调薪记录
     *
     * @param targetDate 目标日期
     * @return 受影响的员工编号列表
     */
    List<Long> applyDueSalaryChanges(LocalDate targetDate);

    /**
     * 获取员工在工资周期内的生效工资项
     * 试用期转正或调薪在周期内生效时，按生效前后的自然日比例混合计算
     *
     * @param employee    员工
     * @param salaryTimes 工资周期双闭区间
     * @return 生效工资项
     */
    List<HrmSalaryEmployeeInfoDO.SalaryOption> getEffectiveSalaryOptionList(HrmEmployeeDO employee, LocalDateTime[] salaryTimes);

    /**
     * 导入员工定薪信息
     *
     * @param rows Excel 数据行
     * @return 导入结果
     */
    HrmSalaryEmployeeInfoImportRespVO importFixSalaryList(List<Map<Integer, String>> rows);

    /**
     * 导入员工调薪信息
     *
     * @param rows Excel 数据行
     * @return 导入结果
     */
    HrmSalaryEmployeeInfoImportRespVO importChangeSalaryList(List<Map<Integer, String>> rows);

    /**
     * 获取员工薪资导入使用的薪资项列表
     *
     * @return 薪资项列表
     */
    List<HrmSalaryOptionDO> getSalaryImportOptionList();
}
