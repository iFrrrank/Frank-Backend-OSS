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
@TableName("system_menu")
@EqualsAndHashCode(callSuper = true)
public class SystemMenuDO extends BaseDO {

    // 菜单根节点
    public static final Long ID_ROOT = 0L;

    /**
     * 菜单 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 菜单名称
     */
    @TableField("name")
    private String name;

    /**
     * 权限标识
     * 一般格式为：${系统}:${模块}:${操作}
     * 例如说：system:admin:add，即 system 服务的添加管理员。
     * 当我们把该 SystemMenuDO 赋予给角色后，意味着该角色有该资源：
     * - 对于后端，配合 @PreAuthorize 注解，配置 API 接口需要该权限，从而对 API 接口进行权限控制。
     * - 对于前端，配合前端标签，配置按钮是否展示，避免用户没有该权限时，结果可以看到该操作。
     */
    @TableField("permission")
    private String permission;

    /**
     * 菜单类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 父菜单 Id
     */
    @TableField("parent_id")
    private Long parentId;

    /**
     * 路由地址
     */
    @TableField("path")
    private String path;

    /**
     * 菜单图标
     */
    @TableField("icon")
    private String icon;

    /**
     * 组件路径
     */
    @TableField("component")
    private String component;

    /**
     * 组件名
     */
    @TableField("component_name")
    private String componentName;

    /**
     * 是否可见，0：隐藏；1：显示
     */
    @TableField("visible")
    private Boolean visible;

    /**
     * 是否缓存
     */
    @TableField("keep_alive")
    private Boolean keepAlive;

    /**
     * 是否总是显示，0：不是；1：是
     */
    @TableField("always_show")
    private Boolean alwaysShow;

    /**
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 菜单状态，0：关闭；1：开启
     */
    @TableField("status")
    private Integer status;
}
