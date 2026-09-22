package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.HrmAttendanceAbsenteeismDeductMethodEnum;
import com.frank.cloud.module.enums.HrmAttendanceLateEarlyDeductMethodEnum;
import com.frank.cloud.module.enums.HrmAttendanceMissCardDeductMethodEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;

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

    /**
     * 考勤班次配置
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Shift {

        /**
         * 工作日数组
         */
        private List<Integer> weeks;

        /**
         * 上班时间
         */
        @JsonFormat(pattern = "HH:mm")
        private LocalTime startTime;

        /**
         * 下班时间
         */
        @JsonFormat(pattern = "HH:mm")
        private LocalTime endTime;

        /**
         * 上班打卡开始时间
         */
        @JsonFormat(pattern = "HH:mm")
        private LocalTime clockInStartTime;

        /**
         * 上班打卡结束时间
         */
        @JsonFormat(pattern = "HH:mm")
        private LocalTime clockInEndTime;

        /**
         * 下班打卡开始时间
         */
        @JsonFormat(pattern = "HH:mm")
        private LocalTime clockOutStartTime;

        /**
         * 下班打卡结束时间
         */
        @JsonFormat(pattern = "HH:mm")
        private LocalTime clockOutEndTime;

        /**
         * 休息开始时间
         */
        @JsonFormat(pattern = "HH:mm")
        private LocalTime restStartTime;

        /**
         * 休息结束时间
         */
        @JsonFormat(pattern = "HH:mm")
        private LocalTime restEndTime;

        /**
         * 休息时间是否不计入工作时长
         */
        private Boolean excludeRestTime;
    }

    /**
     * 打卡地点配置
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Point {

        /**
         * 地点名称
         */
        private String name;

        /**
         * 定位地址
         */
        private String address;

        /**
         * 纬度
         */
        private BigDecimal latitude;

        /**
         * 经度
         */
        private BigDecimal longitude;

        /**
         * 有效打卡半径，单位：米
         */
        private Integer radius;
    }

    /**
     * WiFi 打卡配置
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Wifi {

        /**
         * WiFi 名称
         */
        private String ssid;

        /**
         * MAC 地址
         */
        private String mac;
    }

    /**
     * 考勤扣款规则
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DeductRule {

        /**
         * 迟到扣款方式
         * 枚举 {@link HrmAttendanceLateEarlyDeductMethodEnum}
         */
        private Integer lateMethod;

        /**
         * 迟到扣款金额
         */
        private BigDecimal lateDeductMoney;

        /**
         * 早退扣款方式
         * 枚举 {@link HrmAttendanceLateEarlyDeductMethodEnum}
         */
        private Integer earlyMethod;

        /**
         * 早退扣款金额
         */
        private BigDecimal earlyDeductMoney;

        /**
         * 旷工扣款方式
         * 枚举 {@link HrmAttendanceAbsenteeismDeductMethodEnum}
         */
        private Integer absenteeismMethod;

        /**
         * 旷工扣款金额
         */
        private BigDecimal absenteeismDeductMoney;

        /**
         * 缺卡扣款方式
         * 枚举 {@link HrmAttendanceMissCardDeductMethodEnum}
         */
        private Integer missCardMethod;

        /**
         * 缺卡扣款金额
         */
        private BigDecimal missCardDeductMoney;
    }
}
