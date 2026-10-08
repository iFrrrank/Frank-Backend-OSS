package com.frank.cloud.module.hrm.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmSalarySlipDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeListReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalarySlipOptionRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalarySlipPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalarySlipRemarkReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalarySlipRespVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.frank.cloud.module.hrm.service.HrmSalarySlipService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - HRM 工资条")
@RestController
@RequestMapping("/hrm/salary/slip")
@Validated
public class HrmSalarySlipController {

    @Resource
    private HrmSalarySlipService salarySlipService;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;

    /**
     * 获取工资条分页列表
     *
     * @param reqVO 工资条分页请求
     * @return 工资条分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取工资条分页列表")
    @PreAuthorize("@ss.hasPermission('hrm:salary:slip:query')")
    public CommonResult<PageResult<HrmSalarySlipRespVO>> getSalarySlipPage(@Validated HrmSalarySlipPageReqVO reqVO) {
        // 1. 根据员工展示条件获取员工 Id
        if (StrUtil.isNotBlank(reqVO.getSearch()) || reqVO.getDeptId() != null) {
            HrmEmployeeListReqVO employeeReqVO = new HrmEmployeeListReqVO();
            employeeReqVO.setSearch(reqVO.getSearch());
            employeeReqVO.setDeptId(reqVO.getDeptId());
            Set<Long> employeeIds = convertSet(employeeService.getEmployeeList(employeeReqVO), HrmEmployeeDO::getId);
            if (CollUtil.isNotEmpty(reqVO.getEmployeeIds())) {
                employeeIds.retainAll(reqVO.getEmployeeIds());
            }
            if (CollUtil.isEmpty(employeeIds)) {
                return success(PageResult.empty());
            }
            reqVO.setEmployeeIds(new ArrayList<>(employeeIds));
        }

        // 2. 查询工资条并拼接响应
        PageResult<HrmSalarySlipDO> pageResult = salarySlipService.getSalarySlipPage(reqVO);
        return success(new PageResult<>(buildSalarySlipRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 获取工资条
     *
     * @param id 工资条 Id
     * @return 工资条详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取工资条")
    @Parameter(name = "id", description = "工资条 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:salary:slip:query')")
    public CommonResult<HrmSalarySlipRespVO> getSalarySlip(@RequestParam("id") Long id) {
        return success(buildSalarySlipRespVO(salarySlipService.getSalarySlip(id)));
    }

    /**
     * 修改工资条备注
     *
     * @param reqVO 修改工资条备注请求
     * @return 修改是否成功
     */
    @PutMapping("/remark")
    @Operation(summary = "修改工资条备注")
    @PreAuthorize("@ss.hasPermission('hrm:salary:slip:update')")
    public CommonResult<Boolean> updateSalarySlipRemark(@Valid @RequestBody HrmSalarySlipRemarkReqVO reqVO) {
        salarySlipService.updateSalarySlipRemark(reqVO);
        return success(true);
    }

    private HrmSalarySlipRespVO buildSalarySlipRespVO(HrmSalarySlipDO salarySlip) {
        if (salarySlip == null) {
            return null;
        }
        return CollUtil.getFirst(buildSalarySlipRespVOList(Collections.singletonList(salarySlip)));
    }

    private List<HrmSalarySlipRespVO> buildSalarySlipRespVOList(List<HrmSalarySlipDO> salarySlips) {
        if (CollUtil.isEmpty(salarySlips)) {
            return Collections.emptyList();
        }
        // 1. 获取员工、部门信息
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(convertSet(salarySlips, HrmSalarySlipDO::getEmployeeId));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(employeeMap.values(), HrmEmployeeDO::getDeptId));

        // 2. 拼接响应
        return convertList(salarySlips, salarySlip -> {
            HrmSalarySlipRespVO respVO = BeanUtils.toBean(salarySlip, HrmSalarySlipRespVO.class);
            HrmEmployeeDO employee = employeeMap.get(salarySlip.getEmployeeId());
            if (employee != null) {
                respVO.setEmployeeName(employee.getName()).setJobNumber(employee.getJobNumber())
                        .setMobile(employee.getMobile()).setDeptId(employee.getDeptId())
                        .setPostName(employee.getPostName());
                MapUtils.findAndThen(deptMap, employee.getDeptId(), dept -> respVO.setDeptName(dept.getName()));
            }
            respVO.setOptions(BeanUtils.toBean(salarySlip.getOptions(), HrmSalarySlipOptionRespVO.class));
            return respVO;
        });
    }
}
