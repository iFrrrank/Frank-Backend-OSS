package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmSalaryConfigDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryConfigCreateReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryConfigRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryConfigUpdateReqVO;
import com.frank.cloud.module.hrm.service.HrmSalaryConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - HRM 薪资配置")
@RestController
@RequestMapping("/hrm/salary/config")
@Validated
public class HrmSalaryConfigController {

    @Resource
    private HrmSalaryConfigService salaryConfigService;

    /**
     * 创建薪资配置
     *
     * @param reqVO 创建薪资配置请求
     * @return 薪资配置 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建薪资配置")
    @PreAuthorize("@ss.hasPermission('hrm:salary:config:update')")
    public CommonResult<Long> createSalaryConfig(@Valid @RequestBody HrmSalaryConfigCreateReqVO reqVO) {
        return success(salaryConfigService.createSalaryConfig(reqVO));
    }

    /**
     * 更新薪资配置
     *
     * @param reqVO 更新薪资配置请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新薪资配置")
    @PreAuthorize("@ss.hasPermission('hrm:salary:config:update')")
    public CommonResult<Boolean> updateSalaryConfig(@Valid @RequestBody HrmSalaryConfigUpdateReqVO reqVO) {
        salaryConfigService.updateSalaryConfig(reqVO);
        return success(true);
    }

    /**
     * 获取薪资配置
     *
     * @return 薪资配置详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取薪资配置")
    @PreAuthorize("@ss.hasPermission('hrm:salary:config:query')")
    public CommonResult<HrmSalaryConfigRespVO> getSalaryConfig() {
        HrmSalaryConfigDO config = salaryConfigService.getSalaryConfig();
        return success(BeanUtils.toBean(config, HrmSalaryConfigRespVO.class));
    }
}
