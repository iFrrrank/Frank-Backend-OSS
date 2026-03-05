package com.frank.cloud.module.api;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.dto.PayRefundCreateReqDTO;
import com.frank.cloud.module.api.dto.PayRefundRespDTO;
import com.frank.cloud.module.constants.RpcConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.validation.Valid;

@FeignClient(name = RpcConstants.PAY_SERVER_NAME, contextId = "PayRefundApi")
@Tag(name = "RPC 服务 - 退款单")
public interface PayRefundApi {

    String PREFIX = RpcConstants.PAY_SERVER_PREFIX + "/refund";

    @PostMapping(PREFIX + "/create")
    @Operation(summary = "创建退款单")
    CommonResult<Long> createRefund(@Valid @RequestBody PayRefundCreateReqDTO reqDTO);

    @GetMapping(PREFIX + "/get")
    @Operation(summary = "获得退款单")
    @Parameter(name = "id", description = "退款单编号", example = "1", required = true)
    CommonResult<PayRefundRespDTO> getRefund(@RequestParam("id") Long id);
}
