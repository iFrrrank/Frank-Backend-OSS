package com.frank.cloud.module.member.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 会员等级 Response VO")
@Data
@ToString(callSuper = true)
public class MemberLevelSimpleRespVO {

    @Schema(description = "会员等级 Id", example = "1024")
    private Long id;

    @Schema(description = "等级名称", example = "白银级")
    private String name;

    @Schema(description = "等级图标", example = "https://www.frank.tech.cn/xxx.png")
    private String icon;
}
