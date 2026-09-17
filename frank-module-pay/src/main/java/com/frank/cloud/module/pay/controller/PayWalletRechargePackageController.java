package com.frank.cloud.module.pay.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.pay.entity.PayWalletRechargePackageDO;
import com.frank.cloud.module.pay.entity.convert.PayWalletRechargePackageConvert;
import com.frank.cloud.module.pay.entity.vo.WalletRechargePackageCreateReqVO;
import com.frank.cloud.module.pay.entity.vo.WalletRechargePackagePageReqVO;
import com.frank.cloud.module.pay.entity.vo.WalletRechargePackageRespVO;
import com.frank.cloud.module.pay.entity.vo.WalletRechargePackageUpdateReqVO;
import com.frank.cloud.module.pay.service.PayWalletRechargePackageService;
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

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 钱包充值套餐")
@RestController
@RequestMapping("/pay/wallet-recharge-package")
@Validated
public class PayWalletRechargePackageController {

    @Resource
    private PayWalletRechargePackageService walletRechargePackageService;

    /**
     * 创建钱包充值套餐
     *
     * @param createReqVO 创建钱包充值套餐请求
     * @return 充值套餐 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建钱包充值套餐")
    @PreAuthorize("@ss.hasPermission('pay:wallet-recharge-package:create')")
    public CommonResult<Long> createWalletRechargePackage(@Valid @RequestBody WalletRechargePackageCreateReqVO createReqVO) {
        return success(walletRechargePackageService.createWalletRechargePackage(createReqVO));
    }

    /**
     * 更新钱包充值套餐
     *
     * @param updateReqVO 更新钱包充值套餐请求
     * @return 更新钱包充值套餐是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新钱包充值套餐")
    @PreAuthorize("@ss.hasPermission('pay:wallet-recharge-package:update')")
    public CommonResult<Boolean> updateWalletRechargePackage(@Valid @RequestBody WalletRechargePackageUpdateReqVO updateReqVO) {
        walletRechargePackageService.updateWalletRechargePackage(updateReqVO);
        return success(true);
    }

    /**
     * 删除钱包充值套餐
     *
     * @param id 充值套餐 Id
     * @return 删除钱包充值套餐是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除钱包充值套餐")
    @Parameter(name = "id", description = "充值套餐 Id", required = true)
    @PreAuthorize("@ss.hasPermission('pay:wallet-recharge-package:delete')")
    public CommonResult<Boolean> deleteWalletRechargePackage(@RequestParam("id") Long id) {
        walletRechargePackageService.deleteWalletRechargePackage(id);
        return success(true);
    }

    /**
     * 获取钱包充值套餐
     *
     * @param id 充值套餐 Id
     * @return 充值套餐详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取钱包充值套餐")
    @Parameter(name = "id", description = "充值套餐 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('pay:wallet-recharge-package:query')")
    public CommonResult<WalletRechargePackageRespVO> getWalletRechargePackage(@RequestParam("id") Long id) {
        PayWalletRechargePackageDO walletRechargePackage = walletRechargePackageService.getWalletRechargePackage(id);
        return success(PayWalletRechargePackageConvert.INSTANCE.convert(walletRechargePackage));
    }

    /**
     * 获取钱包充值套餐分页列表
     *
     * @param pageVO 钱包充值套餐分页请求
     * @return 钱包充值套餐分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取钱包充值套餐分页列表")
    @PreAuthorize("@ss.hasPermission('pay:wallet-recharge-package:query')")
    public CommonResult<PageResult<WalletRechargePackageRespVO>> getWalletRechargePackagePage(@Valid WalletRechargePackagePageReqVO pageVO) {
        PageResult<PayWalletRechargePackageDO> pageResult = walletRechargePackageService.getWalletRechargePackagePage(pageVO);
        return success(PayWalletRechargePackageConvert.INSTANCE.convertPage(pageResult));
    }
}
