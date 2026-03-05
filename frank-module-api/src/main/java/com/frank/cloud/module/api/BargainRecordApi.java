package com.frank.cloud.module.api;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.dto.BargainValidateJoinRespDTO;
import com.frank.cloud.module.constants.RpcConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = RpcConstants.PROMOTION_SERVER_NAME, contextId = "BargainRecordApi")
@Tag(name = "RPC 服务 - 砍价记录")
public interface BargainRecordApi {

    String PREFIX = RpcConstants.PROMOTION_SERVER_PREFIX + "/bargain-record";

    @GetMapping(PREFIX + "/validate-join")
    @Operation(summary = "【下单前】校验是否参与砍价活动") // 如果校验失败，则抛出业务异常
    @Parameters({
            @Parameter(name = "userId", description = "用户 Id", required = true, example = "1024"),
            @Parameter(name = "bargainRecordId", description = "砍价记录 Id", required = true, example = "2048"),
            @Parameter(name = "skuId", description = "商品 SKU Id", required = true, example = "4096"),
    })
    CommonResult<BargainValidateJoinRespDTO> validateJoinBargain(@RequestParam("userId") Long userId, @RequestParam("bargainRecordId") Long bargainRecordId, @RequestParam("skuId") Long skuId);

    @PutMapping(PREFIX + "/update-order-id")
    @Operation(summary = "更新砍价记录的订单编号") // 在砍价成功后，用户发起订单后，会记录该订单编号
    @Parameters({
            @Parameter(name = "id", description = "砍价记录 Id", required = true, example = "1024"),
            @Parameter(name = "orderId", description = "订单编号", required = true, example = "2048"),
    })
    CommonResult<Boolean> updateBargainRecordOrderId(@RequestParam("id") Long id, @RequestParam("oderId") Long orderId);
}
