package com.frank.cloud.module.crm.entity.bo;

import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 数据权限转移 Request BO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrmPermissionTransferReqBO {

    /**
     * 当前登录用户 Id
     */
    @NotNull(message = "用户 Id 不能为空")
    private Long userId;

    /**
     * CRM 类型
     */
    @NotNull(message = "Crm 类型不能为空")
    @InEnum(CrmBizTypeEnum.class)
    private Integer bizType;

    /**
     * 数据 Id
     */
    @NotNull(message = "CRM 数据 Id 不能为空")
    private Long bizId;

    /**
     * 新负责人的用户 Id
     */
    @NotNull(message = "新负责人的用户 Id 不能为空")
    private Long newOwnerUserId;

    /**
     * 老负责人加入团队后的权限级别。如果 null 说明移除
     * 关联 {@link CrmPermissionLevelEnum}
     */
    private Integer oldOwnerPermissionLevel;
}
