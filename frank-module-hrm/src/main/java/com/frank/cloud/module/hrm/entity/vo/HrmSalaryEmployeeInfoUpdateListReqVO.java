package com.frank.cloud.module.hrm.entity.vo;

import cn.hutool.core.collection.CollUtil;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.HrmSalaryBatchAdjustTypeEnum;
import com.frank.cloud.module.enums.HrmSalaryChangeReasonEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.Valid;
import javax.validation.constraints.AssertTrue;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - HRM 批量调薪 Request VO")
@Data
@Accessors(chain = true)
public class HrmSalaryEmployeeInfoUpdateListReqVO {

    @Schema(description = "员工 Ids", example = "[1024, 1025]")
    private List<@NotNull(message = "员工不能为空") Long> employeeIds;

    @Schema(description = "部门 Ids", example = "[100, 101]")
    private List<@NotNull(message = "部门不能为空") Long> deptIds;

    @Schema(description = "调薪方式", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "调薪方式不能为空")
    @InEnum(value = HrmSalaryBatchAdjustTypeEnum.class, message = "调薪方式必须是 {value}")
    private Integer type;

    @Schema(description = "调整原因", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "调薪原因不能为空")
    @InEnum(value = HrmSalaryChangeReasonEnum.class, message = "调薪原因必须是 {value}")
    private Integer changeReason;

    @Schema(description = "生效日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "调薪生效日期不能为空")
    private LocalDateTime effectTime;

    @Schema(description = "备注", example = "年度统一调薪")
    @Size(max = 500, message = "备注不能超过 500 个字符")
    private String remark;

    @Schema(description = "薪资项列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "调薪项不能为空")
    @Valid
    private List<HrmSalaryOptionValueVO> salaryOptions;

    @AssertTrue(message = "至少需要选择一个部门或员工")
    @JsonIgnore
    public boolean isScopeValid() {
        return CollUtil.isNotEmpty(deptIds) || CollUtil.isNotEmpty(employeeIds);
    }
}
