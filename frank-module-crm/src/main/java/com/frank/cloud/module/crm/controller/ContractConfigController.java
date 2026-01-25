package com.frank.cloud.module.crm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.crm.entity.ContractConfigDO;
import com.frank.cloud.module.crm.entity.vo.ContractConfigRespVO;
import com.frank.cloud.module.crm.entity.vo.ContractConfigSaveReqVO;
import com.frank.cloud.module.crm.service.ContractConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - CRM 合同配置")
@RestController
@RequestMapping("/crm/contract-config")
@Validated
public class ContractConfigController {

    @Resource
    private ContractConfigService contractConfigService;

    /**
     * 获取合同配置
     *
     * @return 合同配置
     */
    @GetMapping("/get")
    @Operation(summary = "获取合同配置")
    @PreAuthorize("@ss.hasPermission('crm:contract-config:query')")
    public CommonResult<ContractConfigRespVO> getCustomerPoolConfig() {
        ContractConfigDO config = contractConfigService.getContractConfig();
        return success(BeanUtils.toBean(config, ContractConfigRespVO.class));
    }

    /**
     * 更新合同配置
     *
     * @param updateReqVO 更新合同配置请求
     * @return 更新合同配置是否成功
     */
    @PutMapping("/save")
    @Operation(summary = "更新合同配置")
    @PreAuthorize("@ss.hasPermission('crm:contract-config:update')")
    public CommonResult<Boolean> saveCustomerPoolConfig(@Valid @RequestBody ContractConfigSaveReqVO updateReqVO) {
        contractConfigService.saveContractConfig(updateReqVO);
        return success(true);
    }
}
