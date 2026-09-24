package com.frank.cloud.module.hrm.controller;


import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceStandardProjectListReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceStandardProjectRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceStandardTypeListReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceStandardTypeRespVO;
import com.frank.cloud.module.hrm.service.HrmInsuranceStandardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - HRM 标准参保数据")
@RestController
@RequestMapping("/hrm/insurance/standard")
@Validated
public class HrmInsuranceStandardController {

    @Resource
    private HrmInsuranceStandardService insuranceStandardService;

    /**
     * 获取标准参保类型列表
     *
     * @param reqVO 获取标准参保类型请求
     * @return 标准参保类型列表
     */
    @GetMapping("/type-list")
    @Operation(summary = "获取标准参保类型列表")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:scheme:query')")
    public CommonResult<List<HrmInsuranceStandardTypeRespVO>> getStandardTypeList(@Valid HrmInsuranceStandardTypeListReqVO reqVO) {
        return success(insuranceStandardService.getStandardTypeList(reqVO.getAreaId()));
    }

    /**
     * 获取标准参保项目列表
     *
     * @param reqVO 获取标准参保项目请求
     * @return 标准参保项目列表
     */
    @GetMapping("/project-list")
    @Operation(summary = "获取标准参保项目列表")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:scheme:query')")
    public CommonResult<List<HrmInsuranceStandardProjectRespVO>> getStandardProjectList(@Valid HrmInsuranceStandardProjectListReqVO reqVO) {
        return success(insuranceStandardService.getStandardProjectList(reqVO.getAreaId(), reqVO.getTypeCode()));
    }
}
