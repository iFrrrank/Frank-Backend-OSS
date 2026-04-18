package com.frank.cloud.module.api;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.dto.PayWalletAddBalanceReqDTO;
import com.frank.cloud.module.api.dto.PayWalletRespDTO;
import com.frank.cloud.module.constants.RpcConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.validation.Valid;

@FeignClient(name = RpcConstants.PAY_SERVER_NAME, contextId = "PayWalletApi")
@Tag(name = "RPC 服务 - 钱包")
public interface PayWalletApi {

    String PREFIX = RpcConstants.PAY_SERVER_PREFIX + "/wallet";

    @PostMapping(PREFIX + "/add-balance")
    @Operation(summary = "添加钱包余额")
    CommonResult<Boolean> addWalletBalance(@Valid @RequestBody PayWalletAddBalanceReqDTO reqDTO);

    @GetMapping(PREFIX + "/get-or-create")
    @Operation(summary = "获取钱包信息")
    @Parameters({
            @Parameter(name = "userId", description = "用户 Id", required = true, example = "1024"),
            @Parameter(name = "userType", description = "用户类型", required = true, example = "1")
    })
    CommonResult<PayWalletRespDTO> getOrCreateWallet(@RequestParam("userId") Long userId, @RequestParam("userType") Integer userType);
}
