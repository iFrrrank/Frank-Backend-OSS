package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmRecruitPostTypeDO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitPostTypeRespVO;
import com.frank.cloud.module.hrm.service.HrmRecruitPostTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - HRM 招聘职位类型")
@RestController
@RequestMapping("/hrm/recruit/post-type")
@Validated
public class HrmRecruitPostTypeController {

    @Resource
    private HrmRecruitPostTypeService recruitPostTypeService;

    /**
     * 获取招聘职位类型列表
     *
     * @param status 招聘职位状态
     * @return 招聘职位类型列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取招聘职位类型列表")
    @Parameter(name = "status", description = "状态", example = "0")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:post:query')")
    public CommonResult<List<HrmRecruitPostTypeRespVO>> getRecruitPostTypeList(@RequestParam(value = "status", required = false) Integer status) {
        List<HrmRecruitPostTypeDO> postTypes = recruitPostTypeService.getRecruitPostTypeList(status);
        return success(BeanUtils.toBean(postTypes, HrmRecruitPostTypeRespVO.class));
    }
}
