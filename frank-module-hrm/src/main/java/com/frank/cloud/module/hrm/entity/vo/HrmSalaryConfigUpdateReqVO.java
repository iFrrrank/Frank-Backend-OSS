package com.frank.cloud.module.hrm.entity.vo;

import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.HrmSalarySocialSecurityMonthTypeEnum;
import com.frank.cloud.module.hrm.framework.operatelog.core.HrmSalarySocialSecurityMonthTypeParseFunction;
import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - HRM 计薪配置更新 Request VO")
@Data
@Accessors(chain = true)
public class HrmSalaryConfigUpdateReqVO {

    @Schema(description = "社保对应月份类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "社保对应月份类型不能为空")
    @InEnum(value = HrmSalarySocialSecurityMonthTypeEnum.class, message = "社保对应月份类型必须是 {value}")
    @DiffLogField(name = "社保对应月份", function = HrmSalarySocialSecurityMonthTypeParseFunction.NAME)
    private Integer socialSecurityMonthType;
}
