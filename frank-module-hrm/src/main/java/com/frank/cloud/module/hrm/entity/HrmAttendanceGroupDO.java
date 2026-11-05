package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.framework.mybatis.core.type.LongListTypeHandler;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.enums.HrmAttendanceAbsenteeismDeductMethodEnum;
import com.frank.cloud.module.enums.HrmAttendanceHolidayTypeEnum;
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
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@TableName(value = "hrm_attendance_group", autoResultMap = true)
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
     * 关联 {@link DeptRespDTO#getId()}
     */
    @TableField(value = "dept_ids", typeHandler = LongListTypeHandler.class)
    private List<Long> deptIds;

    /**
     * 适用员工 Id 列表
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    @TableField(value = "employee_ids", typeHandler = LongListTypeHandler.class)
    private List<Long> employeeIds;

    /**
     * 班次配置 JSON
     */
    @TableField(value = "shifts", typeHandler = JacksonTypeHandler.class)
    private List<Shift> shifts;

    /**
     * 法定节假日是否休息
     */
    @TableField("rest")
    private Boolean rest;

    /**
     * 特殊日期 JSON
     */
    @TableField(value = "special_dates", typeHandler = JacksonTypeHandler.class)
    private List<SpecialDate> specialDates;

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
    @TableField(value = "points", typeHandler = JacksonTypeHandler.class)
    private List<Point> points;

    /**
     * 打卡 WiFi JSON
     */
    @TableField(value = "wifis", typeHandler = JacksonTypeHandler.class)
    private List<Wifi> wifis;

    /**
     * 扣款规则 JSON
     */
    @TableField(value = "deduct_rule", typeHandler = JacksonTypeHandler.class)
    private DeductRule deductRule;

    /**
     * 特殊日期设置
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SpecialDate {

        /**
         * 日期类型
         * 枚举 {@link HrmAttendanceHolidayTypeEnum}
         */
        private Integer type;

        /**
         * 特殊日期
         */
        private LocalDateTime date;
    }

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
