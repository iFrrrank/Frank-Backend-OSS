package com.frank.cloud.module.bpm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

@Schema(description = "用户精简信息 VO")
@Data
@Accessors(chain = true)
public class BpmUserSimpleBaseVO {

    @Schema(description = "用户 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "用户昵称", requiredMode = Schema.RequiredMode.REQUIRED, example = "Frank")
    private String nickname;

    @Schema(description = "用户头像", example = "https://www.frank.tech.cn/xxx.png")
    private String avatar;

    @Schema(description = "部门 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long deptId;

    @Schema(description = "部门名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "研发部")
    private String deptName;
}
