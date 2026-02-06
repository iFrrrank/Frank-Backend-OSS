package com.frank.cloud.module.erp.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - ERP 采购退货新增/修改 Request VO")
@Data
@Accessors(chain = true)
public class ErpPurchaseReturnSaveReqVO {

    @Schema(description = "采购退货 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "结算账户 Id", example = "2048")
    private Long accountId;

    @Schema(description = "退货时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "退货时间不能为空")
    private LocalDateTime returnTime;

    @Schema(description = "采购订单 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4096")
    @NotNull(message = "采购订单 Id 不能为空")
    private Long orderId;

    @Schema(description = "优惠率，百分比", requiredMode = Schema.RequiredMode.REQUIRED, example = "99.88")
    private BigDecimal discountPercent;

    @Schema(description = "其它金额，单位：元", example = "7127")
    private BigDecimal otherPrice;

    @Schema(description = "附件地址", example = "https://www.frank.tech.cn")
    private String fileUrl;

    @Schema(description = "备注", example = "这是一个备注")
    private String remark;

    @Schema(description = "退货清单列表")
    private List<Item> items;

    @Data
    @Accessors(chain = true)
    public static class Item {

        @Schema(description = "退货项 Id", example = "1024")
        private Long id;

        @Schema(description = "采购订单项 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
        @NotNull(message = "采购订单项 Id 不能为空")
        private Long orderItemId;

        @Schema(description = "仓库 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4096")
        @NotNull(message = "仓库 Id 不能为空")
        private Long warehouseId;

        @Schema(description = "产品 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
        @NotNull(message = "产品 Id 不能为空")
        private Long productId;

        @Schema(description = "产品单位单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
        @NotNull(message = "产品单位单位不能为空")
        private Long productUnitId;

        @Schema(description = "产品单价", example = "100.00")
        private BigDecimal productPrice;

        @Schema(description = "产品数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "100.00")
        @NotNull(message = "产品数量不能为空")
        private BigDecimal count;

        @Schema(description = "税率，百分比", example = "99.88")
        private BigDecimal taxPercent;

        @Schema(description = "备注", example = "这是一个备注")
        private String remark;
    }
}
