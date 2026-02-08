package com.frank.cloud.module.bpm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - BPM 流程分类 Response VO")
@Data
@Accessors(chain = true)
public class BpmCategoryRespVO {

    @Schema(description = "流程分类 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "流程分类名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "Frank")
    private String name;

    @Schema(description = "分类标志", requiredMode = Schema.RequiredMode.REQUIRED, example = "OA")
    private String code;

    @Schema(description = "分类描述", requiredMode = Schema.RequiredMode.REQUIRED, example = "请假")
    private String description;

    @Schema(description = "分类状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer status;

    @Schema(description = "分类排序", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer sort;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
