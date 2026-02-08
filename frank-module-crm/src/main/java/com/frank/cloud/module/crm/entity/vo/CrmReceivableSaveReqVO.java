package com.frank.cloud.module.crm.entity.vo;

import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.crm.framework.operatelog.core.CrmContractParseFunction;
import com.frank.cloud.module.crm.framework.operatelog.core.CrmCustomerParseFunction;
import com.frank.cloud.module.crm.framework.operatelog.core.CrmReceivablePlanParseFunction;
import com.frank.cloud.module.crm.framework.operatelog.core.CrmReceivableReturnTypeParseFunction;
import com.frank.cloud.module.crm.framework.operatelog.core.SysAdminUserParseFunction;
import com.frank.cloud.module.enums.CrmReceivableReturnTypeEnum;
import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - CRM 回款新增/修改 Request VO")
@Data
@Accessors(chain = true)
public class CrmReceivableSaveReqVO {

    @Schema(description = "回款 Id", example = "1024")
    private Long id;

    @Schema(description = "负责人 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @DiffLogField(name = "负责人", function = SysAdminUserParseFunction.NAME)
    @NotNull(message = "负责人 Id 不能为空")
    private Long ownerUserId;

    // 该字段不通过前端传递，而是 contractId 查询出来设置进去
    @Schema(description = "客户 Id", example = "2")
    @DiffLogField(name = "客户", function = CrmCustomerParseFunction.NAME)
    private Long customerId;

    @Schema(description = "合同 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @DiffLogField(name = "合同", function = CrmContractParseFunction.NAME)
    @NotNull(message = "合同 Id 不能为空")
    private Long contractId;

    @Schema(description = "回款计划 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @DiffLogField(name = "合同", function = CrmReceivablePlanParseFunction.NAME)
    private Long planId;

    @Schema(description = "回款方式", example = "2")
    @DiffLogField(name = "回款方式", function = CrmReceivableReturnTypeParseFunction.NAME)
    @InEnum(CrmReceivableReturnTypeEnum.class)
    private Integer returnType;

    @Schema(description = "回款金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "9000")
    @DiffLogField(name = "回款金额")
    @NotNull(message = "回款金额不能为空")
    private BigDecimal price;

    @Schema(description = "回款日期", requiredMode = Schema.RequiredMode.REQUIRED, example = "2024-02-02")
    @NotNull(message = "回款日期不能为空")
    @DiffLogField(name = "回款日期")
    private LocalDateTime returnTime;

    @Schema(description = "备注", example = "备注")
    @DiffLogField(name = "备注")
    private String remark;
}
