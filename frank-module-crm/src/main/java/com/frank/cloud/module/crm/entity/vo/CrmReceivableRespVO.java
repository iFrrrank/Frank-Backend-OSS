package com.frank.cloud.module.crm.entity.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.frank.cloud.framework.excel.core.annotations.DictFormat;
import com.frank.cloud.framework.excel.core.convert.DictConvert;
import com.frank.cloud.module.constants.DictTypeConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - CRM 回款 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CrmReceivableRespVO {

    @Schema(description = "Id", example = "1024")
    @ExcelProperty("Id")
    private Long id;

    @Schema(description = "回款 Id", example = "2048")
    @ExcelProperty("回款 Id")
    private String no;

    @Schema(description = "回款计划 Id", example = "1024")
    @ExcelProperty("回款计划 Id")
    private Long planId;

    @Schema(description = "回款方式", example = "2")
    @ExcelProperty(value = "回款方式", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.CRM_RECEIVABLE_RETURN_TYPE)
    private Integer returnType;

    @Schema(description = "回款金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "9000")
    @ExcelProperty("回款金额")
    private BigDecimal price;

    @Schema(description = "计划回款日期", requiredMode = Schema.RequiredMode.REQUIRED, example = "2024-02-02")
    @ExcelProperty("计划回款日期")
    private LocalDateTime returnTime;

    @Schema(description = "客户 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private Long customerId;

    @Schema(description = "客户名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "test")
    @ExcelProperty("客户名字")
    private String customerName;

    @Schema(description = "合同 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("合同 Id")
    private Long contractId;

    @Schema(description = "合同信息")
    private CrmContractRespVO contract;

    @Schema(description = "负责人的用户 Id", example = "4096")
    private Long ownerUserId;

    @Schema(description = "负责人名字", example = "Frank")
    @ExcelProperty("负责人名字")
    private String ownerUserName;

    @Schema(description = "负责人部门")
    @ExcelProperty("负责人部门")
    private String ownerUserDeptName;

    @Schema(description = "工作流 Id", example = "1043")
    @ExcelProperty("工作流 Id")
    private String processInstanceId;

    @Schema(description = "审批状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @ExcelProperty(value = "审批状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.CRM_AUDIT_STATUS)
    private Integer auditStatus;

    @Schema(description = "工作流 Id", example = "备注")
    @ExcelProperty("工作流 Id")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "创建人", example = "1")
    private String creator;

    @Schema(description = "创建人名字", example = "Frank")
    @ExcelProperty("创建人名字")
    private String creatorName;
}
