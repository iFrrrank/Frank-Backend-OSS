package com.frank.cloud.module.erp.entity.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.frank.cloud.framework.excel.core.annotations.DictFormat;
import com.frank.cloud.framework.excel.core.convert.DictConvert;
import com.frank.cloud.module.constants.DictTypeConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - ERP 产品库存明细 Response VO")
@Data
@Accessors(chain = true)
@ExcelIgnoreUnannotated
public class ErpStockRecordRespVO {

    @Schema(description = "产品库存明细 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("产品库存明细 Id")
    private Long id;

    @Schema(description = "产品 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
    private Long productId;

    @Schema(description = "仓库 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4096")
    private Long warehouseId;

    @Schema(description = "出入库数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "11084")
    @ExcelProperty("出入库数量")
    private BigDecimal count;

    @Schema(description = "总库存量", requiredMode = Schema.RequiredMode.REQUIRED, example = "4307")
    @ExcelProperty("总库存量")
    private BigDecimal totalCount;

    @Schema(description = "业务类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @ExcelProperty(value = "业务类型", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.STOCK_RECORD_BIZ_TYPE)
    private Integer bizType;

    @Schema(description = "业务 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27093")
    @ExcelProperty("业务 Id")
    private Long bizId;

    @Schema(description = "业务项 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23516")
    @ExcelProperty("业务项 Id")
    private Long bizItemId;

    @Schema(description = "业务单号", requiredMode = Schema.RequiredMode.REQUIRED, example = "Z110")
    @ExcelProperty("业务单号")
    private String bizNo;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "创建人", requiredMode = Schema.RequiredMode.REQUIRED, example = "Frank")
    private String creator;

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

    @Schema(description = "创建人", requiredMode = Schema.RequiredMode.REQUIRED, example = "Steven")
    @ExcelProperty("创建人")
    private String creatorName;
}
