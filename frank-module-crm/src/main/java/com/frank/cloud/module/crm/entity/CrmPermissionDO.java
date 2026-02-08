package com.frank.cloud.module.crm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

@Data
@ToString
@Accessors(chain = true)
@TableName("crm_permission")
@EqualsAndHashCode(callSuper = true)
public class CrmPermissionDO extends BaseDO {

    /**
     * CRM 数据权限 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 数据类型
     */
    @TableField("biz_type")
    private Integer bizType;

    /**
     * 数据 Id
     */
    @TableField("biz_id")
    private Long bizId;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 会员等级
     */
    @TableField("level")
    private Integer level;
}
