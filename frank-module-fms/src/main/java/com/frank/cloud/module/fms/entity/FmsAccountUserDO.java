package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * FMS 账套用户 DO
 */
@TableName("fms_account_user")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FmsAccountUserDO extends BaseDO {

    /**
     * 账套用户 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 账套 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;
    /**
     * 后台用户编号
     * 关联 {@link com.frank.cloud.module.system.entity.AdminUserDO#getId()}
     */
    @TableField("user_id")
    private Long userId;
    /**
     * 是否默认账套
     */
    @TableField("default_status")
    private Boolean defaultStatus;
    /**
     * 是否账套创建人
     */
    @TableField("founder")
    private Boolean founder;
    /**
     * 成员权限级别
     * 枚举 {@link com.frank.cloud.module.enums.FmsAccountUserLevelEnum}
     */
    @TableField("level")
    private Integer level;
}
