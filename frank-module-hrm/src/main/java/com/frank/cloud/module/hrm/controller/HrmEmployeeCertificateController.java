package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmEmployeeCertificateDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeCertificateRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeCertificateSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeCertificateService;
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

@Tag(name = "管理后台 - HRM 员工证书")
@RestController
@RequestMapping("/hrm/employee/certificate")
@Validated
public class HrmEmployeeCertificateController {

    @Resource
    private HrmEmployeeCertificateService certificateService;

    /**
     * 创建员工证书
     *
     * @param reqVO 创建员工证书请求
     * @return 员工证书 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建员工证书")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Long> createCertificate(@Valid @RequestBody HrmEmployeeCertificateSaveReqVO reqVO) {
        return success(certificateService.createCertificate(reqVO));
    }

    /**
     * 更新员工证书
     *
     * @param reqVO 更新员工证书请求
     * @return 更新员工证书是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新员工证书")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> updateCertificate(@Valid @RequestBody HrmEmployeeCertificateSaveReqVO reqVO) {
        certificateService.updateCertificate(reqVO);
        return success(true);
    }

    /**
     * 删除员工证书
     *
     * @param id 员工证书 Id
     * @return 删除员工证书是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除员工证书")
    @Parameter(name = "id", description = "员工证书 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:delete')")
    public CommonResult<Boolean> deleteCertificate(@RequestParam("id") Long id) {
        certificateService.deleteCertificate(id);
        return success(true);
    }

    /**
     * 获取员工证书列表
     *
     * @param employeeId 员工 Id
     * @return 员工证书列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取员工证书列表")
    @Parameter(name = "employeeId", description = "员工 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<List<HrmEmployeeCertificateRespVO>> getCertificateList(@RequestParam("employeeId") Long employeeId) {
        List<HrmEmployeeCertificateDO> certificates = certificateService.getCertificateListByEmployeeId(employeeId);
        return success(BeanUtils.toBean(certificates, HrmEmployeeCertificateRespVO.class));
    }
}
