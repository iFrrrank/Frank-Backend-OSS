package com.frank.cloud.module.bpm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Set;

@Schema(description = "管理后台 - 用户组创建/修改 Request VO")
@Data
public class BpmUserGroupSaveReqVO {

    @Schema(description = "用户组 Id", example = "1024")
    private Long id;

    @Schema(description = "用户组组名", requiredMode = Schema.RequiredMode.REQUIRED, example = "Frank")
    @NotNull(message = "用户组组名不能为空")
    private String name;

    @Schema(description = "描述", example = "这是一个描述")
    private String description;

    @Schema(description = "成员 Id 数组", requiredMode = Schema.RequiredMode.REQUIRED, example = "1,2,3")
    @NotNull(message = "成员 Id 数组不能为空")
    private Set<Long> userIds;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态不能为空")
    private Integer status;
}
