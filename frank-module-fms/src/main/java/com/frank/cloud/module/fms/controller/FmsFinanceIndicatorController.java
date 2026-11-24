package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.fms.entity.FmsFinanceIndicatorDO;
import com.frank.cloud.module.fms.entity.vo.FmsFinanceIndicatorRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsFinanceIndicatorSaveReqVO;
import com.frank.cloud.module.fms.service.FmsFinanceIndicatorService;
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
import javax.validation.constraints.NotNull;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - FMS 财务指标")
@RestController
@RequestMapping("/fms/config/finance-indicator")
@Validated
public class FmsFinanceIndicatorController {

    @Resource
    private FmsFinanceIndicatorService financeIndicatorService;

    /**
     * 创建首页财务指标
     *
     * @param reqVO 请求参数
     * @return 财务指标 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建首页财务指标")
    @PreAuthorize("@ss.hasPermission('fms:config:finance-indicator:create')")
    public CommonResult<Long> create(@Valid @RequestBody FmsFinanceIndicatorSaveReqVO reqVO) {
        return success(financeIndicatorService.createFinanceIndicator(reqVO, getLoginUserId()));
    }

    /**
     * 修改首页财务指标
     *
     * @param reqVO 请求参数
     * @return 修改是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改首页财务指标")
    @PreAuthorize("@ss.hasPermission('fms:config:finance-indicator:update')")
    public CommonResult<Boolean> update(@Valid @RequestBody FmsFinanceIndicatorSaveReqVO reqVO) {
        financeIndicatorService.updateFinanceIndicator(reqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 删除首页财务指标
     *
     * @param accountSetId 账套 Id
     * @param id           指标Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除首页财务指标")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    @Parameter(name = "id", description = "指标Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:config:finance-indicator:delete')")
    public CommonResult<Boolean> delete(@RequestParam("accountSetId") @NotNull Long accountSetId, @RequestParam("id") @NotNull Long id) {
        financeIndicatorService.deleteFinanceIndicator(accountSetId, id, getLoginUserId());
        return success(true);
    }

    /**
     * 获取首页财务指标
     *
     * @param accountSetId 账套 Id
     * @param id           指标Id
     * @return 财务指标详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取首页财务指标")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    @Parameter(name = "id", description = "指标Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:config:finance-indicator:query')")
    public CommonResult<FmsFinanceIndicatorRespVO> get(@RequestParam("accountSetId") @NotNull Long accountSetId, @RequestParam("id") @NotNull Long id) {
        FmsFinanceIndicatorDO indicator = financeIndicatorService.getFinanceIndicator(accountSetId, id, getLoginUserId());
        return success(BeanUtils.toBean(indicator, FmsFinanceIndicatorRespVO.class));
    }

    /**
     * 获取首页财务指标列表
     *
     * @param accountSetId 账套 Id
     * @return 财务指标列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取首页财务指标列表")
    @PreAuthorize("@ss.hasPermission('fms:config:finance-indicator:query')")
    public CommonResult<List<FmsFinanceIndicatorRespVO>> getList(@RequestParam("accountSetId") @NotNull Long accountSetId) {
        List<FmsFinanceIndicatorDO> list = financeIndicatorService.getFinanceIndicatorList(accountSetId, getLoginUserId());
        return success(BeanUtils.toBean(list, FmsFinanceIndicatorRespVO.class));
    }
}
