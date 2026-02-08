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
@TableName("infra_file")
@EqualsAndHashCode(callSuper = true)
public class InfraFileDO extends BaseDO {

    /**
     * 文件 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 配置 ID
     */
    @TableField("config_id")
    private Long configId;

    /**
     * 文件名
     */
    @TableField("name")
    private String name;

    /**
     * 文件路径
     */
    @TableField("path")
    private String path;

    /**
     * 文件 URL
     */
    @TableField("url")
    private String url;

    /**
     * 文件类型
     */
    @TableField("type")
    private String type;

    /**
     * 文件大小
     */
    @TableField("size")
    private Integer size;
}
