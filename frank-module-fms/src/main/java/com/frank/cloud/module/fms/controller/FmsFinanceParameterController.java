package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.fms.entity.FmsFinanceParameterDO;
import com.frank.cloud.module.fms.entity.vo.FmsFinanceParameterRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsFinanceParameterUpdateReqVO;
import com.frank.cloud.module.fms.service.FmsFinanceParameterService;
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
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - FMS 财务参数")
@RestController
@RequestMapping("/fms/config/finance-parameter")
@Validated
public class FmsFinanceParameterController {

    @Resource
    private FmsFinanceParameterService financeParameterService;

    /**
     * 获取财务参数
     *
     * @param accountSetId 账套 Id
     * @return 财务参数详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取财务参数")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:config:finance-parameter:query')")
    public CommonResult<FmsFinanceParameterRespVO> getFinanceParameter(@RequestParam("accountSetId") Long accountSetId) {
        FmsFinanceParameterDO financeParameter = financeParameterService.getFinanceParameter(accountSetId, getLoginUserId());
        return success(BeanUtils.toBean(financeParameter, FmsFinanceParameterRespVO.class));
    }

    /**
     * 更新财务参数
     *
     * @param updateReqVO 更新财务参数请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新财务参数")
    @PreAuthorize("@ss.hasPermission('fms:config:finance-parameter:update')")
    public CommonResult<Boolean> updateFinanceParameter(@Valid @RequestBody FmsFinanceParameterUpdateReqVO updateReqVO) {
        financeParameterService.updateFinanceParameter(updateReqVO, getLoginUserId());
        return success(true);
    }
}
