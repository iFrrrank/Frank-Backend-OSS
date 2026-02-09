package com.frank.cloud.module.product.entity;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

@Schema(description = "管理后台 - 商品浏览记录 Response VO")
@Data
@Accessors(chain = true)
@ExcelIgnoreUnannotated
public class ProductBrowseHistoryRespVO {

    @Schema(description = "Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "商品 SPU Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long spuId;

    @Schema(description = "商品 SPU 名称", example = "黑色，2XL")
    private String spuName;

    @Schema(description = "商品封面图", example = "https://www.frank.tech.cn/xxx.png")
    private String picUrl;

    @Schema(description = "商品单价", example = "100")
    private Integer price;

    @Schema(description = "商品销量", example = "100")
    private Integer salesCount;

    @Schema(description = "库存", example = "999")
    private Integer stock;
}
