package com.frank.cloud.module.api;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.dto.ProductSkuRespDTO;
import com.frank.cloud.module.api.dto.ProductSkuUpdateStockReqDTO;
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
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

@FeignClient(name = RpcConstants.PRODUCT_SERVER_NAME, contextId = "ProductSkuApi")
@Tag(name = "RPC 服务 - 商品 SKU")
public interface ProductSkuApi {

    String PREFIX = RpcConstants.PRODUCT_SERVER_PREFIX + "/sku";

    @GetMapping(PREFIX + "/get")
    @Operation(summary = "查询商品 SKU 信息")
    @Parameter(name = "id", description = "商品 SKU Id", required = true, example = "1024")
    CommonResult<ProductSkuRespDTO> getSku(@RequestParam("id") Long id);

    @GetMapping(PREFIX + "/list")
    @Operation(summary = "批量查询商品 SKU 信息")
    @Parameter(name = "ids", description = "商品 SKU Ids", required = true, example = "1024,2048")
    CommonResult<List<ProductSkuRespDTO>> getSkuList(@RequestParam("ids") Collection<Long> ids);

    /**
     * 批量查询商品 SKU 信息
     *
     * @param ids 商品 SKU Ids
     * @return SKU MAP
     */
    default Map<Long, ProductSkuRespDTO> getSkuMap(Collection<Long> ids) {
        return convertMap(getSkuList(ids).getCheckedData(), ProductSkuRespDTO::getId);
    }

    @GetMapping(PREFIX + "/list-by-spu-id")
    @Operation(summary = "批量查询商品 SKU 信息")
    @Parameter(name = "spuIds", description = "商品 SKU Ids", required = true, example = "1024,2048")
    CommonResult<List<ProductSkuRespDTO>> getSkuListBySpuId(@RequestParam("spuIds") Collection<Long> spuIds);

    @PostMapping(PREFIX + "/update-stock")
    @Operation(summary = "更新 SKU 库存（增加 or 减少）")
    CommonResult<Boolean> updateSkuStock(@RequestBody @Valid ProductSkuUpdateStockReqDTO updateStockReqDTO);
}
