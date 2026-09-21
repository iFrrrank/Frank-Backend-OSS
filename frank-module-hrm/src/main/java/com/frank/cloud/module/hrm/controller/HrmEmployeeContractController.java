package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmEmployeeContractDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeContractRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeContractSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeContractService;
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

@Tag(name = "管理后台 - HRM 员工合同")
@RestController
@RequestMapping("/hrm/employee/contract")
@Validated
public class HrmEmployeeContractController {

    @Resource
    private HrmEmployeeContractService contractService;

    /**
     * 创建员工合同
     *
     * @param reqVO 创建员工合同请求
     * @return 员工合同 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建员工合同")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Long> createContract(@Valid @RequestBody HrmEmployeeContractSaveReqVO reqVO) {
        return success(contractService.createContract(reqVO));
    }

    /**
     * 更新员工合同
     *
     * @param reqVO 更新员工合同请求
     * @return 更新员工合同是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新员工合同")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> updateContract(@Valid @RequestBody HrmEmployeeContractSaveReqVO reqVO) {
        contractService.updateContract(reqVO);
        return success(true);
    }

    /**
     * 删除员工合同
     *
     * @param id 员工合同 Id
     * @return 删除员工合同是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除员工合同")
    @Parameter(name = "id", description = "员工合同 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:delete')")
    public CommonResult<Boolean> deleteContract(@RequestParam("id") Long id) {
        contractService.deleteContract(id);
        return success(true);
    }

    /**
     * 获取员工合同列表
     *
     * @param employeeId 员工 Id
     * @return 员工合同列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取员工合同列表")
    @Parameter(name = "employeeId", description = "员工 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<List<HrmEmployeeContractRespVO>> getContractList(@RequestParam("employeeId") Long employeeId) {
        List<HrmEmployeeContractDO> contracts = contractService.getContractListByEmployeeId(employeeId);
        return success(BeanUtils.toBean(contracts, HrmEmployeeContractRespVO.class));
    }
}
