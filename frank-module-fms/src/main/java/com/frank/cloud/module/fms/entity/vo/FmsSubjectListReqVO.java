package com.frank.cloud.module.fms.entity.vo;

import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.FmsSubjectTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - FMS 科目列表 Request VO")
@Data
@Accessors(chain = true)
public class FmsSubjectListReqVO {

    @Schema(description = "账套 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "账套 Id 不能为空")
    private Long accountSetId;

    @Schema(description = "科目类型", example = "1")
    @InEnum(FmsSubjectTypeEnum.class)
    private Integer type;
}
