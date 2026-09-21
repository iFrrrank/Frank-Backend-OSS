package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeArchiveFieldConfigSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeCreateFieldConfigSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeFieldConfigRespVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeFieldConfigService;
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
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - HRM 员工字段配置")
@RestController
@RequestMapping("/hrm/employee/config")
@Validated
public class HrmEmployeeFieldConfigController {

    @Resource
    private HrmEmployeeFieldConfigService employeeFieldConfigService;

    /**
     * 获取新建员工字段配置列表
     *
     * @param entryStatus 员工入职状态
     * @return 新建员工字段配置列表
     */
    @GetMapping("/create-field/list")
    @Operation(summary = "获取新建员工字段配置列表")
    @Parameter(name = "entryStatus", description = "入职状态：1 在职，2 待入职", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('hrm:employee:config:query') or @ss.hasPermission('hrm:employee:create')")
    public CommonResult<List<HrmEmployeeFieldConfigRespVO>> getEmployeeCreateFieldConfigList(@RequestParam("entryStatus") Integer entryStatus) {
        return success(employeeFieldConfigService.getEmployeeCreateFieldConfigList(entryStatus));
    }

    /**
     * 保存新建员工字段配置
     *
     * @param reqVO 保存新建员工字段配置请求
     * @return 保存是否成功
     */
    @PutMapping("/create-field/save")
    @Operation(summary = "保存新建员工字段配置")
    @PreAuthorize("@ss.hasPermission('hrm:employee:config:update')")
    public CommonResult<Boolean> saveEmployeeCreateFieldConfig(@Valid @RequestBody HrmEmployeeCreateFieldConfigSaveReqVO reqVO) {
        employeeFieldConfigService.saveEmployeeCreateFieldConfig(reqVO);
        return success(true);
    }

    /**
     * 获取员工档案字段配置列表
     *
     * @return 员工档案字段配置列表
     */
    @GetMapping("/archive-field/list")
    @Operation(summary = "获取员工档案字段配置")
    @PreAuthorize("@ss.hasPermission('hrm:employee:config:query')")
    public CommonResult<List<HrmEmployeeFieldConfigRespVO>> getEmployeeArchiveFieldConfigList() {
        return success(employeeFieldConfigService.getEmployeeArchiveFieldConfigList());
    }

    /**
     * 保存员工档案字段配置
     *
     * @param reqVO 保存员工档案字段配置请求
     * @return 保存是否成功
     */
    @PutMapping("/archive-field/save")
    @Operation(summary = "保存员工档案字段配置")
    @PreAuthorize("@ss.hasPermission('hrm:employee:config:update')")
    public CommonResult<Boolean> saveEmployeeArchiveFieldConfig(@Valid @RequestBody HrmEmployeeArchiveFieldConfigSaveReqVO reqVO) {
        employeeFieldConfigService.saveEmployeeArchiveFieldConfig(reqVO);
        return success(true);
    }
}
