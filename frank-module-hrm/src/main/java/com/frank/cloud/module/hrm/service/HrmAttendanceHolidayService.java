package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmAttendanceHolidayDO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface HrmAttendanceHolidayService {

    /**
     * 获取日期范围内的考勤节假日 Map
     *
     * @param dateTimes 日期时间闭区间
     * @return 节假日 Map
     */
    Map<LocalDate, HrmAttendanceHolidayDO> getAttendanceHolidayMap(LocalDateTime[] dateTimes);

    /**
     * 获取日期范围内的考勤节假日列表
     *
     * @param dateTimes 日期时间闭区间
     * @return 节假日列表
     */
    List<HrmAttendanceHolidayDO> getAttendanceHolidayListByDateRange(LocalDateTime[] dateTimes);
}
