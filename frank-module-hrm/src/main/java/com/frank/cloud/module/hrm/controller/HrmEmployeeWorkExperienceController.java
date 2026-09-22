package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmEmployeeWorkExperienceDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeWorkExperienceRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeWorkExperienceSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeWorkExperienceService;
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


@Tag(name = "管理后台 - HRM 员工工作经历")
@RestController
@RequestMapping("/hrm/employee/work-experience")
@Validated
public class HrmEmployeeWorkExperienceController {

    @Resource
    private HrmEmployeeWorkExperienceService workExperienceService;

    /**
     * 创建员工工作经历
     *
     * @param reqVO 创建员工工作经历请求
     * @return 工作经历 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建员工工作经历")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Long> createWorkExperience(@Valid @RequestBody HrmEmployeeWorkExperienceSaveReqVO reqVO) {
        return success(workExperienceService.createWorkExperience(reqVO));
    }

    /**
     * 更新员工工作经历
     *
     * @param reqVO 更新员工工作经历请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新员工工作经历")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> updateWorkExperience(@Valid @RequestBody HrmEmployeeWorkExperienceSaveReqVO reqVO) {
        workExperienceService.updateWorkExperience(reqVO);
        return success(true);
    }

    /**
     * 删除员工工作经历
     *
     * @param id 工作经历 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除员工工作经历")
    @Parameter(name = "id", description = "工作经历 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:delete')")
    public CommonResult<Boolean> deleteWorkExperience(@RequestParam("id") Long id) {
        workExperienceService.deleteWorkExperience(id);
        return success(true);
    }

    /**
     * 获取员工工作经历列表
     *
     * @param employeeId 员工 Id
     * @return 员工工作经历列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取员工工作经历列表")
    @Parameter(name = "employeeId", description = "员工 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<List<HrmEmployeeWorkExperienceRespVO>> getWorkExperienceList(@RequestParam("employeeId") Long employeeId) {
        List<HrmEmployeeWorkExperienceDO> workExperiences = workExperienceService.getWorkExperienceListByEmployeeId(employeeId);
        return success(BeanUtils.toBean(workExperiences, HrmEmployeeWorkExperienceRespVO.class));
    }
}
