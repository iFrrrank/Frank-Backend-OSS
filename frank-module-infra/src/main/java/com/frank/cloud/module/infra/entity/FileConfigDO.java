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
@TableName("infra_file_config")
@EqualsAndHashCode(callSuper = true)
public class FileConfigDO extends BaseDO {

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 配置名
     */
    @TableField("name")
    private String name;

    /**
     * 存储器
     */
    @TableField("storage")
    private Byte storage;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 是否为主配置
     */
    @TableField("master")
    private Boolean master;

    /**
     * 存储配置
     */
    @TableField("config")
    private String config;
}
