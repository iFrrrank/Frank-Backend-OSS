package com.frank.cloud.module.api;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.constants.RpcConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = RpcConstants.PROMOTION_SERVER_NAME, contextId = "BargainActivityApi")
@Tag(name = "RPC 服务 - 砍价活动")
public interface BargainActivityApi {

    String PREFIX = RpcConstants.PROMOTION_SERVER_PREFIX + "/bargain-activity";

    @PutMapping(PREFIX + "/update-stock")
    @Operation(summary = "更新砍价活动库存")
    @Parameters({
            @Parameter(name = "id", description = "砍价活动 Id", required = true, example = "1024"),
            @Parameter(name = "count", description = "购买数量", required = true, example = "10"),
    })
    CommonResult<Boolean> updateBargainActivityStock(@RequestParam("id") Long id, @RequestParam("count") Integer count);
}
