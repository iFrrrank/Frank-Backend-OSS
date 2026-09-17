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

import java.time.LocalDateTime;

@Data
@ToString
@Accessors(chain = true)
@TableName("bpm_oa_leave")
@EqualsAndHashCode(callSuper = true)
@SuppressWarnings("checkstyle:AbbreviationAsWordInName")
public class BpmOALeaveDO extends BaseDO {

    /**
     * 请假表单 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 申请人的用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 请假类型
     */
    @TableField("type")
    private String type;

    /**
     * 请假原因
     */
    @TableField("reason")
    private String reason;

    /**
     * 开始时间
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

    /**
     * 请假天数
     */
    @TableField("day")
    private Long day;

    /**
     * 请假结果
     */
    @TableField("status")
    private Integer status;

    /**
     * 流程实例 Id
     */
    @TableField("process_instance_id")
    private String processInstanceId;
}
