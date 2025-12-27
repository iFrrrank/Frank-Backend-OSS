package com.frank.cloud.module.infra.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@Accessors(chain = true)
@TableName("infra_config")
public class InfraConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 参数Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 参数分组
     */
    @TableField("category")
    private String category;

    /**
     * 参数类型
     */
    @TableField("type")
    private Byte type;

    /**
     * 参数名称
     */
    @TableField("name")
    private String name;

    /**
     * 参数键名
     */
    @TableField("config_key")
    private String configKey;

    /**
     * 参数键值
     */
    @TableField("value")
    private String value;

    /**
     * 是否可见
     */
    @TableField("visible")
    private Boolean visible;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 创建者
     */
    @TableField("creator")
    private String creator;

    /**
     * 更新者
     */
    @TableField("updater")
    private String updater;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    /**
     * 逻辑删除，0：否；1：是
     */
    @TableField("is_deleted")
    private Boolean isDeleted;
}
