package com.frank.cloud.module.bpm.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - 流程定义分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class BpmProcessDefinitionPageReqVO extends PageParam {

    @Schema(description = "流程标识，精准匹配", example = "process1641042089407")
    private String key;
}
