package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.hrm.entity.HrmAttendanceGroupDO;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceGroupPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceGroupRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceGroupSaveReqVO;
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
import javax.validation.Valid;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSetByFlatMap;


@Tag(name = "管理后台 - HRM 考勤组")
@RestController
@RequestMapping("/hrm/attendance/group")
@Validated
public class HrmAttendanceGroupController {

    @Resource
    private HrmAttendanceGroupService attendanceGroupService;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;

    /**
     * 创建考勤组
     *
     * @param createReqVO 创建考勤组请求
     * @return 考勤组 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建考勤组")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:group:create')")
    public CommonResult<Long> createAttendanceGroup(@Valid @RequestBody HrmAttendanceGroupSaveReqVO createReqVO) {
        return success(attendanceGroupService.createAttendanceGroup(createReqVO));
    }

    /**
     * 修改考勤组
     *
     * @param updateReqVO 修改考勤组请求
     * @return 修改是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改考勤组")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:group:update')")
    public CommonResult<Boolean> updateAttendanceGroup(@Valid @RequestBody HrmAttendanceGroupSaveReqVO updateReqVO) {
        attendanceGroupService.updateAttendanceGroup(updateReqVO);
        return success(true);
    }

    /**
     * 删除考勤组
     *
     * @param id 考勤组 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除考勤组")
    @Parameter(name = "id", description = "考勤组 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:group:delete')")
    public CommonResult<Boolean> deleteAttendanceGroup(@RequestParam("id") Long id) {
        attendanceGroupService.deleteAttendanceGroup(id);
        return success(true);
    }

    /**
     * 获取考勤组
     *
     * @param id 考勤组 Id
     * @return 考勤组详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取考勤组")
    @Parameter(name = "id", description = "考勤组 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:group:query')")
    public CommonResult<HrmAttendanceGroupRespVO> getAttendanceGroup(@RequestParam("id") Long id) {
        return success(buildAttendanceGroupRespVO(attendanceGroupService.getAttendanceGroup(id)));
    }

    /**
     * 获取员工所在考勤组
     *
     * @param employeeId 员工 Id
     * @return 员工所在考勤组
     */
    @GetMapping("/my")
    @Operation(summary = "获取员工所在考勤组")
    @Parameter(name = "employeeId", description = "员工 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:group:query')")
    public CommonResult<HrmAttendanceGroupRespVO> getMyAttendanceGroup(@RequestParam("employeeId") Long employeeId) {
        return success(buildAttendanceGroupRespVO(attendanceGroupService.getMyAttendanceGroup(employeeId)));
    }

    /**
     * 获取考勤组分页列表
     *
     * @param pageReqVO 考勤组分页请求
     * @return 考勤组分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取考勤组分页列表")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:group:query')")
    public CommonResult<PageResult<HrmAttendanceGroupRespVO>> getAttendanceGroupPage(@Validated HrmAttendanceGroupPageReqVO pageReqVO) {
        PageResult<HrmAttendanceGroupDO> pageResult = attendanceGroupService.getAttendanceGroupPage(pageReqVO);
        return success(new PageResult<>(buildAttendanceGroupRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 获取考勤组精简列表
     *
     * @return 考勤组精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取考勤组精简列表")
    @PreAuthorize("@ss.hasPermission('hrm:attendance:group:query')")
    public CommonResult<List<HrmAttendanceGroupRespVO>> getAttendanceGroupSimpleList() {
        return success(convertList(attendanceGroupService.getAttendanceGroupList(), group ->
                new HrmAttendanceGroupRespVO().setId(group.getId()).setName(group.getName())));
    }

    /**
     * 构建考勤组 Response VO
     *
     * @param group 考勤组
     * @return 考勤组 Response VO
     */
    private HrmAttendanceGroupRespVO buildAttendanceGroupRespVO(HrmAttendanceGroupDO group) {
        if (group == null) {
            return null;
        }
        return buildAttendanceGroupRespVOList(Collections.singletonList(group)).get(0);
    }

    /**
     * 构建考勤组 Response VO 列表
     *
     * @param list 考勤组列表
     * @return 考勤组 Response VO 列表
     */
    private List<HrmAttendanceGroupRespVO> buildAttendanceGroupRespVOList(List<HrmAttendanceGroupDO> list) {
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSetByFlatMap(list, HrmAttendanceGroupDO::getDeptIds, Collection::stream));
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(convertSetByFlatMap(list, HrmAttendanceGroupDO::getEmployeeIds, Collection::stream));
        return convertList(list, group -> BeanUtils.toBean(group, HrmAttendanceGroupRespVO.class)
                .setDeptNames(convertList(group.getDeptIds(), deptId -> deptMap.containsKey(deptId) ? deptMap.get(deptId).getName() : null))
                .setEmployeeNames(convertList(group.getEmployeeIds(), employeeId ->
                        employeeMap.containsKey(employeeId) ? employeeMap.get(employeeId).getName() : null)));
    }
}
