package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.enums.HrmAttendanceHolidayTypeEnum;
import com.frank.cloud.module.hrm.entity.HrmAttendanceGroupDO;
import com.frank.cloud.module.hrm.entity.HrmAttendanceHolidayDO;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.mapper.HrmAttendanceGroupMapper;
import com.frank.cloud.module.hrm.service.HrmAttendanceGroupService;
import com.frank.cloud.module.hrm.service.HrmAttendanceHolidayService;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.*;

@Service
@Validated
public class HrmAttendanceGroupServiceImpl implements HrmAttendanceGroupService {

    @Resource
    private HrmAttendanceGroupMapper attendanceGroupMapper;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;

    @Resource
    private HrmAttendanceHolidayService attendanceHolidayService;

    /**
     * 获取员工指定考勤时间的实际班次
     *
     * @param employeeId     员工 Id
     * @param attendanceTime 考勤时间
     * @return 实际班次；休息日返回 {@code null}
     */
    @Override
    public HrmAttendanceGroupDO.Shift getEmployeeAttendanceShift(Long employeeId, LocalDateTime attendanceTime) {
        LocalDate attendanceDate = attendanceTime.toLocalDate();
        HrmAttendanceGroupDO attendanceGroup = getMyAttendanceGroup(employeeId);
        Map<LocalDate, HrmAttendanceHolidayDO> holidayMap = attendanceHolidayService.getAttendanceHolidayMap(
                LocalDateTimeUtils.getDateTimeRange(attendanceDate, attendanceDate));
        return getAttendanceGroupShiftMap(attendanceGroup, Collections.singletonList(attendanceDate), holidayMap).get(attendanceDate);
    }

    /**
     * 获取员工所在考勤组详情
     *
     * @param employeeId 员工 Id
     * @return 考勤组详情
     */
    @Override
    public HrmAttendanceGroupDO getMyAttendanceGroup(Long employeeId) {
        // 1. 校验员工是否存在
        HrmEmployeeDO employee = employeeService.getEmployee(employeeId);
        if (employee == null) {
            return null;
        }

        // 2. 匹配员工考勤组
        Map<Long, List<Long>> deptHierarchyMap = buildDeptHierarchyMap(Collections.singleton(employee.getDeptId()));
        return matchAttendanceGroup(employee, attendanceGroupMapper.selectListOrderByDefaultStatusAndId(), deptHierarchyMap);
    }

    /**
     * 获取考勤组指定日期的有效班次 Map
     *
     * @param attendanceGroup 考勤组
     * @param attendanceDates 考勤日期数组
     * @param holidayMap      节假日 Map
     * @return 有效班次 Map
     */
    @Override
    public Map<LocalDate, HrmAttendanceGroupDO.Shift> getAttendanceGroupShiftMap(
            HrmAttendanceGroupDO attendanceGroup, Collection<LocalDate> attendanceDates,
            Map<LocalDate, HrmAttendanceHolidayDO> holidayMap) {
        if (attendanceGroup == null || CollUtil.isEmpty(attendanceDates)) {
            return Collections.emptyMap();
        }

        // 1. 将考勤组特殊日期按自然日归集，便于优先匹配
        Map<LocalDate, HrmAttendanceGroupDO.SpecialDate> specialDateMap = convertMap(
                CollUtil.emptyIfNull(attendanceGroup.getSpecialDates()),
                specialDate -> specialDate.getDate().toLocalDate(), Function.identity(),
                (first, second) -> second);

        // 2. 逐日结合特殊日期、法定节假日和每周班次解析实际班次
        Map<LocalDate, HrmAttendanceGroupDO.Shift> result = new LinkedHashMap<>();
        for (LocalDate attendanceDate : attendanceDates) {
            if (attendanceDate == null) {
                continue;
            }
            HrmAttendanceHolidayDO holiday = holidayMap == null ? null : holidayMap.get(attendanceDate);
            HrmAttendanceGroupDO.Shift shift = resolveAttendanceGroupShift(attendanceGroup, attendanceDate, holiday, specialDateMap.get(attendanceDate));
            result.put(attendanceDate, shift);
        }
        return result;
    }

