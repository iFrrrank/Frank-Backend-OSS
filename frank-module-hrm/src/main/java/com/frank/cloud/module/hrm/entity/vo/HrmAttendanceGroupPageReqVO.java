package com.frank.cloud.module.hrm.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

@Schema(description = "管理后台 - HRM 考勤组分页 Request VO")
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class HrmAttendanceGroupPageReqVO extends PageParam {

    @Schema(description = "考勤组名称", example = "默认考勤组")
    private String name;

    @Schema(description = "是否默认考勤组", example = "true")
    private Boolean defaultStatus;
}
