package com.frank.cloud.module.api;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.dto.ProductSpuRespDTO;
import com.frank.cloud.module.constants.RpcConstants;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

@FeignClient(name = RpcConstants.PRODUCT_SERVER_NAME, contextId = "ProductSpuApi")
@Tag(name = "RPC 服务 - 商品 SPU")
public interface ProductSpuApi {

    String PREFIX = RpcConstants.PRODUCT_SERVER_PREFIX + "/spu";

    @GetMapping(PREFIX + "/list")
    @Schema(description = "批量查询商品 SPU 数组")
    @Parameter(name = "ids", description = "商品 SPU Ids", required = true, example = "1,3,5")
    CommonResult<List<ProductSpuRespDTO>> getSpuList(@RequestParam("ids") Collection<Long> ids);

    /**
     * 批量查询商品 SPU 数组
     *
     * @param ids 商品 SPU Ids
     * @return 商品 SPU 数组
     */
    default Map<Long, ProductSpuRespDTO> getSpuMap(Collection<Long> ids) {
        return convertMap(getSpuList(ids).getCheckedData(), ProductSpuRespDTO::getId);
    }

    @GetMapping(PREFIX + "/valid")
    @Schema(description = "批量查询商品 SPU 数组，并且校验 SPU 是否有效")
    @Parameter(name = "ids", description = "商品 SPU Ids", required = true, example = "1,3,5")
    CommonResult<List<ProductSpuRespDTO>> validateSpuList(@RequestParam("ids") Collection<Long> ids);

    @GetMapping(PREFIX + "/get")
    @Schema(description = "获取商品 SPU")
    @Parameter(name = "id", description = "SPU Id", required = true, example = "1")
    CommonResult<ProductSpuRespDTO> getSpu(@RequestParam("id") Long id);
}
