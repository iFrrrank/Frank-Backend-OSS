package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@ToString
@Accessors(chain = true)
@TableName("hrm_attendance_clock")
@EqualsAndHashCode(callSuper = true)
public class HrmAttendanceClockDO extends BaseDO {

    /**
     * 打卡记录 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 实际打卡时间
     */
    @TableField("clock_time")
    private LocalDateTime clockTime;

    /**
     * 应打卡时间
     */
    @TableField("attendance_time")
    private LocalDateTime attendanceTime;

    /**
     * 打卡类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 打卡来源
     */
    @TableField("source_type")
    private Integer sourceType;

    /**
     * 打卡状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 打卡阶段
     */
    @TableField("stage")
    private Integer stage;

    /**
     * 打卡地址
     */
    @TableField("address")
    private String address;

    /**
     * 经度
     */
    @TableField("longitude")
    private BigDecimal longitude;

    /**
     * 纬度
     */
    @TableField("latitude")
    private BigDecimal latitude;

    /**
     * WiFi 名称
     */
    @TableField("ssid")
    private String ssid;

    /**
     * WiFi MAC 地址
     */
    @TableField("mac")
    private String mac;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
