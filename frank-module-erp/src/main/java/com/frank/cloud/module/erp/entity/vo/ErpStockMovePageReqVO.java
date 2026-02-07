package com.frank.cloud.module.erp.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.ErpAuditStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.frank.cloud.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 库存调拨单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpStockMovePageReqVO extends PageParam {

    @Schema(description = "调拨单号", example = "S123")
    private String no;

    @Schema(description = "调拨时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] moveTime;

    @Schema(description = "状态", example = "10")
    @InEnum(ErpAuditStatusEnum.class)
    private Integer status;

    @Schema(description = "备注", example = "这是一个备注")
    private String remark;

    @Schema(description = "创建者")
    private String creator;

    @Schema(description = "产品 Id", example = "1")
    private Long productId;

    @Schema(description = "调出仓库 Id", example = "1")
    private Long fromWarehouseId;
}
