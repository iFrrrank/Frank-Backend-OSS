package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmSalaryChangeTemplateDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryChangeTemplateRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryChangeTemplateSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmSalaryChangeTemplateService;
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
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - HRM 调薪模板")
@RestController
@RequestMapping("/hrm/salary/change-template")
@Validated
public class HrmSalaryChangeTemplateController {

    @Resource
    private HrmSalaryChangeTemplateService salaryChangeTemplateService;

    /**
     * 创建调薪模板
     *
     * @param createReqVO 创建调薪模板请求
     * @return 调薪模板 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建调薪模板")
    @PreAuthorize("@ss.hasPermission('hrm:salary:change-template:create')")
    public CommonResult<Long> createSalaryChangeTemplate(@Valid @RequestBody HrmSalaryChangeTemplateSaveReqVO createReqVO) {
        return success(salaryChangeTemplateService.createSalaryChangeTemplate(createReqVO));
    }

    /**
     * 更新调薪模板
     *
     * @param updateReqVO 更新调薪模板请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新调薪模板")
    @PreAuthorize("@ss.hasPermission('hrm:salary:change-template:update')")
    public CommonResult<Boolean> updateSalaryChangeTemplate(@Valid @RequestBody HrmSalaryChangeTemplateSaveReqVO updateReqVO) {
        salaryChangeTemplateService.updateSalaryChangeTemplate(updateReqVO);
        return success(true);
    }

    /**
     * 删除调薪模板
     *
     * @param id 调薪模板 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除调薪模板")
    @Parameter(name = "id", description = "调薪模板 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:salary:change-template:delete')")
    public CommonResult<Boolean> deleteSalaryChangeTemplate(@RequestParam("id") Long id) {
        salaryChangeTemplateService.deleteSalaryChangeTemplate(id);
        return success(true);
    }

    /**
     * 获取调薪模板
     *
     * @param id 调薪模板 Id
     * @return 调薪模板
     */
    @GetMapping("/get")
    @Operation(summary = "获取调薪模板")
    @Parameter(name = "id", description = "调薪模板 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:salary:change-template:query')")
    public CommonResult<HrmSalaryChangeTemplateRespVO> getSalaryChangeTemplate(@RequestParam("id") Long id) {
        HrmSalaryChangeTemplateDO template = salaryChangeTemplateService.getSalaryChangeTemplate(id);
        return success(BeanUtils.toBean(template, HrmSalaryChangeTemplateRespVO.class));
    }

    /**
     * 获取调薪模板列表
     *
     * @return 调薪模板列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取调薪模板列表")
    @PreAuthorize("@ss.hasPermission('hrm:salary:change-template:query') or @ss.hasPermission('hrm:salary:employee-info:query')")
    public CommonResult<List<HrmSalaryChangeTemplateRespVO>> getSalaryChangeTemplateList() {
        List<HrmSalaryChangeTemplateDO> list = salaryChangeTemplateService.getSalaryChangeTemplateList();
        return success(BeanUtils.toBean(list, HrmSalaryChangeTemplateRespVO.class));
    }
}
