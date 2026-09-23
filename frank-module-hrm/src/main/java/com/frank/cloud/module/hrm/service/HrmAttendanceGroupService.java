package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmAttendanceGroupDO;
import com.frank.cloud.module.hrm.entity.HrmAttendanceHolidayDO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceGroupPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceGroupSaveReqVO;

import javax.validation.Valid;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface HrmAttendanceGroupService {

    /**
     * 创建考勤组
     *
     * @param createReqVO 创建考勤组请求
     * @return 考勤组 Id
     */
    Long createAttendanceGroup(@Valid HrmAttendanceGroupSaveReqVO createReqVO);

    /**
     * 修改考勤组
     *
     * @param updateReqVO 修改考勤组请求
     */
    void updateAttendanceGroup(@Valid HrmAttendanceGroupSaveReqVO updateReqVO);

    /**
     * 删除考勤组
     *
     * @param id 考勤组 Id
     */
    void deleteAttendanceGroup(Long id);

    /**
     * 获取考勤组
     *
     * @param id 考勤组 Id
     * @return 考勤组详情
     */
    HrmAttendanceGroupDO getAttendanceGroup(Long id);

    /**
     * 获取员工所在考勤组
     *
     * @param employeeId 员工 Id
     * @return 员工所在考勤组
     */
    HrmAttendanceGroupDO getMyAttendanceGroup(Long employeeId);

    /**
     * 获取考勤组分页列表
     *
     * @param pageReqVO 考勤组分页请求
     * @return 考勤组分页列表
     */
    PageResult<HrmAttendanceGroupDO> getAttendanceGroupPage(HrmAttendanceGroupPageReqVO pageReqVO);

    /**
     * 获取考勤组精简列表
     *
     * @return 考勤组精简列表
     */
    List<HrmAttendanceGroupDO> getAttendanceGroupList();

    /**
     * 获取员工指定考勤时间的实际班次
     *
     * @param employeeId     员工 Id
     * @param attendanceTime 考勤时间
     * @return 实际班次；休息日返回 {@code null}
     */
    HrmAttendanceGroupDO.Shift getEmployeeAttendanceShift(Long employeeId, LocalDateTime attendanceTime);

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

    /**
     * 获取指定员工的考勤组 Map
     *
     * @param employeeIds 员工 Ids
     * @return 考勤组 Map
     */
    Map<Long, HrmAttendanceGroupDO> getAttendanceGroupMap(Collection<Long> employeeIds);

    /**
     * 校验考勤组是否存在
     *
     * @param id 考勤组 Id
     * @return 考勤组
     */
    HrmAttendanceGroupDO validateAttendanceGroupExists(Long id);
}
