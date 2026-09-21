package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmEmployeeEducationExperienceDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeEducationExperienceRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeEducationExperienceSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeEducationExperienceService;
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

@Tag(name = "管理后台 - HRM 员工教育经历")
@RestController
@RequestMapping("/hrm/employee/education-experience")
@Validated
public class HrmEmployeeEducationExperienceController {

    @Resource
    private HrmEmployeeEducationExperienceService educationExperienceService;

    /**
     * 创建员工教育经历
     *
     * @param reqVO 创建员工教育经历请求
     * @return 教育经历 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建员工教育经历")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Long> createEducationExperience(@Valid @RequestBody HrmEmployeeEducationExperienceSaveReqVO reqVO) {
        return success(educationExperienceService.createEducationExperience(reqVO));
    }

    /**
     * 更新员工教育经历
     *
     * @param reqVO 更新员工教育经历请求
     * @return 更新员工教育经历是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新员工教育经历")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> updateEducationExperience(@Valid @RequestBody HrmEmployeeEducationExperienceSaveReqVO reqVO) {
        educationExperienceService.updateEducationExperience(reqVO);
        return success(true);
    }

    /**
     * 删除员工教育经历
     *
     * @param id 教育经历 Id
     * @return 删除员工教育经历是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除员工教育经历")
    @Parameter(name = "id", description = "教育经历 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:delete')")
    public CommonResult<Boolean> deleteEducationExperience(@RequestParam("id") Long id) {
        educationExperienceService.deleteEducationExperience(id);
        return success(true);
    }

    /**
     * 获取员工教育经历列表
     *
     * @param employeeId 员工 Id
     * @return 员工教育经历列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取员工教育经历列表")
    @Parameter(name = "employeeId", description = "员工 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<List<HrmEmployeeEducationExperienceRespVO>> getEducationExperienceList(@RequestParam("employeeId") Long employeeId) {
        List<HrmEmployeeEducationExperienceDO> educationExperiences = educationExperienceService.getEducationExperienceListByEmployeeId(employeeId);
        return success(BeanUtils.toBean(educationExperiences, HrmEmployeeEducationExperienceRespVO.class));
    }
}
