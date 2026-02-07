package com.frank.cloud.module.erp.entity.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - ERP 销售退货 Response VO")
@Data
@Accessors(chain = true)
@ExcelIgnoreUnannotated
public class ErpSaleReturnRespVO {

    @Schema(description = "销售退货 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("销售退货 Id")
    private Long id;

    @Schema(description = "退货单 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "XS001")
    @ExcelProperty("退货单 Id")
    private String no;

    @Schema(description = "退货状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("退货状态")
    private Integer status;

    @Schema(description = "客户 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
    private Long customerId;

    @Schema(description = "客户名称", example = "Frank")
    @ExcelProperty("客户名称")
    private String customerName;

    @Schema(description = "结算账户 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4096")
    @ExcelProperty("结算账户 Id")
    private Long accountId;

    @Schema(description = "退货员 Id", example = "1888")
    private Long saleUserId;

    @Schema(description = "退货时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("退货时间")
    private LocalDateTime returnTime;

    @Schema(description = "销售订单 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "17386")
    private Long orderId;

    @Schema(description = "销售订单号", requiredMode = Schema.RequiredMode.REQUIRED, example = "XS001")
    private String orderNo;

    @Schema(description = "合计数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "15663")
    @ExcelProperty("合计数量")
    private BigDecimal totalCount;

    @Schema(description = "最终合计价格", requiredMode = Schema.RequiredMode.REQUIRED, example = "24906")
    @ExcelProperty("最终合计价格")
    private BigDecimal totalPrice;

    @Schema(description = "已退款金额，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "7127")
    private BigDecimal refundPrice;

    @Schema(description = "合计产品价格，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "7127")
    private BigDecimal totalProductPrice;

    @Schema(description = "合计税额，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "7127")
    private BigDecimal totalTaxPrice;

    @Schema(description = "优惠率，百分比", requiredMode = Schema.RequiredMode.REQUIRED, example = "99.88")
    private BigDecimal discountPercent;

    @Schema(description = "优惠金额，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "7127")
    private BigDecimal discountPrice;

    @Schema(description = "其它金额，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "7127")
    private BigDecimal otherPrice;

    @Schema(description = "附件地址", example = "https://frank.tech.cn")
    @ExcelProperty("附件地址")
    private String fileUrl;

    @Schema(description = "备注", example = "这是一个备注")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建人", example = "Frank")
    private String creator;

    @Schema(description = "创建人名称", example = "Steven")
    private String creatorName;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "退货项列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<Item> items;

    @Schema(description = "产品信息", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("产品信息")
    private String productNames;

    @Data
    @Accessors(chain = true)
    public static class Item {

        @Schema(description = "退货项 Id", example = "1024")
        private Long id;

        @Schema(description = "销售订单项 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
        private Long orderItemId;

        @Schema(description = "仓库 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4096")
        private Long warehouseId;

        @Schema(description = "产品 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
        private Long productId;

        @Schema(description = "产品单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "2048")
        private Long productUnitId;

        @Schema(description = "产品单价", example = "100.00")
        private BigDecimal productPrice;

        @Schema(description = "产品数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "100.00")
        @NotNull(message = "产品数量不能为空")
        private BigDecimal count;

        @Schema(description = "税率，百分比", example = "99.88")
        private BigDecimal taxPercent;

        @Schema(description = "税额，单位：元", example = "100.00")
        private BigDecimal taxPrice;

        @Schema(description = "备注", example = "这是一个备注")
        private String remark;

        @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "巧克力")
        private String productName;

        @Schema(description = "产品条码", requiredMode = Schema.RequiredMode.REQUIRED, example = "A9985")
        private String productBarCode;

        @Schema(description = "产品单位名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "盒")
        private String productUnitName;

        // 该字段仅仅在“详情”和“编辑”时使用
        @Schema(description = "库存数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "100.00")
        private BigDecimal stockCount;
    }
}
