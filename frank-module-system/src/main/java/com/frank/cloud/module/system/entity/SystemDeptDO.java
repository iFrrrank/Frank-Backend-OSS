package com.frank.cloud.module.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@TableName("system_dept")
@EqualsAndHashCode(callSuper = true)
public class SystemDeptDO extends BaseDO {

    // 顶级部门的父部门是 0
    public static final Long PARENT_ID_ROOT = 0L;

    /**
     * 部门 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 部门名称
     */
    @TableField("name")
    private String name;

    /**
     * 父部门 Id
     */
    @TableField("parent_id")
    private Long parentId;

    /**
     * 负责人
     */
    @TableField("leader_user_id")
    private Long leaderUserId;

    /**
     * 联系电话
     */
    @TableField("phone")
    private String phone;

    /**
     * 邮箱
     */
    @TableField("email")
    private String email;

    /**
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 部门状态，0：正常；1：停用
     */
    @TableField("status")
    private Integer status;
}

