package com.frank.cloud.module.crm.entity.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - CRM 合同 Response VO")
@Data
@ExcelIgnoreUnannotated
@Accessors(chain = true)
public class CrmContractRespVO {

    @Schema(description = "合同 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("合同 Id")
    private Long id;

    @Schema(description = "合同名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "Frank")
    @ExcelProperty("合同名称")
    private String name;

    @Schema(description = "合同 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2046")
    @ExcelProperty("合同 Id")
    private String no;

    @Schema(description = "客户 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4096")
    @ExcelProperty("客户 Id")
    private Long customerId;

    @Schema(description = "客户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "Frank")
    @ExcelProperty("客户名称")
    private String customerName;

    @Schema(description = "商机 Id", example = "1024")
    @ExcelProperty("商机 Id")
    private Long businessId;

    @Schema(description = "商机名称", example = "Frank")
    @ExcelProperty("商机名称")
    private String businessName;

    @Schema(description = "最后跟进时间")
    @ExcelProperty("最后跟进时间")
    private LocalDateTime contactLastTime;

    @Schema(description = "负责人的用户 Id", example = "1024")
    @ExcelProperty("负责人的用户 Id")
    private Long ownerUserId;

    @Schema(description = "负责人名字", example = "2048")
    @ExcelProperty("负责人名字")
    private String ownerUserName;

    @Schema(description = "负责人部门")
    @ExcelProperty("负责人部门")
    private String ownerUserDeptName;

    @Schema(description = "工作流 Id", example = "1024")
    @ExcelProperty("工作流 Id")
    private String processInstanceId;

    @Schema(description = "审批状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @ExcelProperty("审批状态")
    private Integer auditStatus;

    @Schema(description = "下单日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("下单日期")
    private LocalDateTime orderDate;

    @Schema(description = "开始时间")
    @ExcelProperty("开始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @ExcelProperty("结束时间")
    private LocalDateTime endTime;

    @Schema(description = "产品总金额", example = "19510")
    @ExcelProperty("产品总金额")
    private BigDecimal totalProductPrice;

    @Schema(description = "整单折扣")
    @ExcelProperty("整单折扣")
    private BigDecimal discountPercent;

    @Schema(description = "合同金额", example = "5617")
    @ExcelProperty("合同金额")
    private BigDecimal totalPrice;

    @Schema(description = "已回款金额", example = "5617")
    @ExcelProperty("已回款金额")
    private BigDecimal totalReceivablePrice;

    @Schema(description = "客户签约人 Id", example = "18546")
    private Long signContactId;

    @Schema(description = "客户签约人", example = "Frank")
    @ExcelProperty("客户签约人")
    private String signContactName;

    @Schema(description = "公司签约人 Id", example = "1024")
    private Long signUserId;

    @Schema(description = "公司签约人", example = "Frank")
    @ExcelProperty("公司签约人")
    private String signUserName;

    @Schema(description = "备注", example = "这是一个备注")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "创建人", example = "1024")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "创建人名字", example = "test")
    @ExcelProperty("创建人名字")
    private String creatorName;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "产品列表")
    private List<Product> products;

    @Schema(description = "产品列表")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Accessors(chain = true)
    public static class Product {

        @Schema(description = "Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
        private Long id;

        @Schema(description = "产品 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
        private Long productId;

        @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "Frank")
        private String productName;

        @Schema(description = "产品条码", requiredMode = Schema.RequiredMode.REQUIRED, example = "20529")
        private String productNo;

        @Schema(description = "产品单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "Frank")
        private Integer productUnit;

        @Schema(description = "产品单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "123.00")
        private BigDecimal productPrice;

        @Schema(description = "合同价格", requiredMode = Schema.RequiredMode.REQUIRED, example = "123.00")
        private BigDecimal contractPrice;

        @Schema(description = "产品数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "8911")
        private BigDecimal count;

        @Schema(description = "总计价格", requiredMode = Schema.RequiredMode.REQUIRED, example = "123.00")
        private BigDecimal totalPrice;
    }
}
