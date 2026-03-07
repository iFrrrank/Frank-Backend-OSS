package com.frank.cloud.module.system.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

@Schema(description = "管理后台 - 部门列表 Request VO")
@Data
@Accessors(chain = true)
public class SystemDeptListReqVO {

    @Schema(description = "部门名称，模糊匹配", example = "法务部")
    private String name;

    @Schema(description = "展示状态，参见 CommonStatusEnum 枚举类", example = "1")
    private Integer status;
}
