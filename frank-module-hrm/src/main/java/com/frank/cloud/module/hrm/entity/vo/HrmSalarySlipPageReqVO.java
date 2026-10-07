package com.frank.cloud.module.hrm.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.List;

@Schema(description = "管理后台 - HRM 工资条分页 Request VO")
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class HrmSalarySlipPageReqVO extends PageParam {

    @Schema(description = "工资条记录编号", example = "1024")
    private Long sendRecordId;

    @Schema(description = "员工 Id", example = "2048")
    private Long employeeId;

    @Schema(description = "员工编号列表", example = "[2048, 2049]")
    private List<Long> employeeIds;

    @Schema(description = "搜索关键字", example = "张三")
    private String search;

    @Schema(description = "部门 Id", example = "100")
    private Long deptId;

    @Schema(description = "已读状态", example = "1")
    private Integer readStatus;

    @Schema(description = "备注", example = "7 月工资条")
    private String remark;
}
