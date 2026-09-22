package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmAttendanceGroupDO;
import com.frank.cloud.module.hrm.entity.HrmAttendanceHolidayDO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Map;

public interface HrmAttendanceGroupService {

    /**
     * 获取员工指定考勤时间的实际班次
     *
     * @param employeeId     员工 Id
     * @param attendanceTime 考勤时间
     * @return 实际班次；休息日返回 {@code null}
     */
    HrmAttendanceGroupDO.Shift getEmployeeAttendanceShift(Long employeeId, LocalDateTime attendanceTime);

    /**
     * 获取员工所在考勤组详情
     *
     * @param employeeId 员工 Id
     * @return 考勤组详情
     */
    HrmAttendanceGroupDO getMyAttendanceGroup(Long employeeId);

    /**
     * 获取考勤组指定日期的有效班次 Map
     *
     * @param attendanceGroup 考勤组
     * @param attendanceDates 考勤日期数组
     * @param holidayMap      节假日 Map
     * @return 有效班次 Map
     */
    Map<LocalDate, HrmAttendanceGroupDO.Shift> getAttendanceGroupShiftMap(
            HrmAttendanceGroupDO attendanceGroup, Collection<LocalDate> attendanceDates,
            Map<LocalDate, HrmAttendanceHolidayDO> holidayMap);
}
