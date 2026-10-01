package com.frank.cloud.module.hrm.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Schema(description = "管理后台 - HRM 绩效考核模板分页 Request VO")
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class HrmPerformanceAssessmentTemplatePageReqVO extends PageParam {

    @Schema(description = "模板名称，模糊匹配", example = "季度")
    private String name;
}
