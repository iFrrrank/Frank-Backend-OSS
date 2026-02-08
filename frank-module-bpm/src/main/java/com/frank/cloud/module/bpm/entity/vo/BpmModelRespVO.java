package com.frank.cloud.module.bpm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 流程模型 Response VO")
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class BpmModelRespVO extends BpmModelMetaInfoVO {

    @Schema(description = "流程模型 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private String id;

    @Schema(description = "流程标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "process_frank")
    private String key;

    @Schema(description = "流程名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "Frank")
    private String name;

    @Schema(description = "流程图标", example = "https://www.frank.tech.cn/xxx.png")
    private String icon;

    @Schema(description = "流程分类 Id", example = "1")
    private String category;

    @Schema(description = "流程分类名字", example = "请假")
    private String categoryName;

    @Schema(description = "表单名字", example = "请假表单")
    private String formName;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "可发起的用户数组")
    private List<BpmUserSimpleBaseVO> startUsers;

    @Schema(description = "可发起的部门数组")
    private List<BpmDeptSimpleBaseVO> startDepts;

    @Schema(description = "BPMN XML")
    private String bpmnXml;

    @Schema(description = "仿钉钉流程设计模型对象")
    private BpmSimpleModelNodeVO simpleModel;

    /**
     * 最新部署的流程定义
     */
    private BpmProcessDefinitionRespVO processDefinition;
}
