package com.frank.cloud.module.member.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 用户分组 Response VO")
@Data
@ToString(callSuper = true)
public class MemberGroupSimpleRespVO {

    @Schema(description = "用户分组 Id", example = "1024")
    private Long id;

    @Schema(description = "等级名称", example = "白银级")
    private String name;
}
