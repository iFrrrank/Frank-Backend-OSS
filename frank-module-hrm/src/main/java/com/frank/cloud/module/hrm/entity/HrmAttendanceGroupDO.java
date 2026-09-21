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

@Data
@ToString
@Accessors(chain = true)
@TableName("hrm_attendance_group")
@EqualsAndHashCode(callSuper = true)
public class HrmAttendanceGroupDO extends BaseDO {

    /**
     * 考勤组 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 考勤组名称
     */
    @TableField("name")
    private String name;

    /**
     * 是否默认考勤组
     */
    @TableField("default_status")
    private Boolean defaultStatus;

    /**
     * 适用部门 Id 列表
     */
    @TableField("dept_ids")
    private String deptIds;

    /**
     * 适用员工 Id 列表
     */
    @TableField("employee_ids")
    private String employeeIds;

    /**
     * 班次配置 JSON
     */
    @TableField("shifts")
    private String shifts;

    /**
     * 法定节假日是否休息
     */
    @TableField("rest")
    private Boolean rest;

    /**
     * 特殊日期 JSON
     */
    @TableField("special_dates")
    private String specialDates;

    /**
     * 是否启用定位打卡
     */
    @TableField("open_point_card")
    private Boolean openPointCard;

    /**
     * 是否启用 WiFi 打卡
     */
    @TableField("open_wifi_card")
    private Boolean openWifiCard;

    /**
     * 打卡地点 JSON
     */
    @TableField("points")
    private String points;

    /**
     * 打卡 WiFi JSON
     */
    @TableField("wifis")
    private String wifis;

    /**
     * 扣款规则 JSON
     */
    @TableField("deduct_rule")
    private String deductRule;
}
