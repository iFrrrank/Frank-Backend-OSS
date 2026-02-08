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
@TableName("bpm_process_listener")
@EqualsAndHashCode(callSuper = true)
public class BpmProcessListenerDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 监听器名字
     */
    @TableField("name")
    private String name;

    /**
     * 监听器类型
     */
    @TableField("type")
    private String type;

    /**
     * 监听器状态
     */
    @TableField("status")
    private Byte status;

    /**
     * 监听事件
     */
    @TableField("event")
    private String event;

    /**
     * 监听器值类型
     */
    @TableField("value_type")
    private String valueType;

    /**
     * 监听器值
     */
    @TableField("value")
    private String value;
}
