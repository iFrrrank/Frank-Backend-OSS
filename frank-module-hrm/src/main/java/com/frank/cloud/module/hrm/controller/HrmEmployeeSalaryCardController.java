package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.ip.utils.AreaUtils;
import com.frank.cloud.module.hrm.entity.HrmEmployeeSalaryCardDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeSalaryCardRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeSalaryCardSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeSalaryCardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - HRM 员工工资卡")
@RestController
@RequestMapping("/hrm/employee/salary-card")
@Validated
public class HrmEmployeeSalaryCardController {

    @Resource
    private HrmEmployeeSalaryCardService salaryCardService;

    /**
     * 获取员工工资卡
     *
     * @param employeeId 员工 Id
     * @return 员工工资卡
     */
    @GetMapping("/get")
    @Operation(summary = "获取员工工资卡")
    @Parameter(name = "employeeId", description = "员工 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<HrmEmployeeSalaryCardRespVO> getEmployeeSalaryCard(@RequestParam("employeeId") Long employeeId) {
        HrmEmployeeSalaryCardDO salaryCard = salaryCardService.getSalaryCardByEmployeeId(employeeId);
        if (salaryCard == null) {
            return success(null);
        }
        HrmEmployeeSalaryCardRespVO respVO = BeanUtils.toBean(salaryCard, HrmEmployeeSalaryCardRespVO.class).setBankAreaName(AreaUtils.format(salaryCard.getBankAreaId()));
        return success(respVO);
    }

    /**
     * 保存员工工资卡
     *
     * @param reqVO 保存员工工资卡请求
     * @return 保存是否成功
     */
    @PutMapping("/save")
    @Operation(summary = "保存员工工资卡")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Long> saveEmployeeSalaryCard(@Valid @RequestBody HrmEmployeeSalaryCardSaveReqVO reqVO) {
        return success(salaryCardService.saveSalaryCard(reqVO));
    }

    /**
     * 删除员工工资卡
     *
     * @param employeeId 员工 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除员工工资卡")
    @Parameter(name = "employeeId", description = "员工 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> deleteEmployeeSalaryCard(@RequestParam("employeeId") Long employeeId) {
        salaryCardService.deleteSalaryCardByEmployeeId(employeeId);
        return success(true);
    }
}
