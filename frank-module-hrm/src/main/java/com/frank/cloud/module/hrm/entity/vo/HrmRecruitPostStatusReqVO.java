package com.frank.cloud.module.hrm.entity.vo;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.HrmRecruitPostStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.AssertTrue;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Schema(description = "管理后台 - HRM 招聘职位状态修改 Request VO")
@Data
@Accessors(chain = true)
public class HrmRecruitPostStatusReqVO {

    @Schema(description = "招聘职位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "招聘职位编号不能为空")
    private Long id;

    @Schema(description = "职位状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @NotNull(message = "职位状态不能为空")
    @InEnum(value = HrmRecruitPostStatusEnum.class, message = "职位状态必须是 {value}")
    private Integer status;

    @Schema(description = "停止原因", example = "岗位暂停")
    @Size(max = 255, message = "停止原因不能超过 255 个字符")
    private String stopReason;

    @AssertTrue(message = "停止招聘时，停止原因不能为空")
    @JsonIgnore
    public boolean isStopReasonValid() {
        return ObjUtil.notEqual(HrmRecruitPostStatusEnum.STOPPED.getStatus(), status) || StrUtil.isNotBlank(stopReason);
    }
}
