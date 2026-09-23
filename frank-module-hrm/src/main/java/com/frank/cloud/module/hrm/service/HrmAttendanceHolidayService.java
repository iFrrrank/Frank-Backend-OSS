package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmAttendanceHolidayDO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceHolidayPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceHolidaySaveReqVO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface HrmAttendanceHolidayService {

    /**
     * 创建考勤节假日
     *
     * @param createReqVO 创建考勤节假日请求
     * @return 考勤节假日 Id
     */
    Long createAttendanceHoliday(HrmAttendanceHolidaySaveReqVO createReqVO);

    /**
     * 修改考勤节假日
     *
     * @param updateReqVO 修改考勤节假日请求
     */
    void updateAttendanceHoliday(HrmAttendanceHolidaySaveReqVO updateReqVO);

    /**
     * 删除考勤节假日
     *
     * @param id 考勤节假日 Id
     */
    void deleteAttendanceHoliday(Long id);

    /**
     * 获取考勤节假日
     *
     * @param id 考勤节假日 Id
     * @return 考勤节假日
     */
    HrmAttendanceHolidayDO getAttendanceHoliday(Long id);

    /**
     * 检查日期是否为考勤节假日
     *
     * @param date 待检查日期
     * @return 是否为考勤节假日
     */
    HrmAttendanceHolidayDO checkAttendanceHoliday(LocalDateTime date);

    /**
     * 获取考勤节假日分页列表
     *
     * @param pageReqVO 考勤节假日分页请求
     * @return 考勤节假日分页列表
     */
    PageResult<HrmAttendanceHolidayDO> getAttendanceHolidayPage(HrmAttendanceHolidayPageReqVO pageReqVO);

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
