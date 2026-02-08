package com.frank.cloud.module.infra.entity;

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
@TableName("infra_config")
@EqualsAndHashCode(callSuper = true)
public class InfraConfigDO extends BaseDO {

    /**
     * 参数 Id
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
    private Integer type;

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
}
