package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.hrm.entity.HrmEmployeeChangeRecordDO;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeChangeRecordRespVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeChangeRecordService;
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
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSetByFlatMap;

@Tag(name = "管理后台 - HRM 员工异动记录")
@RestController
@RequestMapping("/hrm/employee/change-record")
@Validated
public class HrmEmployeeChangeRecordController {

    @Resource
    private HrmEmployeeChangeRecordService changeRecordService;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;

    /**
     * 获取员工异动记录列表
     *
     * @param employeeId 员工 Id
     * @return 员工异动记录列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取员工异动记录列表")
    @Parameter(name = "employeeId", description = "员工 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<List<HrmEmployeeChangeRecordRespVO>> getEmployeeChangeRecordList(@RequestParam("employeeId") Long employeeId) {
        return success(buildEmployeeChangeRecordRespVOList(changeRecordService.getEmployeeChangeRecordListByEmployeeId(employeeId)));
    }

    /**
     * 构建员工异动记录响应列表
     *
     * @param changeRecords 异动记录列表
     * @return 员工异动记录响应列表
     */
    private List<HrmEmployeeChangeRecordRespVO> buildEmployeeChangeRecordRespVOList(List<HrmEmployeeChangeRecordDO> changeRecords) {
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSetByFlatMap(changeRecords, changeRecord -> Stream.of(changeRecord.getOldDeptId(), changeRecord.getNewDeptId())));
        Map<Long, HrmEmployeeDO> leaderEmployeeMap = employeeService.getEmployeeMap(convertSetByFlatMap(changeRecords, changeRecord -> Stream.of(changeRecord.getOldLeaderEmployeeId(), changeRecord.getNewLeaderEmployeeId())));
        return BeanUtils.toBean(changeRecords, HrmEmployeeChangeRecordRespVO.class, changeRecord -> {
            MapUtils.findAndThen(deptMap, changeRecord.getOldDeptId(), dept -> changeRecord.setOldDeptName(dept.getName()));
            MapUtils.findAndThen(deptMap, changeRecord.getNewDeptId(), dept -> changeRecord.setNewDeptName(dept.getName()));
            MapUtils.findAndThen(leaderEmployeeMap, changeRecord.getOldLeaderEmployeeId(), leader -> changeRecord.setOldLeaderEmployeeName(leader.getName()));
            MapUtils.findAndThen(leaderEmployeeMap, changeRecord.getNewLeaderEmployeeId(), leader -> changeRecord.setNewLeaderEmployeeName(leader.getName()));
        });
    }
}
