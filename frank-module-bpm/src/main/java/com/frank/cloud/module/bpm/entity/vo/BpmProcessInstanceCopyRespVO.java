package com.frank.cloud.module.bpm.entity.vo;

import com.frank.cloud.framework.common.core.KeyValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 流程实例抄送的分页 Item Response VO")
@Data
public class BpmProcessInstanceCopyRespVO {

    @Schema(description = "抄送 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "发起人", requiredMode = Schema.RequiredMode.REQUIRED)
    private BpmUserSimpleBaseVO startUser;

    @Schema(description = "流程实例 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "A233")
    private String processInstanceId;

    @Schema(description = "流程实例名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "测试")
    private String processInstanceName;

    @Schema(description = "流程实例发起时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime processInstanceStartTime;

    @Schema(description = "流程活动 Id", requiredMode = Schema.RequiredMode.REQUIRED)
    private String activityId;

    @Schema(description = "流程活动名字", requiredMode = Schema.RequiredMode.REQUIRED)
    private String activityName;

    @Schema(description = "流程任务 Id")
    private String taskId;

    @Schema(description = "抄送人意见")
    private String reason;

    @Schema(description = "创建人", requiredMode = Schema.RequiredMode.REQUIRED)
    private BpmUserSimpleBaseVO createUser;

    @Schema(description = "抄送时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "流程摘要", example = "[]")
    private List<KeyValue<String, String>> summary;
}
