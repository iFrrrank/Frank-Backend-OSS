package com.frank.cloud.module.hrm.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils.TimeRange;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.hrm.entity.HrmAttendanceClockDO;
import com.frank.cloud.module.hrm.entity.HrmAttendanceGroupDO;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceClockPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceClockRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceClockSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceClockShiftReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceClockShiftRespVO;
import com.frank.cloud.module.hrm.service.HrmAttendanceClockService;
import com.frank.cloud.module.hrm.service.HrmAttendanceGroupService;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - HRM 打卡记录")
@RestController
@RequestMapping("/hrm/attendance/clock")
@Validated
public class HrmAttendanceClockController {

    @Resource
    private HrmAttendanceClockService attendanceClockService;

    @Resource
    private HrmAttendanceGroupService attendanceGroupService;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;

    /**
     * 创建打卡记录
     *
     * @param createReqVO 创建打卡记录请求
     * @return 打卡记录 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建打卡记录")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:clock:create')")
    public CommonResult<Long> createAttendanceClock(@Valid @RequestBody HrmAttendanceClockSaveReqVO createReqVO) {
        return success(attendanceClockService.createAttendanceClock(createReqVO));
    }

    /**
     * 修改打卡记录
     *
     * @param updateReqVO 修改打卡记录请求
     * @return 修改是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改打卡记录")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:clock:update')")
    public CommonResult<Boolean> updateAttendanceClock(@Valid @RequestBody HrmAttendanceClockSaveReqVO updateReqVO) {
        attendanceClockService.updateAttendanceClock(updateReqVO);
        return success(true);
    }

    /**
     * 删除打卡记录
     *
     * @param id 打卡记录 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除打卡记录")
    @Parameter(name = "id", description = "打卡记录 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:clock:delete')")
    public CommonResult<Boolean> deleteAttendanceClock(@RequestParam("id") Long id) {
        attendanceClockService.deleteAttendanceClock(id);
        return success(true);
    }

    /**
     * 批量删除打卡记录
     *
     * @param ids 打卡记录 Ids
     * @return 批量删除是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除打卡记录")
    @Parameter(name = "ids", description = "打卡记录 Ids", required = true, example = "1024, 1025")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:clock:delete')")
    public CommonResult<Boolean> deleteAttendanceClockList(@RequestParam("ids") @NotEmpty(message = "打卡记录不能为空") List<Long> ids) {
        attendanceClockService.deleteAttendanceClockList(ids);
        return success(true);
    }

    /**
     * 获取打卡记录
     *
     * @param id 打卡记录 Id
     * @return 打卡记录
     */
    @GetMapping("/get")
    @Operation(summary = "获取打卡记录")
    @Parameter(name = "id", description = "打卡记录 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:clock:query')")
    public CommonResult<HrmAttendanceClockRespVO> getAttendanceClock(@RequestParam("id") Long id) {
        HrmAttendanceClockDO attendanceClock = attendanceClockService.getAttendanceClock(id);
        return success(attendanceClock == null ? null : CollUtil.getFirst(buildAttendanceClockRespVOList(Collections.singletonList(attendanceClock))));
    }

    /**
     * 获取员工实际班次和允许打卡时间
     *
     * @param reqVO 员工实际班次
     * @return 员工实际班次信息
     */
    @GetMapping("/get-shift")
    @Operation(summary = "获取员工实际班次和允许打卡时间")
    @PreAuthorize("@ss.hasAnyPermissions('hrm:attendance:clock:create', 'hrm:attendance:clock:update')")
    public CommonResult<HrmAttendanceClockShiftRespVO> getAttendanceClockShift(@Valid HrmAttendanceClockShiftReqVO reqVO) {
        HrmAttendanceGroupDO.Shift shift = attendanceGroupService.getEmployeeAttendanceShift(reqVO.getEmployeeId(), reqVO.getAttendanceTime());
        return success(shift == null ? null : buildAttendanceClockShiftRespVO(reqVO, shift));
    }

