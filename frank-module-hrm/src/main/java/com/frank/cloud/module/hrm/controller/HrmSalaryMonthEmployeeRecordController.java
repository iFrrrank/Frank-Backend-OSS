package com.frank.cloud.module.hrm.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmSalaryMonthEmployeeRecordDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryEmployeeMonthRecordPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryMonthEmployeeRecordListReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryMonthEmployeeRecordPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryMonthEmployeeRecordRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryMonthEmployeeRecordUpdateReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryPerformanceCoefficientReqVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.frank.cloud.module.hrm.service.HrmSalaryMonthEmployeeRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - HRM 员工月度工资")
@RestController
@RequestMapping("/hrm/salary/month-employee-record")
@Validated
public class HrmSalaryMonthEmployeeRecordController {

    @Resource
    private HrmSalaryMonthEmployeeRecordService monthEmployeeRecordService;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;

    /**
     * 批量修改员工工资项
     *
     * @param reqVOs 批量修改员工工资项请求
     * @return 批量修改是否成功
     */
    @PutMapping("/update-list")
    @Operation(summary = "批量修改员工工资项")
    @PreAuthorize("@ss.hasPermission('hrm:salary:month-record:update')")
    public CommonResult<Boolean> updateMonthEmployeeRecordList(@NotEmpty(message = "员工工资记录不能为空")
                                                               @RequestBody List<@Valid HrmSalaryMonthEmployeeRecordUpdateReqVO> reqVOs) {
        monthEmployeeRecordService.updateMonthEmployeeRecordList(reqVOs);
        return success(true);
    }

    /**
     * 获取员工月度工资分页列表
     *
     * @param reqVO 员工月度工资分页请求
     * @return 员工月度工资分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取员工月度工资分页列表")
    @PreAuthorize("@ss.hasPermission('hrm:salary:month-record:query')")
    public CommonResult<PageResult<HrmSalaryMonthEmployeeRecordRespVO>> getMonthEmployeeRecordPage(@Valid HrmSalaryMonthEmployeeRecordPageReqVO reqVO) {
        PageResult<HrmSalaryMonthEmployeeRecordDO> pageResult = monthEmployeeRecordService.getMonthEmployeeRecordPage(reqVO);
        return success(new PageResult<>(buildMonthEmployeeRecordRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 获取指定员工的月度工资分页列表
     *
     * @param reqVO 指定员工的月度工资分页请求
     * @return 指定员工的月度工资分页列表
     */
    @GetMapping("/employee-page")
    @Operation(summary = "获取指定员工的月度工资分页列表")
    @PreAuthorize("@ss.hasPermission('hrm:salary:month-record:query')")
    public CommonResult<PageResult<HrmSalaryMonthEmployeeRecordRespVO>> getEmployeeMonthRecordPage(@Valid HrmSalaryEmployeeMonthRecordPageReqVO reqVO) {
        PageResult<HrmSalaryMonthEmployeeRecordDO> pageResult = monthEmployeeRecordService.getEmployeeMonthRecordPage(reqVO);
        return success(new PageResult<>(buildMonthEmployeeRecordRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 获取员工月度工资列表
     *
     * @param reqVO 获取员工月度工资列表请求
     * @return 员工月度工资列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取员工月度工资列表")
    @PreAuthorize("@ss.hasPermission('hrm:salary:month-record:query')")
    public CommonResult<List<HrmSalaryMonthEmployeeRecordRespVO>> getMonthEmployeeRecordList(@Valid HrmSalaryMonthEmployeeRecordListReqVO reqVO) {
        return success(buildMonthEmployeeRecordRespVOList(monthEmployeeRecordService.getMonthEmployeeRecordList(reqVO)));
    }

    /**
     * 获取工资表员工异动分类数量
     *
     * @param reqVO 获取工资表员工异动分类数量请求
     * @return 工资表员工异动分类数量
     */
    @GetMapping("/change-count")
    @Operation(summary = "获取工资表员工异动分类数量")
    @PreAuthorize("@ss.hasPermission('hrm:salary:month-record:query')")
    public CommonResult<Map<Integer, Long>> getMonthEmployeeChangeCount(@Valid HrmSalaryMonthEmployeeRecordPageReqVO reqVO) {
        return success(monthEmployeeRecordService.getMonthEmployeeChangeCount(reqVO));
    }

    /**
     * 获取员工绩效系数
     *
     * @param reqVO 获取员工绩效系数请求
     * @return 员工绩效系数请求
     */
    @PostMapping("/performance-coefficients")
    @Operation(summary = "获取员工绩效系数")
    @PreAuthorize("@ss.hasPermission('hrm:salary:month-record:query')")
    public CommonResult<Map<Long, BigDecimal>> getPerformanceCoefficientMap(@Valid @RequestBody HrmSalaryPerformanceCoefficientReqVO reqVO) {
        return success(monthEmployeeRecordService.getPerformanceCoefficientMap(reqVO));
    }

    private List<HrmSalaryMonthEmployeeRecordRespVO> buildMonthEmployeeRecordRespVOList(List<HrmSalaryMonthEmployeeRecordDO> employeeRecords) {
        if (CollUtil.isEmpty(employeeRecords)) {
            return Collections.emptyList();
        }

        // 1.1 批量查询员工和部门
        Set<Long> employeeIds = convertSet(employeeRecords, HrmSalaryMonthEmployeeRecordDO::getEmployeeId);
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeIds);
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(employeeMap.values(), HrmEmployeeDO::getDeptId));
        // 1.2 批量查询绩效系数和薪资项
        HrmSalaryMonthEmployeeRecordDO firstRecord = CollUtil.getFirst(employeeRecords);
        boolean sameMonth = employeeRecords.stream().allMatch(record ->
                Objects.equals(record.getYear(), firstRecord.getYear()) && Objects.equals(record.getMonth(), firstRecord.getMonth()));
        Map<Long, BigDecimal> coefficientMap = sameMonth ? monthEmployeeRecordService.getPerformanceCoefficientMap(new HrmSalaryPerformanceCoefficientReqVO()
                .setYear(firstRecord.getYear()).setMonth(firstRecord.getMonth()).setEmployeeIds(new ArrayList<>(employeeIds))) : Collections.emptyMap();
        // 2. 拼接响应
        List<HrmSalaryMonthEmployeeRecordRespVO> respVOs = BeanUtils.toBean(employeeRecords, HrmSalaryMonthEmployeeRecordRespVO.class);
        for (HrmSalaryMonthEmployeeRecordRespVO respVO : respVOs) {
            MapUtils.findAndThen(employeeMap, respVO.getEmployeeId(), employee -> {
                respVO.setEmployeeName(employee.getName()).setJobNumber(employee.getJobNumber()).setDeptId(employee.getDeptId()).setPostName(employee.getPostName());
                MapUtils.findAndThen(deptMap, employee.getDeptId(), dept -> respVO.setDeptName(dept.getName()));
            });
            respVO.setPerformanceCoefficient(coefficientMap.get(respVO.getEmployeeId()));
        }
        return respVOs;
    }
}
