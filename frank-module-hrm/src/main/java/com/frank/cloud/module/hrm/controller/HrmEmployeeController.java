package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeCreateFromUserReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeNotifyRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - HRM 员工档案")
@RestController
@RequestMapping("/hrm/employee")
@Validated
public class HrmEmployeeController {

    @Resource
    private HrmEmployeeService employeeService;

    /**
     * 创建员工档案
     *
     * @param createReqVO 创建员工档案请求
     * @return 员工档案 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建员工档案")
    @PreAuthorize("@ss.hasPermission('hrm:employee:create')")
    public CommonResult<Long> createEmployee(@Valid @RequestBody HrmEmployeeSaveReqVO createReqVO) {
        return success(employeeService.createEmployee(createReqVO));
    }

    /**
     * 从未建档后台用户批量创建员工档案
     *
     * @param createReqVOList 创建员工档案请求列表
     * @return 员工档案 Ids
     */
    @PostMapping("/create-list")
    @Operation(summary = "从未建档后台用户批量创建员工档案")
    @PreAuthorize("@ss.hasPermission('hrm:employee:create')")
    public CommonResult<List<Long>> createEmployeeList(
            @RequestBody @NotEmpty(message = "待创建员工列表不能为空")
            @Size(max = 100, message = "单次最多创建 100 名员工")
            List<@Valid HrmEmployeeCreateFromUserReqVO> createReqVOList) {
        return success(employeeService.createEmployeeList(createReqVOList));
    }

    /**
     * 获取已经建立员工档案的后台用户 Ids
     *
     * @return 已经建立员工档案的后台用户 Ids
     */
    @GetMapping("/bound-user-id-list")
    @Operation(summary = "获取已经建立员工档案的后台用户 Ids")
    @PreAuthorize("@ss.hasPermission('hrm:employee:create')")
    public CommonResult<List<Long>> getBoundUserIdList() {
        return success(employeeService.getBoundUserIdList());
    }

    /**
     * 发送填写员工档案通知
     *
     * @param ids 员工 Ids
     * @return 发送结果
     */
    @PostMapping("/send-profile-fill-message")
    @Operation(summary = "发送填写员工档案通知")
    @Parameter(name = "ids", description = "员工 Ids", required = true, example = "1024, 1025")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<HrmEmployeeNotifyRespVO> sendEmployeeProfileFillMessage(
            @RequestParam("ids") @NotEmpty(message = "员工不能为空")
            @Size(max = 100, message = "单次最多通知 100 名员工") List<Long> ids) {
        return success(employeeService.sendEmployeeProfileFillMessage(ids));
    }

    /**
     * 更新员工档案
     *
     * @param updateReqVO 更新员工档案请求
     * @return 更新员工档案是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新员工档案")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> updateEmployee(@Valid @RequestBody HrmEmployeeSaveReqVO updateReqVO) {
        employeeService.updateEmployee(updateReqVO);
        return success(true);
    }

    /**
     * 删除员工档案
     *
     * @param id 员工档案 Id
     * @return 删除员工档案是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除员工档案")
    @Parameter(name = "id", description = "员工档案 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:delete')")
    public CommonResult<Boolean> deleteEmployee(@RequestParam("id") Long id) {
        employeeService.deleteEmployee(id);
        return success(true);
    }

    /**
     * 批量删除员工档案
     *
     * @param ids 员工档案 Ids
     * @return 批量删除员工档案是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除员工档案")
    @Parameter(name = "ids", description = "员工档案 Ids", required = true, example = "1024, 1025")
    @PreAuthorize("@ss.hasPermission('hrm:employee:delete')")
    public CommonResult<Boolean> deleteEmployeeList(@RequestParam("ids") @NotEmpty List<Long> ids) {
        employeeService.deleteEmployeeList(ids);
        return success(true);
    }
}
