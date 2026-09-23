package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmAttendanceHolidayDO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceHolidayPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceHolidaySaveReqVO;
import com.frank.cloud.module.hrm.mapper.HrmAttendanceHolidayMapper;
import com.frank.cloud.module.hrm.service.HrmAttendanceHolidayService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.date.LocalDateTimeUtils.getDayBeginTime;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ATTENDANCE_HOLIDAY_DATE_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ATTENDANCE_HOLIDAY_NOT_EXISTS;

@Service
@Validated
public class HrmAttendanceHolidayServiceImpl implements HrmAttendanceHolidayService {

    @Resource
    private HrmAttendanceHolidayMapper attendanceHolidayMapper;

    /**
     * 创建考勤节假日
     *
     * @param createReqVO 创建考勤节假日请求
     * @return 考勤节假日 Id
     */
    @Override
    public Long createAttendanceHoliday(HrmAttendanceHolidaySaveReqVO createReqVO) {
        // 1. 校验日期未配置
        LocalDateTime date = getDayBeginTime(createReqVO.getDate());
        validateAttendanceHolidayDateUnique(null, date);

        // 2. 新增节假日配置
        HrmAttendanceHolidayDO holiday = BeanUtils.toBean(createReqVO, HrmAttendanceHolidayDO.class).setDate(date);
        attendanceHolidayMapper.insert(holiday);
        return holiday.getId();
    }

    /**
     * 修改考勤节假日
     *
     * @param updateReqVO 修改考勤节假日请求
     */
    @Override
    public void updateAttendanceHoliday(HrmAttendanceHolidaySaveReqVO updateReqVO) {
        // 1. 校验节假日配置存在
        validateAttendanceHolidayExists(updateReqVO.getId());
        LocalDateTime date = getDayBeginTime(updateReqVO.getDate());
        validateAttendanceHolidayDateUnique(updateReqVO.getId(), date);

        // 2. 更新节假日配置
        attendanceHolidayMapper.updateById(BeanUtils.toBean(updateReqVO, HrmAttendanceHolidayDO.class).setDate(date));
    }

    /**
     * 删除考勤节假日
     *
     * @param id 考勤节假日 Id
     */
    @Override
    public void deleteAttendanceHoliday(Long id) {
        // 1. 校验节假日配置存在
        validateAttendanceHolidayExists(id);

        // 2. 删除节假日配置
        attendanceHolidayMapper.deleteById(id);
    }

    /**
     * 获取考勤节假日
     *
     * @param id 考勤节假日 Id
     * @return 考勤节假日
     */
    @Override
    public HrmAttendanceHolidayDO getAttendanceHoliday(Long id) {
        return attendanceHolidayMapper.selectById(id);
    }

    /**
     * 检查日期是否为考勤节假日
     *
     * @param date 待检查日期
     * @return 是否为考勤节假日
     */
    @Override
    public HrmAttendanceHolidayDO checkAttendanceHoliday(LocalDateTime date) {
        return attendanceHolidayMapper.selectByDate(getDayBeginTime(date));
    }

    /**
     * 获取考勤节假日分页列表
     *
     * @param pageReqVO 考勤节假日分页请求
     * @return 考勤节假日分页列表
     */
    @Override
    public PageResult<HrmAttendanceHolidayDO> getAttendanceHolidayPage(HrmAttendanceHolidayPageReqVO pageReqVO) {
        return attendanceHolidayMapper.selectPage(pageReqVO);
    }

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

    /**
     * 校验节假日配置是否存在
     *
     * @param id 节假日 Id
     */
    private void validateAttendanceHolidayExists(Long id) {
        if (attendanceHolidayMapper.selectById(id) == null) {
            throw exception(ATTENDANCE_HOLIDAY_NOT_EXISTS);
        }
    }

    /**
     * 校验节假日是否唯一
     *
     * @param id   节假日 Id
     * @param date 节假日
     */
    private void validateAttendanceHolidayDateUnique(Long id, LocalDateTime date) {
        HrmAttendanceHolidayDO holiday = attendanceHolidayMapper.selectByDate(date);
        if (holiday != null && ObjUtil.notEqual(holiday.getId(), id)) {
            throw exception(ATTENDANCE_HOLIDAY_DATE_DUPLICATE);
        }
    }
}
