package com.frank.cloud.module.hrm.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.ip.utils.AreaUtils;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.enums.HrmInsuranceProjectTypeEnum;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmInsuranceEmployeeInfoDO;
import com.frank.cloud.module.hrm.entity.HrmInsuranceMonthEmployeeRecordDO;
import com.frank.cloud.module.hrm.entity.HrmInsuranceSchemeDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceMonthEmployeeProjectRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceMonthEmployeeRecordCreateListReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceMonthEmployeeRecordPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceMonthEmployeeRecordRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceMonthEmployeeRecordStopListReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceMonthEmployeeRecordUpdateReqVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.frank.cloud.module.hrm.service.HrmInsuranceEmployeeInfoService;
import com.frank.cloud.module.hrm.service.HrmInsuranceMonthEmployeeRecordService;
import com.frank.cloud.module.hrm.service.HrmInsuranceSchemeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getFirst;

@Tag(name = "管理后台 - HRM 员工月度社保")
@RestController
@RequestMapping("/hrm/insurance/month-employee-record")
@Validated
public class HrmInsuranceMonthEmployeeRecordController {

    @Resource
    private HrmInsuranceMonthEmployeeRecordService monthEmployeeRecordService;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private HrmInsuranceEmployeeInfoService insuranceEmployeeInfoService;

    @Resource
    private HrmInsuranceSchemeService insuranceSchemeService;

    @Resource
    private DeptApi deptApi;

    /**
     * 获取员工月度社保分页列表
     *
     * @param reqVO 员工月度社保分页请求
     * @return 员工月度社保分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取员工月度社保分页列表")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:month-record:query')")
    public CommonResult<PageResult<HrmInsuranceMonthEmployeeRecordRespVO>> getMonthEmployeeRecordPage(@Valid HrmInsuranceMonthEmployeeRecordPageReqVO reqVO) {
        PageResult<HrmInsuranceMonthEmployeeRecordDO> pageResult = monthEmployeeRecordService.getMonthEmployeeRecordPage(reqVO);
        return success(new PageResult<>(buildMonthEmployeeRecordRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 获取员工月度社保详情
     *
     * @param id 员工月度社保记录 Id
     * @return 员工月度社保详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取员工月度社保详情")
    @Parameter(name = "id", description = "员工月度社保记录 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:month-record:query')")
    public CommonResult<HrmInsuranceMonthEmployeeRecordRespVO> getMonthEmployeeRecord(@RequestParam("id") Long id) {
        HrmInsuranceMonthEmployeeRecordDO employeeRecord = monthEmployeeRecordService.getMonthEmployeeRecord(id);
        if (employeeRecord == null) {
            return success(null);
        }
        return success(CollUtil.getFirst(buildMonthEmployeeRecordRespVOList(Collections.singletonList(employeeRecord))));
    }

    /**
     * 修改员工月度参保项目
     *
     * @param reqVO 员工月度参保项目修改请求
     * @return 修改是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改员工月度参保项目")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:month-record:update')")
    public CommonResult<Boolean> updateMonthEmployeeRecord(@Valid @RequestBody HrmInsuranceMonthEmployeeRecordUpdateReqVO reqVO) {
        monthEmployeeRecordService.updateMonthEmployeeRecord(reqVO);
        return success(true);
    }

    /**
     * 批量停止员工参保
     *
     * @param reqVO 停止员工参保请求
     * @return 批量停止是否成功
     */
    @PutMapping("/stop-list")
    @Operation(summary = "批量停止员工参保")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:month-record:update')")
    public CommonResult<Boolean> stopMonthEmployeeRecordList(@Valid @RequestBody HrmInsuranceMonthEmployeeRecordStopListReqVO reqVO) {
        monthEmployeeRecordService.stopMonthEmployeeRecordList(reqVO.getIds());
        return success(true);
    }

    /**
     * 添加参保人员
     *
     * @param reqVO 添加参保人员请求
     * @return 参保人员 Id
     */
    @PostMapping("/create-list")
    @Operation(summary = "添加参保人员")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:month-record:update')")
    public CommonResult<Boolean> createMonthEmployeeRecordList(@Valid @RequestBody HrmInsuranceMonthEmployeeRecordCreateListReqVO reqVO) {
        monthEmployeeRecordService.createMonthEmployeeRecordList(reqVO);
        return success(true);
    }

