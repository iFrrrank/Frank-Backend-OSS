package com.frank.cloud.module.hrm.entity.vo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import javax.validation.constraints.AssertTrue;

@Schema(description = "管理后台 - HRM 招聘候选人转员工 Request VO")
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class HrmRecruitCandidateEntryReqVO extends HrmEmployeeSaveReqVO {

    @AssertTrue(message = "候选人 Id 不能为空")
    @JsonIgnore
    public boolean isCandidateIdValid() {
        return getCandidateId() != null;
    }
}
