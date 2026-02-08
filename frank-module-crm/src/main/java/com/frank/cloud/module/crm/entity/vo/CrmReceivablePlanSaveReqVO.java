package com.frank.cloud.module.crm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - CRM 回款计划新增/修改 Request VO")
@Data
@Accessors(chain = true)
public class CrmReceivablePlanSaveReqVO {

    @Schema(description = "回款计划 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private Long id;

    // 该字段不通过前端传递，而是 contractId 查询出来设置进去
    @Schema(description = "客户 Id", hidden = true, example = "2")
    private Long customerId;

    @Schema(description = "合同 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "合同 Id 不能为空")
    private Long contractId;

    @Schema(description = "负责人 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "负责人 Id 不能为空")
    private Long ownerUserId;

    @Schema(description = "计划回款日期", requiredMode = Schema.RequiredMode.REQUIRED, example = "2024-02-02")
    @NotNull(message = "计划回款日期不能为空")
    private LocalDateTime returnTime;

    @Schema(description = "回款方式", example = "1")
    private Integer returnType;

    @Schema(description = "计划回款金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "9000")
    @NotNull(message = "计划回款金额不能为空")
    private BigDecimal price;

    @Schema(description = "提前几天提醒", example = "1")
    private Integer remindDays;

    @Schema(description = "备注", example = "这是一个备注")
    private String remark;
}
