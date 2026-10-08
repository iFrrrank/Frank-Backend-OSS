package com.frank.cloud.module.hrm.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Schema(description = "管理后台 - HRM 批量调薪 Response VO")
@Data
@Accessors(chain = true)
public class HrmSalaryEmployeeInfoUpdateListRespVO {

    @Schema(description = "成功员工 Ids")
    private List<Long> successEmployeeIds = new ArrayList<>();

    @Schema(description = "失败员工及原因")
    private Map<Long, String> failureEmployeeReasons = new LinkedHashMap<>();
}
