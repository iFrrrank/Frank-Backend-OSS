package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmAttendanceHolidayDO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceHolidayPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceHolidayRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceHolidaySaveReqVO;
import com.frank.cloud.module.hrm.service.HrmAttendanceHolidayService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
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
import javax.validation.Valid;
import java.time.LocalDateTime;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;


@Tag(name = "管理后台 - HRM 考勤节假日")
@RestController
@RequestMapping("/hrm/attendance/holiday")
@Validated
public class HrmAttendanceHolidayController {

    @Resource
    private HrmAttendanceHolidayService attendanceHolidayService;

    /**
     * 创建考勤节假日
     *
     * @param createReqVO 创建考勤节假日请求
     * @return 考勤节假日 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建考勤节假日")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:holiday:create')")
    public CommonResult<Long> createAttendanceHoliday(@Valid @RequestBody HrmAttendanceHolidaySaveReqVO createReqVO) {
        return success(attendanceHolidayService.createAttendanceHoliday(createReqVO));
    }

    /**
     * 修改考勤节假日
     *
     * @param updateReqVO 修改考勤节假日请求
     * @return 修改是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改考勤节假日")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:holiday:update')")
    public CommonResult<Boolean> updateAttendanceHoliday(@Valid @RequestBody HrmAttendanceHolidaySaveReqVO updateReqVO) {
        attendanceHolidayService.updateAttendanceHoliday(updateReqVO);
        return success(true);
    }

    /**
     * 删除考勤节假日
     *
     * @param id 考勤节假日 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除考勤节假日")
    @Parameter(name = "id", description = "考勤节假日 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:holiday:delete')")
    public CommonResult<Boolean> deleteAttendanceHoliday(@RequestParam("id") Long id) {
        attendanceHolidayService.deleteAttendanceHoliday(id);
        return success(true);
    }

    /**
     * 获取考勤节假日
     *
     * @param id 考勤节假日 Id
     * @return 考勤节假日
     */
    @GetMapping("/get")
    @Operation(summary = "获取考勤节假日")
    @Parameter(name = "id", description = "考勤节假日 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:holiday:query')")
    public CommonResult<HrmAttendanceHolidayRespVO> getAttendanceHoliday(@RequestParam("id") Long id) {
        HrmAttendanceHolidayDO holiday = attendanceHolidayService.getAttendanceHoliday(id);
        return success(BeanUtils.toBean(holiday, HrmAttendanceHolidayRespVO.class));
    }

    /**
     * 检查日期是否为考勤节假日
     *
     * @param day 待检查日期
     * @return 是否为考勤节假日
     */
    @GetMapping("/check")
    @Operation(summary = "检查日期是否为考勤节假日")
    @Parameter(name = "day", description = "待检查日期", required = true)
    @PreAuthorize("@ss.hasPermission('hrm:attendance:holiday:query')")
    public CommonResult<HrmAttendanceHolidayRespVO> checkAttendanceHoliday(
            @RequestParam("day")
            @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND) LocalDateTime day) {
        HrmAttendanceHolidayDO holiday = attendanceHolidayService.checkAttendanceHoliday(day);
        return success(BeanUtils.toBean(holiday, HrmAttendanceHolidayRespVO.class));
    }

    /**
     * 获取考勤节假日分页列表
     *
     * @param pageReqVO 考勤节假日分页请求
     * @return 考勤节假日分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取考勤节假日分页列表")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:holiday:query')")
    public CommonResult<PageResult<HrmAttendanceHolidayRespVO>> getAttendanceHolidayPage(@Validated HrmAttendanceHolidayPageReqVO pageReqVO) {
        PageResult<HrmAttendanceHolidayDO> pageResult = attendanceHolidayService.getAttendanceHolidayPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, HrmAttendanceHolidayRespVO.class));
    }
}
