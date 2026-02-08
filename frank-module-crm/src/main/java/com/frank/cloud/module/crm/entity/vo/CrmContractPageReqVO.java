package com.frank.cloud.module.crm.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.CrmAuditStatusEnum;
import com.frank.cloud.module.enums.CrmSceneTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

@Schema(description = "管理后台 - CRM 合同分页 Request VO")
@Data
@Accessors(chain = true)
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class CrmContractPageReqVO extends PageParam {

    /**
     * 过期类型 - 即将过期
     */
    public static final Integer EXPIRY_TYPE_ABOUT_TO_EXPIRE = 1;

    /**
     * 过期类型 - 已过期
     */
    public static final Integer EXPIRY_TYPE_EXPIRED = 2;

    @Schema(description = "合同 Id", example = "1024")
    private String no;

    @Schema(description = "合同名称", example = "Frank")
    private String name;

    @Schema(description = "客户 Id", example = "2048")
    private Long customerId;

    @Schema(description = "商机 Id", example = "4096")
    private Long businessId;

    @Schema(description = "场景类型，为 null 时则表示全部", example = "1")
    @InEnum(CrmSceneTypeEnum.class)
    private Integer sceneType;

    @Schema(description = "审批状态", example = "20")
    @InEnum(CrmAuditStatusEnum.class)
    private Integer auditStatus;

    @Schema(description = "过期类型，为 null 时则表示全部", example = "1")
    private Integer expiryType;
}
