package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.hrm.entity.HrmAttendanceLeaveDO;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceLeavePageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceLeaveRespVO;
import com.frank.cloud.module.hrm.service.HrmAttendanceLeaveService;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - HRM 请假")
@RestController
@RequestMapping("/hrm/attendance/leave")
@Validated
public class HrmAttendanceLeaveController {

    @Resource
    private HrmAttendanceLeaveService attendanceLeaveService;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;

    /**
     * 获取请假详情
     *
     * @param id 请假记录 Id
     * @return 请假详情
     */
    @GetMapping("/get")
    @Operation(summary = "申请请假")
    @Parameter(name = "id", description = "请假记录 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasAnyPermissions('hrm:attendance:leave:query', 'bpm:process-instance:query', 'bpm:task:query')")
    public CommonResult<HrmAttendanceLeaveRespVO> getAttendanceLeave(@RequestParam("id") Long id) {
        HrmAttendanceLeaveDO list = attendanceLeaveService.getAttendanceLeave(id);
        return success(buildAttendanceLeaveRespVO(list));
    }

    /**
     * 获取请假分页列表
     *
     * @param pageReqVO 请假分页请求
     * @return 请假分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取请假分页列表")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:leave:query')")
    public CommonResult<PageResult<HrmAttendanceLeaveRespVO>> getAttendanceLeavePage(@Validated HrmAttendanceLeavePageReqVO pageReqVO) {
        PageResult<HrmAttendanceLeaveDO> pageResult = attendanceLeaveService.getAttendanceLeavePage(pageReqVO);
        return success(new PageResult<>(buildAttendanceLeaveRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 导出请假
     *
     * @param exportReqVO 导出请假请求
     * @param response    导出请假响应
     * @throws IOException 导出请假异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出请假")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:leave:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportAttendanceLeave(@Validated HrmAttendanceLeavePageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<HrmAttendanceLeaveRespVO> list = buildAttendanceLeaveRespVOList(attendanceLeaveService.getAttendanceLeaveList(exportReqVO));
        ExcelUtils.write(response, "请假记录.xls", "数据", HrmAttendanceLeaveRespVO.class, list);
    }

    /**
     * 构建请假记录 Response VO
     *
     * @param attendanceLeave 请假记录
     * @return 请假记录 Response VO
     */
    private HrmAttendanceLeaveRespVO buildAttendanceLeaveRespVO(HrmAttendanceLeaveDO attendanceLeave) {
        if (attendanceLeave == null) {
            return null;
        }
        return buildAttendanceLeaveRespVOList(Collections.singletonList(attendanceLeave)).get(0);
    }

    /**
     * 构建请假记录 Response VO 列表
     *
     * @param list 请假记录列表
     * @return 请假记录 Response VO 列表
     */
    private List<HrmAttendanceLeaveRespVO> buildAttendanceLeaveRespVOList(List<HrmAttendanceLeaveDO> list) {
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(convertSet(list, HrmAttendanceLeaveDO::getEmployeeId));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(employeeMap.values(), HrmEmployeeDO::getDeptId));
        return convertList(list, attendanceLeave -> {
            HrmAttendanceLeaveRespVO respVO = BeanUtils.toBean(attendanceLeave, HrmAttendanceLeaveRespVO.class);
            HrmEmployeeDO employee = employeeMap.get(attendanceLeave.getEmployeeId());
            if (employee == null) {
                return respVO;
            }
            respVO.setEmployeeName(employee.getName()).setJobNumber(employee.getJobNumber()).setDeptId(employee.getDeptId()).setPostName(employee.getPostName());
            MapUtils.findAndThen(deptMap, employee.getDeptId(), dept -> respVO.setDeptName(dept.getName()));
            return respVO;
        });
    }
}
