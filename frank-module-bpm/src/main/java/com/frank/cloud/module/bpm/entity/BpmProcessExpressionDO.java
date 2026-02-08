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
@TableName("bpm_process_expression")
@EqualsAndHashCode(callSuper = true)
public class BpmProcessExpressionDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 表达式名字
     */
    @TableField("name")
    private String name;

    /**
     * 表达式状态
     */
    @TableField("status")
    private Byte status;

    /**
     * 表达式
     */
    @TableField("expression")
    private String expression;
}
