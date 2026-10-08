package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.Digits;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Schema(description = "管理后台 - HRM 薪资项值 VO")
@Data
@Accessors(chain = true)
public class HrmSalaryOptionValueVO {

    @Schema(description = "编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "10101")
    @NotNull(message = "薪资项编码不能为空")
    private Integer code;

    @Schema(description = "薪资选项值名称")
    private String name;

    @Schema(description = "值", requiredMode = Schema.RequiredMode.REQUIRED, example = "10000.00")
    @NotNull(message = "薪资项值不能为空")
    @Digits(integer = 10, fraction = 2, message = "薪资项值最多 10 位整数和 2 位小数")
    private BigDecimal value;
}