    /**
     * 获取打卡记录分页列表
     *
     * @param pageReqVO 打卡记录分页请求
     * @return 打卡记录分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取打卡记录分页列表")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:clock:query')")
    public CommonResult<PageResult<HrmAttendanceClockRespVO>> getAttendanceClockPage(@Validated HrmAttendanceClockPageReqVO pageReqVO) {
        PageResult<HrmAttendanceClockDO> pageResult = attendanceClockService.getAttendanceClockPage(pageReqVO);
        return success(new PageResult<>(buildAttendanceClockRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 导出打卡记录
     *
     * @param exportReqVO 导出打卡记录请求
     * @param response    导出打卡记录 response
     * @throws IOException 导出异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出打卡记录")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:clock:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportAttendanceClock(@Validated HrmAttendanceClockPageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<HrmAttendanceClockRespVO> list = buildAttendanceClockRespVOList(attendanceClockService.getAttendanceClockList(exportReqVO));
        ExcelUtils.write(response, "打卡记录.xls", "数据", HrmAttendanceClockRespVO.class, list);
    }

    /**
     * 构建打卡班次 Resp VO
     *
     * @param reqVO 员工实际班次信息
     * @param shift 考勤班次配置
     * @return 员工实际班次
     */
    private HrmAttendanceClockShiftRespVO buildAttendanceClockShiftRespVO(HrmAttendanceClockShiftReqVO reqVO, HrmAttendanceGroupDO.Shift shift) {
        if (shift.getStartTime() == null || shift.getEndTime() == null
                || shift.getClockInStartTime() == null || shift.getClockInEndTime() == null
                || shift.getClockOutStartTime() == null || shift.getClockOutEndTime() == null) {
            return null;
        }
        LocalDate attendanceDate = reqVO.getAttendanceTime().toLocalDate();
        TimeRange shiftTimeRange = CollUtil.getFirst(LocalDateTimeUtils.buildDailyTimeRanges(attendanceDate, attendanceDate, shift.getStartTime(), shift.getEndTime()));
        TimeRange clockInTimeRange = LocalDateTimeUtils.findDailyTimeRange(attendanceDate, shift.getClockInStartTime(), shift.getClockInEndTime(), shiftTimeRange.getStartTime());
        TimeRange clockOutTimeRange = LocalDateTimeUtils.findDailyTimeRange(attendanceDate, shift.getClockOutStartTime(), shift.getClockOutEndTime(), shiftTimeRange.getEndTime());
        if (clockInTimeRange == null || clockOutTimeRange == null) {
            return null;
        }
        return new HrmAttendanceClockShiftRespVO()
                .setStartTime(shiftTimeRange.getStartTime()).setEndTime(shiftTimeRange.getEndTime())
                .setClockInStartTime(clockInTimeRange.getStartTime()).setClockInEndTime(clockInTimeRange.getEndTime())
                .setClockOutStartTime(clockOutTimeRange.getStartTime()).setClockOutEndTime(clockOutTimeRange.getEndTime());
    }

    /**
     * 构建打卡记录列表
     *
     * @param clocks 考勤打卡记录列表
     * @return 打卡记录列表
     */
    private List<HrmAttendanceClockRespVO> buildAttendanceClockRespVOList(List<HrmAttendanceClockDO> clocks) {
        if (CollUtil.isEmpty(clocks)) {
            return Collections.emptyList();
        }
        // 1. 获取员工和部门信息
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(convertSet(clocks, HrmAttendanceClockDO::getEmployeeId));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(employeeMap.values(), HrmEmployeeDO::getDeptId));

        // 2. 拼接响应
        return BeanUtils.toBean(clocks, HrmAttendanceClockRespVO.class, respVO -> {
            MapUtils.findAndThen(employeeMap, respVO.getEmployeeId(), employee -> {
                respVO.setEmployeeName(employee.getName()).setJobNumber(employee.getJobNumber()).setDeptId(employee.getDeptId()).setPostName(employee.getPostName());
            });
            MapUtils.findAndThen(deptMap, respVO.getDeptId(), dept -> respVO.setDeptName(dept.getName()));
        });
    }
}
