package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.module.hrm.entity.HrmAttendanceHolidayDO;
import com.frank.cloud.module.hrm.mapper.HrmAttendanceHolidayMapper;
import com.frank.cloud.module.hrm.service.HrmAttendanceHolidayService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

@Service
@Validated
public class HrmAttendanceHolidayServiceImpl implements HrmAttendanceHolidayService {

    @Resource
    private HrmAttendanceHolidayMapper attendanceHolidayMapper;

    /**
     * 获取日期范围内的考勤节假日 Map
     *
     * @param dateTimes 日期时间闭区间
     * @return 节假日 Map
     */
    @Override
    public Map<LocalDate, HrmAttendanceHolidayDO> getAttendanceHolidayMap(LocalDateTime[] dateTimes) {
        List<HrmAttendanceHolidayDO> list = getAttendanceHolidayListByDateRange(dateTimes);
        return convertMap(list, holiday -> holiday.getDate().toLocalDate());
    }

    /**
     * 获取日期范围内的考勤节假日列表
     *
     * @param dateTimes 日期时间闭区间
     * @return 节假日列表
     */
    @Override
    public List<HrmAttendanceHolidayDO> getAttendanceHolidayListByDateRange(LocalDateTime[] dateTimes) {
        return attendanceHolidayMapper.selectListByDateRange(dateTimes);
    }
}
