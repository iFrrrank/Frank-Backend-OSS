package com.frank.cloud.module.crm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.crm.entity.CustomerPoolConfigDO;
import com.frank.cloud.module.crm.entity.vo.CustomerPoolConfigRespVO;
import com.frank.cloud.module.crm.entity.vo.CustomerPoolConfigSaveReqVO;
import com.frank.cloud.module.crm.service.CustomerPoolConfigService;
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

@Tag(name = "管理后台 - CRM 客户公海配置")
@RestController
@RequestMapping("/crm/customer-pool-config")
@Validated
public class CustomerPoolConfigController {

    @Resource
    private CustomerPoolConfigService customerPoolConfigService;

    /**
     * 获取客户公海规则设置
     *
     * @return 客户公海规则设置
     */
    @GetMapping("/get")
    @Operation(summary = "获取客户公海规则设置")
    @PreAuthorize("@ss.hasPermission('crm:customer-pool-config:query')")
    public CommonResult<CustomerPoolConfigRespVO> getCustomerPoolConfig() {
        CustomerPoolConfigDO poolConfig = customerPoolConfigService.getCustomerPoolConfig();
        return success(BeanUtils.toBean(poolConfig, CustomerPoolConfigRespVO.class));
    }

    /**
     * 更新客户公海规则设置
     *
     * @param updateReqVO 更新客户公海规则设置请求
     * @return 更新客户公海规则设置是否成功
     */
    @PutMapping("/save")
    @Operation(summary = "更新客户公海规则设置")
    @PreAuthorize("@ss.hasPermission('crm:customer-pool-config:update')")
    public CommonResult<Boolean> updateCustomerPoolConfig(@Valid @RequestBody CustomerPoolConfigSaveReqVO updateReqVO) {
        customerPoolConfigService.updateCustomerPoolConfig(updateReqVO);
        return success(true);
    }
}
