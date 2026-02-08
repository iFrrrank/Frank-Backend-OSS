package com.frank.cloud.module.crm.entity.bo;

import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;

/**
 * crm 数据权限 Create Req BO
 */
@Data
@Accessors(chain = true)
public class CrmPermissionCreateReqBO {

    /**
     * 当前登录用户 Id
     */
    @NotNull(message = "用户 Id 不能为空")
    private Long userId;

    /**
     * Crm 类型
     */
    @NotNull(message = "Crm 类型不能为空")
    @InEnum(CrmBizTypeEnum.class)
    private Integer bizType;

    /**
     * 数据 Id
     */
    @NotNull(message = "Crm 数据 Id 不能为空")
    private Long bizId;

    /**
     * 权限级别
     */
    @NotNull(message = "权限级别不能为空")
    @InEnum(CrmPermissionLevelEnum.class)
    private Integer level;
}
