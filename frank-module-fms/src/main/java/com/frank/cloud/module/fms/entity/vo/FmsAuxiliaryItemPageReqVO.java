package com.frank.cloud.module.fms.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;

@Schema(description = "管理后台 - FMS 辅助核算项目分页 Request VO")
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class FmsAuxiliaryItemPageReqVO extends PageParam {

    @Schema(description = "账套 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "账套 Id 不能为空")
    private Long accountSetId;

    @Schema(description = "辅助核算类别 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "辅助核算类别 Id 不能为空")
    private Long auxiliaryTypeId;

    @Schema(description = "关键词，匹配编码或名称", example = "测试")
    private String search;
}
