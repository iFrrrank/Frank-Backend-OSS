package com.frank.cloud.module.bpm.entity;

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
@TableName("bpm_category")
@EqualsAndHashCode(callSuper = true)
public class BpmCategoryDO extends BaseDO {

    /**
     * 流程分类 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 流程分类名称
     */
    @TableField("name")
    private String name;

    /**
     * 流程分类标志
     */
    @TableField("code")
    private String code;

    /**
     * 流程分类描述
     */
    @TableField("description")
    private String description;

    /**
     * 流程分类状态
     */
    @TableField("status")
    private Byte status;

    /**
     * 流程分类排序
     */
    @TableField("sort")
    private Integer sort;
}
