package com.frank.cloud.module.api;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.constants.RpcConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;

@FeignClient(name = RpcConstants.PRODUCT_SERVER_NAME, contextId = "ProductCategoryApi")
@Tag(name = "RPC 服务 - 商品分类")
public interface ProductCategoryApi {

    String PREFIX = RpcConstants.PRODUCT_SERVER_PREFIX + "/category";

    @GetMapping(PREFIX + "/valid")
    @Operation(summary = "校验商品分类是否合法")
    @Parameter(name = "ids", description = "商品分类 Ids", example = "1,2", required = true)
    CommonResult<Boolean> validateCategoryList(@RequestParam("ids") Collection<Long> ids);
}
