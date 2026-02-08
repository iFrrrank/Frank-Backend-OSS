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
@TableName("infra_file_content")
@EqualsAndHashCode(callSuper = true)
public class InfraFileContentDO extends BaseDO {

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 配置 ID
     */
    @TableField("config_id")
    private Long configId;

    /**
     * 文件路径
     */
    @TableField("path")
    private String path;

    /**
     * 文件内容
     */
    @TableField("content")
    private byte[] content;
}
