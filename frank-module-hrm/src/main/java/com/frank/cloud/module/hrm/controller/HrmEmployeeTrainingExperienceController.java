package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmEmployeeTrainingExperienceDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeTrainingExperienceRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeTrainingExperienceSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeTrainingExperienceService;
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

@Tag(name = "管理后台 - HRM 员工培训经历")
@RestController
@RequestMapping("/hrm/employee/training-experience")
@Validated
public class HrmEmployeeTrainingExperienceController {

    @Resource
    private HrmEmployeeTrainingExperienceService trainingExperienceService;

    /**
     * 创建员工培训经历
     *
     * @param reqVO 创建员工培训经历请求
     * @return 员工培训经历 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建员工培训经历")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Long> createTrainingExperience(@Valid @RequestBody HrmEmployeeTrainingExperienceSaveReqVO reqVO) {
        return success(trainingExperienceService.createTrainingExperience(reqVO));
    }

    /**
     * 更新员工培训经历
     *
     * @param reqVO 更新员工培训经历请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新员工培训经历")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> updateTrainingExperience(@Valid @RequestBody HrmEmployeeTrainingExperienceSaveReqVO reqVO) {
        trainingExperienceService.updateTrainingExperience(reqVO);
        return success(true);
    }

    /**
     * 删除员工培训经历
     *
     * @param id 员工培训经历 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除员工培训经历")
    @Parameter(name = "id", description = "员工培训经历 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:delete')")
    public CommonResult<Boolean> deleteTrainingExperience(@RequestParam("id") Long id) {
        trainingExperienceService.deleteTrainingExperience(id);
        return success(true);
    }

    /**
     * 获取员工培训经历列表
     *
     * @param employeeId 员工 Id
     * @return 员工培训经历列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取员工培训经历列表")
    @Parameter(name = "employeeId", description = "员工 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<List<HrmEmployeeTrainingExperienceRespVO>> getTrainingExperienceList(@RequestParam("employeeId") Long employeeId) {
        List<HrmEmployeeTrainingExperienceDO> trainingExperiences = trainingExperienceService.getTrainingExperienceListByEmployeeId(employeeId);
        return success(BeanUtils.toBean(trainingExperiences, HrmEmployeeTrainingExperienceRespVO.class));
    }
}
