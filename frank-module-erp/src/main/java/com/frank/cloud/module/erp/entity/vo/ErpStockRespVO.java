package com.frank.cloud.module.erp.entity.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Schema(description = "管理后台 - ERP 库存 Response VO")
@Data
@Accessors(chain = true)
@ExcelIgnoreUnannotated
public class ErpStockRespVO {

    @Schema(description = "库存 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("库存 Id")
    private Long id;

    @Schema(description = "产品 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
    private Long productId;

    @Schema(description = "仓库 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4096")
    private Long warehouseId;

    @Schema(description = "库存数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("库存数量")
    private BigDecimal count;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "苹果")
    @ExcelProperty("产品名称")
    private String productName;

    @Schema(description = "产品分类", requiredMode = Schema.RequiredMode.REQUIRED, example = "水果")
    @ExcelProperty("产品分类")
    private String categoryName;

    @Schema(description = "单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "个")
    @ExcelProperty("单位")
    private String unitName;

    @Schema(description = "仓库名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "北京仓库")
    @ExcelProperty("仓库名称")
    private String warehouseName;
}
