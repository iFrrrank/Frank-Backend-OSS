package com.frank.cloud.module.crm.entity.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - CRM 回款计划 Response VO")
@Data
@Accessors(chain = true)
@ExcelIgnoreUnannotated
public class CrmReceivablePlanRespVO {

    @Schema(description = "回款计划 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("回款计划 Id")
    private Long id;

    @Schema(description = "期数", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("期数")
    private Integer period;

    @Schema(description = "客户 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("客户 Id")
    private Long customerId;

    @Schema(description = "客户名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "Frank")
    @ExcelProperty("客户名字")
    private String customerName;

    @Schema(description = "合同 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("合同 Id")
    private Long contractId;

    @Schema(description = "合同 Id", example = "Q110")
    @ExcelProperty("合同 Id")
    private String contractNo;

    @Schema(description = "负责人 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("负责人 Id")
    private Long ownerUserId;

    @Schema(description = "负责人", example = "test")
    @ExcelProperty("负责人")
    private String ownerUserName;

    @Schema(description = "计划回款日期", requiredMode = Schema.RequiredMode.REQUIRED, example = "2024-02-02")
    @ExcelProperty("计划回款日期")
    private LocalDateTime returnTime;

    @Schema(description = "计划回款方式", example = "1")
    @ExcelProperty("计划回款方式")
    private Integer returnType;

    @Schema(description = "计划回款金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "9000")
    @ExcelProperty("计划回款金额")
    private BigDecimal price;

    @Schema(description = "回款 Id", example = "1024")
    @ExcelProperty("回款 Id")
    private Long receivableId;

    @Schema(description = "回款信息")
    @ExcelProperty("回款信息")
    private CrmReceivableRespVO receivable;

    @Schema(description = "提前几天提醒", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("提前几天提醒")
    private Integer remindDays;

    @Schema(description = "提醒日期", requiredMode = Schema.RequiredMode.REQUIRED, example = "2024-02-02")
    @ExcelProperty("提醒日期")
    private LocalDateTime remindTime;

    @Schema(description = "备注", example = "这是一个备注")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "创建人", example = "1024")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "创建人名字", example = "Frank")
    @ExcelProperty("创建人名字")
    private String creatorName;
}