    /**
     * 按显式员工、最近上级部门、默认考勤组的顺序匹配员工考勤组
     */
    private HrmAttendanceGroupDO matchAttendanceGroup(
            HrmEmployeeDO employee, List<HrmAttendanceGroupDO> groups,
            Map<Long, List<Long>> deptHierarchyMap) {
        // 1. 优先匹配显式员工
        for (HrmAttendanceGroupDO group : groups) {
            if (CollUtil.contains(group.getEmployeeIds(), employee.getId())) {
                return group;
            }
        }

        // 2. 其次按当前部门到父部门的顺序匹配
        if (employee.getDeptId() != null) {
            List<Long> deptHierarchy = deptHierarchyMap.getOrDefault(employee.getDeptId(), Collections.singletonList(employee.getDeptId()));
            for (Long deptId : deptHierarchy) {
                for (HrmAttendanceGroupDO group : groups) {
                    if (CollUtil.contains(group.getDeptIds(), deptId)) {
                        return group;
                    }
                }
            }
        }

        // 3. 最后使用默认考勤组
        return CollUtil.findOne(groups, group -> Boolean.TRUE.equals(group.getDefaultStatus()));
    }

    /**
     * 批量构造部门自身到根部门的层级编号
     *
     * @param deptIds 部门编号集合
     * @return 部门层级 Map
     */
    private Map<Long, List<Long>> buildDeptHierarchyMap(Collection<Long> deptIds) {
        Set<Long> validDeptIds = convertSet(deptIds);
        validDeptIds.removeIf(deptId -> deptId <= 0);
        if (CollUtil.isEmpty(validDeptIds)) {
            return Collections.emptyMap();
        }

        Map<Long, List<Long>> result = new HashMap<>();
        for (Long deptId : validDeptIds) {
            List<Long> hierarchy = new ArrayList<>(Collections.singletonList(deptId));
            hierarchy.addAll(convertList(deptApi.getParentDeptList(deptId).getCheckedData(), DeptRespDTO::getId));
            result.put(deptId, hierarchy);
        }
        return result;
    }

    /**
     * 解析指定日期实际执行的考勤班次：特殊日期优先于法定节假日，法定节假日优先于每周班次
     *
     * @param group          考勤组
     * @param attendanceDate 考勤日期
     * @param holiday        法定节假日
     * @param specialDate    考勤组特殊日期
     * @return 实际班次；休息日返回 {@code null}
     */
    private HrmAttendanceGroupDO.Shift resolveAttendanceGroupShift(
            HrmAttendanceGroupDO group, LocalDate attendanceDate,
            HrmAttendanceHolidayDO holiday, HrmAttendanceGroupDO.SpecialDate specialDate) {
        // 命中特殊日期时，以考勤组的工作日或休息日配置为准
        if (specialDate != null) {
            return Objects.equals(specialDate.getType(), HrmAttendanceHolidayTypeEnum.WORK.getType()) ? getWorkShift(group, attendanceDate) : null;
        }
        // 未配置特殊日期时，再按法定节假日决定休息或补班
        if (holiday != null) {
            if (Objects.equals(holiday.getType(), HrmAttendanceHolidayTypeEnum.REST.getType()) && Boolean.TRUE.equals(group.getRest())) {
                return null;
            }
            if (Objects.equals(holiday.getType(), HrmAttendanceHolidayTypeEnum.WORK.getType())) {
                return getWorkShift(group, attendanceDate);
            }
        }
        return getWeeklyShift(group, attendanceDate);
    }

    /**
     * 获得指定工作日的班次：优先使用当天配置的每周班次；补班日期未命中时，回退到考勤组第一个班次
     *
     * @param group          考勤组
     * @param attendanceDate 考勤日期
     * @return 工作日班次
     */
    private HrmAttendanceGroupDO.Shift getWorkShift(HrmAttendanceGroupDO group, LocalDate attendanceDate) {
        HrmAttendanceGroupDO.Shift shift = getWeeklyShift(group, attendanceDate);
        if (shift != null || CollUtil.isEmpty(group.getShifts())) {
            return shift;
        }
        return CollUtil.getFirst(group.getShifts());
    }

    /**
     * 获得指定日期配置的每周班次
     *
     * @param group          考勤组
     * @param attendanceDate 考勤日期
     * @return 每周班次；未配置时返回 {@code null}
     */
    private HrmAttendanceGroupDO.Shift getWeeklyShift(
            HrmAttendanceGroupDO group, LocalDate attendanceDate) {
        if (CollUtil.isEmpty(group.getShifts())) {
            return null;
        }
        int week = attendanceDate.getDayOfWeek().getValue();
        return CollUtil.findOne(group.getShifts(), shift -> shift != null && CollUtil.contains(shift.getWeeks(), week));
    }
}