    /**
     * 获取本月未参保员工
     *
     * @param monthRecordId 社保表 Id
     * @return 未参保员工列表
     */
    @GetMapping("/uninsured-employee-list")
    @Operation(summary = "获取本月未参保员工")
    @Parameter(name = "monthRecordId", description = "社保表 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:insurance:month-record:query')")
    public CommonResult<List<HrmEmployeeRespVO>> getUninsuredEmployeeList(@RequestParam("monthRecordId") Long monthRecordId) {
        List<HrmEmployeeDO> employees = monthEmployeeRecordService.getUninsuredEmployeeList(monthRecordId);
        return success(BeanUtils.toBean(employees, HrmEmployeeRespVO.class));
    }

    /**
     * 构建员工月度社保分页响应
     *
     * @param employeeRecords 员工月度社保记录列表
     * @return 员工月度社保分页响应
     */
    private List<HrmInsuranceMonthEmployeeRecordRespVO> buildMonthEmployeeRecordRespVOList(List<HrmInsuranceMonthEmployeeRecordDO> employeeRecords) {
        if (CollUtil.isEmpty(employeeRecords)) {
            return Collections.emptyList();
        }

        // 1.1 批量查询员工和部门
        Set<Long> employeeIds = convertSet(employeeRecords, HrmInsuranceMonthEmployeeRecordDO::getEmployeeId);
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeIds);
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(employeeMap.values(), HrmEmployeeDO::getDeptId));
        // 1.2 批量查询社保方案和员工社保资料
        Map<Long, HrmInsuranceSchemeDO> schemeMap = convertMap(insuranceSchemeService.getSchemeListByIds(
                convertSet(employeeRecords, HrmInsuranceMonthEmployeeRecordDO::getSchemeId)), HrmInsuranceSchemeDO::getId);
        Map<Long, HrmInsuranceEmployeeInfoDO> insuranceEmployeeInfoMap = insuranceEmployeeInfoService.getInsuranceEmployeeInfoMap(employeeIds);
        Map<Long, List<HrmInsuranceMonthEmployeeRecordDO.Project>> projectMap = convertMap(employeeRecords, HrmInsuranceMonthEmployeeRecordDO::getId,
                record -> record.getProjects() == null ? Collections.emptyList() : record.getProjects());

        // 2. 拼接响应
        List<HrmInsuranceMonthEmployeeRecordRespVO> respVOs = BeanUtils.toBean(employeeRecords, HrmInsuranceMonthEmployeeRecordRespVO.class);
        for (HrmInsuranceMonthEmployeeRecordRespVO respVO : respVOs) {
            MapUtils.findAndThen(employeeMap, respVO.getEmployeeId(), employee -> {
                respVO.setEmployeeName(employee.getName()).setJobNumber(employee.getJobNumber())
                        .setMobile(employee.getMobile()).setIdNumber(employee.getIdNumber())
                        .setSex(employee.getSex()).setAge(employee.getAge())
                        .setDeptId(employee.getDeptId()).setPostName(employee.getPostName())
                        .setEntryStatus(employee.getEntryStatus()).setEmployeeStatus(employee.getStatus())
                        .setEntryTime(employee.getEntryTime());
                MapUtils.findAndThen(deptMap, employee.getDeptId(), dept -> respVO.setDeptName(dept.getName()));
            });
            MapUtils.findAndThen(schemeMap, respVO.getSchemeId(), scheme -> {
                respVO.setSchemeName(scheme.getName()).setAreaId(scheme.getAreaId())
                        .setAreaName(AreaUtils.format(scheme.getAreaId()))
                        .setHouseType(scheme.getHouseholdType()).setSchemeType(scheme.getType());
            });
            MapUtils.findAndThen(insuranceEmployeeInfoMap, respVO.getEmployeeId(), insuranceEmployeeInfo -> {
                respVO.setSocialSecurityNumber(insuranceEmployeeInfo.getSocialSecurityNumber()).setAccumulationFundNumber(insuranceEmployeeInfo.getAccumulationFundNumber());
            });
            List<HrmInsuranceMonthEmployeeProjectRespVO> projects = BeanUtils.toBean(projectMap.getOrDefault(respVO.getId(), Collections.emptyList()),
                    HrmInsuranceMonthEmployeeProjectRespVO.class);
            respVO.setSocialSecurityProjectList(convertList(projects, project -> project,
                    project -> HrmInsuranceProjectTypeEnum.isSocialSecurity(project.getType())));
            respVO.setProvidentFundProjectList(convertList(projects, project -> project,
                    project -> HrmInsuranceProjectTypeEnum.isProvidentFund(project.getType())));
        }
        return respVOs;
    }
}
