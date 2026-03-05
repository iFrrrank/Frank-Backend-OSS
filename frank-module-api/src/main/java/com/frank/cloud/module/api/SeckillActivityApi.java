package com.frank.cloud.module.api;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.dto.SeckillValidateJoinRespDTO;
import com.frank.cloud.module.constants.RpcConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = RpcConstants.PROMOTION_SERVER_NAME, contextId = "SeckillActivityApi")
@Tag(name = "RPC 服务 - 秒杀活动")
public interface SeckillActivityApi {

    String PREFIX = RpcConstants.PROMOTION_SERVER_PREFIX + "/discount-activity";

    @PutMapping(PREFIX + "/update-stock-decr")
    @Operation(summary = "更新秒杀库存（减少）")
    @Parameters({
            @Parameter(name = "id", description = "活动 Id", required = true, example = "1"),
            @Parameter(name = "skuId", description = "商品 SKU Id", required = true, example = "2"),
            @Parameter(name = "count", description = "数量", required = true, example = "3"),
    })
    CommonResult<Boolean> updateSeckillStockDecr(@RequestParam("id") Long id, @RequestParam("skuId") Long skuId, @RequestParam("count") Integer count);

    @PutMapping(PREFIX + "/update-stock-incr")
    @Operation(summary = "更新秒杀库存（增加）")
    @Parameters({
            @Parameter(name = "id", description = "活动 Id", required = true, example = "1"),
            @Parameter(name = "skuId", description = "商品 SKU Id", required = true, example = "2"),
            @Parameter(name = "count", description = "数量", required = true, example = "3"),
    })
    CommonResult<Boolean> updateSeckillStockIncr(@RequestParam("id") Long id, @RequestParam("skuId") Long skuId, @RequestParam("count") Integer count);

    @GetMapping(PREFIX + "/validate-join")
    @Operation(summary = "【下单前】校验是否参与秒杀活动") // 如果校验失败，则抛出业务异常
    @Parameters({
            @Parameter(name = "activityId", description = "活动 Id", required = true, example = "1"),
            @Parameter(name = "skuId", description = "商品 SKU Id", required = true, example = "2"),
            @Parameter(name = "count", description = "数量", required = true, example = "3"),
    })
    CommonResult<SeckillValidateJoinRespDTO> validateJoinSeckill(@RequestParam("activityId") Long activityId, @RequestParam("skuId") Long skuId, @RequestParam("count") Integer count);
}
