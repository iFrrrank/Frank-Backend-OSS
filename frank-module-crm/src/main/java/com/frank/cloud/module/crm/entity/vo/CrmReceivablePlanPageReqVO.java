package com.frank.cloud.module.crm.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.CrmSceneTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

@Schema(description = "管理后台 - CRM 回款计划分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Accessors(chain = true)
public class CrmReceivablePlanPageReqVO extends PageParam {

    /**
     * 提醒类型：待回款
     */
    public final static Integer REMIND_TYPE_NEEDED = 1;

    /**
     * 提醒类型：已逾期
     */
    public final static Integer REMIND_TYPE_EXPIRED = 2;

    /**
     * 提醒类型：已回款
     */
    public final static Integer REMIND_TYPE_RECEIVED = 3;

    @Schema(description = "客户 Id", example = "1024")
    private Long customerId;

    @Schema(description = "合同 Id", example = "2048")
    private String contractNo;

    @Schema(description = "合同 Id", example = "4096")
    private Long contractId;

    @Schema(description = "场景类型，为 null 时则表示全部", example = "1")
    @InEnum(CrmSceneTypeEnum.class)
    private Integer sceneType;

    @Schema(description = "提醒类型，为 null 时则表示全部", example = "1")
    private Integer remindType;
}
