package com.frank.cloud.module.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.Set;

@Data
@Accessors(chain = true)
@TableName(value = "system_role", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class SystemRoleDO extends BaseDO {

    /**
     * 角色 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 角色名称
     */
    @TableField("name")
    private String name;

    /**
     * 角色权限字符串
     */
    @TableField("code")
    private String code;

    /**
     * 数据范围，1：全部数据权限；2：自定数据权限；3：本部门数据权限；4：本部门及以下数据权限；5：仅本人数据权限
     */
    @TableField("data_scope")
    private Integer dataScope;

    /**
     * 数据范围（指定部门数组）
     */
    @TableField(value = "data_scope_dept_ids", typeHandler = JacksonTypeHandler.class)
    private Set<Long> dataScopeDeptIds;

    /**
     * 角色类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 角色状态，0：正常；1：停用
     */
    @TableField("status")
    private Integer status;
}
