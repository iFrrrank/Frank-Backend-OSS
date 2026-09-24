package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmInsuranceEmployeeInfoDO;
import com.frank.cloud.module.hrm.entity.HrmInsuranceSchemeDO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceEmployeeInfoRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceEmployeeInfoSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceEmployeeInfoUpdateSchemeReqVO;
import com.frank.cloud.module.hrm.service.HrmInsuranceEmployeeInfoService;
import com.frank.cloud.module.hrm.service.HrmInsuranceSchemeService;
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

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - HRM 员工参保信息")
@RestController
@RequestMapping("/hrm/insurance/employee-info")
@Validated
public class HrmInsuranceEmployeeInfoController {

    @Resource
    private HrmInsuranceEmployeeInfoService insuranceEmployeeInfoService;

    @Resource
    private HrmInsuranceSchemeService insuranceSchemeService;

    /**
     * 获取员工参保信息
     *
     * @param employeeId 员工 Id
     * @return 员工参保信息
     */
    @GetMapping("/get")
    @Operation(summary = "获取员工参保信息")
    @Parameter(name = "employeeId", description = "员工 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:employee-info:query')")
    public CommonResult<HrmInsuranceEmployeeInfoRespVO> getInsuranceEmployeeInfo(@RequestParam("employeeId") Long employeeId) {
        HrmInsuranceEmployeeInfoDO employeeInfo = insuranceEmployeeInfoService.getInsuranceEmployeeInfoByEmployeeId(employeeId);
        HrmInsuranceEmployeeInfoRespVO respVO = BeanUtils.toBean(employeeInfo, HrmInsuranceEmployeeInfoRespVO.class);
        if (respVO != null && respVO.getSchemeId() != null) {
            HrmInsuranceSchemeDO scheme = insuranceSchemeService.getScheme(respVO.getSchemeId());
            respVO.setSchemeName(scheme == null ? null : scheme.getName());
        }
        return success(respVO);
    }

    /**
     * 保存员工参保信息
     *
     * @param reqVO 员工参保信息
     * @return 员工参保信息 Id
     */
    @PutMapping("/save")
    @Operation(summary = "保存员工参保信息")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:employee-info:update')")
    public CommonResult<Long> saveInsuranceEmployeeInfo(@Valid @RequestBody HrmInsuranceEmployeeInfoSaveReqVO reqVO) {
        return success(insuranceEmployeeInfoService.saveInsuranceEmployeeInfo(reqVO));
    }

    /**
     * 更新员工参保方案
     *
     * @param reqVO 更新员工参保方案请求
     * @return 更新是否成功
     */
    @PutMapping("/update-scheme")
    @Operation(summary = "更新员工参保方案")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:employee-info:update')")
    public CommonResult<Boolean> updateEmployeeScheme(@Valid @RequestBody HrmInsuranceEmployeeInfoUpdateSchemeReqVO reqVO) {
        insuranceEmployeeInfoService.updateEmployeeScheme(reqVO.getEmployeeId(), reqVO.getSchemeId());
        return success(true);
    }
}
