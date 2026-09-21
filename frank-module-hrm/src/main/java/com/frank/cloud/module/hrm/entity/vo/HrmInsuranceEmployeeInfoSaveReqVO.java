package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 员工参保信息保存 Request VO")
@Data
@Accessors(chain = true)
public class HrmInsuranceEmployeeInfoSaveReqVO {

    @Schema(description = "员工参保信息 Id", example = "1024")
    private Long id;

    @Schema(description = "员工 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "员工不能为空")
    private Long employeeId;

    @Schema(description = "是否本地首次缴纳社保", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "是否本地首次缴纳社保不能为空")
    private Boolean firstSocialSecurity;

    @Schema(description = "是否本地首次缴纳公积金", requiredMode = Schema.RequiredMode.REQUIRED, example = "false")
    @NotNull(message = "是否本地首次缴纳公积金不能为空")
    private Boolean firstAccumulationFund;

    @Schema(description = "社保账号", example = "SB20260001")
    @Size(max = 64, message = "社保账号不能超过 64 个字符")
    private String socialSecurityNumber;

    @Schema(description = "公积金账号", example = "GJJ20260001")
    @Size(max = 64, message = "公积金账号不能超过 64 个字符")
    private String accumulationFundNumber;

    @Schema(description = "社保起缴月份")
    private LocalDateTime socialSecurityStartMonth;

    @Schema(description = "社保方案 Id", example = "1024")
    private Long schemeId;
}
