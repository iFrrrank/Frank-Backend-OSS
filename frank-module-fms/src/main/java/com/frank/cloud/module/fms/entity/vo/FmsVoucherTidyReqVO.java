package com.frank.cloud.module.fms.entity.vo;

import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.FmsVoucherTidyTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

@Schema(description = "管理后台 - FMS 凭证整理 Request VO")
@Data
@Accessors(chain = true)
public class FmsVoucherTidyReqVO {

    @Schema(description = "账套 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "账套不能为空")
    private Long accountSetId;

    @Schema(description = "整理月份", requiredMode = Schema.RequiredMode.REQUIRED, example = "2026-08")
    @NotBlank(message = "整理月份不能为空")
    @Pattern(regexp = "\\d{4}-(0[1-9]|1[0-2])", message = "整理月份格式必须为 yyyy-MM")
    private String month;

    @Schema(description = "凭证字编号，为空时整理全部凭证字", example = "11")
    private Long voucherWordId;

    @Schema(description = "起始编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "起始编号不能为空")
    @Min(value = 1, message = "起始编号必须大于 0")
    private Integer startNumber;

    @Schema(description = "整理方式", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "整理方式不能为空")
    @InEnum(FmsVoucherTidyTypeEnum.class)
    private Integer type;
}
