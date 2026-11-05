package com.frank.cloud.module.hrm.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.framework.ip.utils.AreaUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.enums.HrmEmployeeEntryStatusEnum;
import com.frank.cloud.module.enums.HrmEmployeeStatusEnum;
import com.frank.cloud.module.enums.HrmEmployeeStatusTabEnum;
import com.frank.cloud.module.enums.HrmEmployeeTypeEnum;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmEmployeeSalaryCardDO;
import com.frank.cloud.module.hrm.entity.HrmInsuranceEmployeeInfoDO;
import com.frank.cloud.module.hrm.entity.HrmRecruitChannelDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeCancelQuitReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeConfirmEntryReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeConvertToFullTimeReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeCreateFromUserReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeDemoteReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeDeptStatisticsRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeImportExcelVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeImportRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeListReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeNotifyRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeePageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeePromoteReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeQuitReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeRegularReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeRehireReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeStatusCountRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeTransferReqVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeSalaryCardService;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.frank.cloud.module.hrm.service.HrmInsuranceEmployeeInfoService;
import com.frank.cloud.module.hrm.service.HrmRecruitChannelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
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
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getFirst;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.sum;
import static com.frank.cloud.framework.common.util.date.LocalDateTimeUtils.getYearsBetween;

@Tag(name = "管理后台 - HRM 员工档案")
@RestController
@RequestMapping("/hrm/employee")
@Validated
public class HrmEmployeeController {

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private HrmRecruitChannelService recruitChannelService;

    @Resource
    private HrmInsuranceEmployeeInfoService insuranceEmployeeInfoService;

    @Resource
    private HrmEmployeeSalaryCardService employeeSalaryCardService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DeptApi deptApi;

    /**
     * 创建员工档案
     *
     * @param createReqVO 创建员工档案请求
     * @return 员工档案 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建员工档案")
    @PreAuthorize("@ss.hasPermission('hrm:employee:create')")
    public CommonResult<Long> createEmployee(@Valid @RequestBody HrmEmployeeSaveReqVO createReqVO) {
        return success(employeeService.createEmployee(createReqVO));
    }

    /**
     * 从未建档后台用户批量创建员工档案
     *
     * @param createReqVOList 创建员工档案请求列表
     * @return 员工档案 Ids
     */
    @PostMapping("/create-list")
    @Operation(summary = "从未建档后台用户批量创建员工档案")
    @PreAuthorize("@ss.hasPermission('hrm:employee:create')")
    public CommonResult<List<Long>> createEmployeeList(
            @RequestBody @NotEmpty(message = "待创建员工列表不能为空")
            @Size(max = 100, message = "单次最多创建 100 名员工")
            List<@Valid HrmEmployeeCreateFromUserReqVO> createReqVOList) {
        return success(employeeService.createEmployeeList(createReqVOList));
    }

    /**
     * 获取已经建立员工档案的后台用户 Ids
     *
     * @return 已经建立员工档案的后台用户 Ids
     */
    @GetMapping("/bound-user-id-list")
    @Operation(summary = "获取已经建立员工档案的后台用户 Ids")
    @PreAuthorize("@ss.hasPermission('hrm:employee:create')")
    public CommonResult<List<Long>> getBoundUserIdList() {
        return success(employeeService.getBoundUserIdList());
    }

    /**
     * 发送填写员工档案通知
     *
     * @param ids 员工 Ids
     * @return 发送结果
     */
    @PostMapping("/send-profile-fill-message")
    @Operation(summary = "发送填写员工档案通知")
    @Parameter(name = "ids", description = "员工 Ids", required = true, example = "1024, 1025")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<HrmEmployeeNotifyRespVO> sendEmployeeProfileFillMessage(
            @RequestParam("ids") @NotEmpty(message = "员工不能为空")
            @Size(max = 100, message = "单次最多通知 100 名员工") List<Long> ids) {
        return success(employeeService.sendEmployeeProfileFillMessage(ids));
    }

    /**
     * 更新员工档案
     *
     * @param updateReqVO 更新员工档案请求
     * @return 更新员工档案是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新员工档案")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> updateEmployee(@Valid @RequestBody HrmEmployeeSaveReqVO updateReqVO) {
        employeeService.updateEmployee(updateReqVO);
        return success(true);
    }

    /**
     * 删除员工档案
     *
     * @param id 员工档案 Id
     * @return 删除员工档案是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除员工档案")
    @Parameter(name = "id", description = "员工档案 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:delete')")
    public CommonResult<Boolean> deleteEmployee(@RequestParam("id") Long id) {
        employeeService.deleteEmployee(id);
        return success(true);
    }

    /**
     * 批量删除员工档案
     *
     * @param ids 员工档案 Ids
     * @return 批量删除员工档案是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除员工档案")
    @Parameter(name = "ids", description = "员工档案 Ids", required = true, example = "1024, 1025")
    @PreAuthorize("@ss.hasPermission('hrm:employee:delete')")
    public CommonResult<Boolean> deleteEmployeeList(@RequestParam("ids") @NotEmpty List<Long> ids) {
        employeeService.deleteEmployeeList(ids);
        return success(true);
    }

    /**
     * 获取员工档案
     *
     * @param id 员工档案 Id
     * @return 员工档案
     */
    @GetMapping("/get")
    @Operation(summary = "获取员工档案")
    @Parameter(name = "id", description = "员工档案 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<HrmEmployeeRespVO> getEmployee(@RequestParam("id") Long id) {
        return success(buildEmployeeRespVO(employeeService.getEmployee(id)));
    }

    /**
     * 确认员工入职
     *
     * @param reqVO 确认员工入职请求
     * @return 员工是否入职
     */
    @PutMapping("/confirm-entry")
    @Operation(summary = "确认员工入职")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> confirmEmployeeEntry(@Valid @RequestBody HrmEmployeeConfirmEntryReqVO reqVO) {
        employeeService.confirmEmployeeEntry(reqVO);
        return success(true);
    }

    /**
     * 办理离职员工再入职
     *
     * @param reqVO 员工再入职请求
     * @return 员工再入职是否成功
     */
    @PostMapping("/rehire")
    @Operation(summary = "办理离职员工再入职")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> rehireEmployee(@Valid @RequestBody HrmEmployeeRehireReqVO reqVO) {
        employeeService.rehireEmployee(reqVO);
        return success(true);
    }

    /**
     * 办理员工转正
     *
     * @param reqVO 员工转正请求
     * @return 员工转正是否成功
     */
    @PostMapping("/regular")
    @Operation(summary = "办理员工转正")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> regularEmployee(@Valid @RequestBody HrmEmployeeRegularReqVO reqVO) {
        employeeService.regularEmployee(reqVO);
        return success(true);
    }

    /**
     * 办理员工调岗
     *
     * @param reqVO 员工调岗请求
     * @return 员工调岗是否成功
     */
    @PostMapping("/transfer")
    @Operation(summary = "办理员工调岗")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> transferEmployee(@Valid @RequestBody HrmEmployeeTransferReqVO reqVO) {
        employeeService.transferEmployee(reqVO);
        return success(true);
    }

    /**
     * 办理员工晋升
     *
     * @param reqVO 员工晋升请求
     * @return 员工晋升是否成功
     */
    @PostMapping("/promote")
    @Operation(summary = "办理员工晋升")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> promoteEmployee(@Valid @RequestBody HrmEmployeePromoteReqVO reqVO) {
        employeeService.promoteEmployee(reqVO);
        return success(true);
    }

    /**
     * 办理员工降级
     *
     * @param reqVO 员工降级请求
     * @return 员工降级是否成功
     */
    @PostMapping("/demote")
    @Operation(summary = "办理员工降级")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> demoteEmployee(@Valid @RequestBody HrmEmployeeDemoteReqVO reqVO) {
        employeeService.demoteEmployee(reqVO);
        return success(true);
    }

    /**
     * 办理员工转为全职
     *
     * @param reqVO 员工转全职请求
     * @return 员工转为全职是否成功
     */
    @PostMapping("/convert-to-full-time")
    @Operation(summary = "办理员工转为全职")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> convertEmployeeToFullTime(@Valid @RequestBody HrmEmployeeConvertToFullTimeReqVO reqVO) {
        employeeService.convertEmployeeToFullTime(reqVO);
        return success(true);
    }

    /**
     * 办理员工离职
     *
     * @param reqVO 员工离职请求
     * @return 员工离职是否成功
     */
    @PostMapping("/quit")
    @Operation(summary = "办理员工离职")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> quitEmployee(@Valid @RequestBody HrmEmployeeQuitReqVO reqVO) {
        employeeService.quitEmployee(reqVO);
        return success(true);
    }

    /**
     * 取消员工离职
     *
     * @param reqVO 员工离职请求
     * @return 员工离职是否成功
     */
    @PutMapping("/cancel-quit")
    @Operation(summary = "取消员工离职")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> cancelEmployeeQuit(@Valid @RequestBody HrmEmployeeCancelQuitReqVO reqVO) {
        employeeService.cancelEmployeeQuit(reqVO);
        return success(true);
    }

    /**
     * 获取员工档案分页列表
     *
     * @param pageReqVO 员工档案分页请求
     * @return 员工档案分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取员工档案分页列表")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<PageResult<HrmEmployeeRespVO>> getEmployeePage(@Validated HrmEmployeePageReqVO pageReqVO) {
        PageResult<HrmEmployeeDO> pageResult = employeeService.getEmployeePage(pageReqVO);
        return success(new PageResult<>(buildEmployeeRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 获取员工列表
     *
     * @param ids 员工 Ids
     * @return 员工列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取员工列表", description = "用于表单回显已选员工")
    @Parameter(name = "ids", description = "员工 Ids", required = true, example = "[1024]")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<List<HrmEmployeeRespVO>> getEmployeeList(@RequestParam("ids") @NotEmpty List<Long> ids) {
        return success(buildEmployeeRespVOList(employeeService.getEmployeeListByIds(ids)));
    }

    /**
     * 获取员工精简分页列表
     *
     * @param pageReqVO 员工精简分页请求
     * @return 员工精简分页列表
     */
    @GetMapping("/simple-page")
    @Operation(summary = "获取员工精简分页列表", description = "只返回员工选择器需要的非敏感字段")
    public CommonResult<PageResult<HrmEmployeeRespVO>> getEmployeeSimplePage(@Validated HrmEmployeePageReqVO pageReqVO) {
        PageResult<HrmEmployeeDO> pageResult = employeeService.getEmployeePage(pageReqVO);
        return success(new PageResult<>(buildEmployeeSimpleRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 导出员工档案
     *
     * @param exportReqVO 导出员工档案请求
     * @param response    HttpServletResponse
     * @throws IOException IOException
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出员工档案")
    @PreAuthorize("@ss.hasPermission('hrm:employee:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportEmployee(@Validated HrmEmployeePageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<HrmEmployeeRespVO> list = buildEmployeeExportRespVOList(employeeService.getEmployeeList(BeanUtils.toBean(exportReqVO, HrmEmployeeListReqVO.class)));
        ExcelUtils.write(response, "员工档案.xlsx", "数据", HrmEmployeeRespVO.class, list);
    }

    /**
     * 获取员工档案导入模板
     *
     * @param response HttpServletResponse
     * @throws IOException IOException
     */
    @GetMapping("/get-import-template")
    @Operation(summary = "获取员工档案导入模板")
    @PreAuthorize("@ss.hasPermission('hrm:employee:import')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void importTemplate(HttpServletResponse response) throws IOException {
        List<HrmEmployeeImportExcelVO> list = Collections.singletonList(
                HrmEmployeeImportExcelVO.builder()
                        .name("张三").jobNumber("HRM001").mobile("15601691300")
                        .country("中国").nation("汉族").idType(5).idNumber("OTHER-19900101")
                        .sex(1).email("hrm@example.com").nativePlace("浙江杭州")
                        .birthday(LocalDateTime.of(1990, 1, 1, 0, 0))
                        .address("杭州市西湖区").highestEducation(8)
                        .deptId(1L).leaderJobNumber("HRM000")
                        .postName("Java 工程师").postLevel("P6")
                        .entryStatus(HrmEmployeeEntryStatusEnum.ACTIVE.getStatus())
                        .status(HrmEmployeeStatusEnum.REGULAR.getStatus())
                        .type(HrmEmployeeTypeEnum.FORMAL.getType()).probation(3)
                        .entryTime(LocalDateTime.of(2026, 7, 9, 9, 0))
                        .regularTime(LocalDateTime.of(2026, 10, 9, 9, 0))
                        .workCity("杭州").workAddress("西湖区").workDetailAddress("文三路")
                        .companyAgeStartTime(LocalDateTime.of(2026, 7, 9, 9, 0))
                        .userMobile("15601691301")
                        .bankCardNumber("622202600001").bankAreaId(330100).bankName("招商银行")
                        .bankBranchName("杭州高新支行").firstSocialSecurity(false)
                        .firstAccumulationFund(false).socialSecurityNumber("SB20260001")
                        .accumulationFundNumber("GJJ20260001")
                        .socialSecurityStartMonth(LocalDateTime.of(2026, 7, 1, 0, 0))
                        .schemeName("杭州标准参保方案")
                        .remark("示例员工").build()
        );
        ExcelUtils.write(response, "员工档案导入模板.xlsx", "员工列表", HrmEmployeeImportExcelVO.class, list);
    }

    /**
     * 导入员工档案
     *
     * @param file              员工档案（Excel 文件）
     * @param duplicateStrategy 重复员工处理策略
     * @return 员工档案导入响应
     * @throws Exception 导入员工档案异常
     */
    @PostMapping("/import")
    @Operation(summary = "导入员工档案")
    @Parameters({
            @Parameter(name = "file", description = "Excel 文件", required = true),
            @Parameter(name = "duplicateStrategy", description = "重复员工处理策略：1 跳过，2 覆盖，3 判失败", example = "3")
    })
    @PreAuthorize("@ss.hasPermission('hrm:employee:import')")
    @ApiAccessLog(operateType = OperateTypeEnum.IMPORT)
    public CommonResult<HrmEmployeeImportRespVO> importExcel(@RequestParam("file") MultipartFile file,
                                                             @RequestParam(value = "duplicateStrategy", required = false, defaultValue = "3") Integer duplicateStrategy)
            throws Exception {
        List<HrmEmployeeImportExcelVO> list = ExcelUtils.read(file, HrmEmployeeImportExcelVO.class);
        return success(employeeService.importEmployeeList(list, duplicateStrategy));
    }

    /**
     * 获取员工状态统计列表
     *
     * @param pageReqVO 员工状态统计请求
     * @return 员工状态统计列表
     */
    @GetMapping("/status-count")
    @Operation(summary = "获取员工状态统计")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<List<HrmEmployeeStatusCountRespVO>> getEmployeeStatusCount(@Validated HrmEmployeePageReqVO pageReqVO) {
        Map<Integer, Long> countMap = employeeService.getEmployeeStatusCount(pageReqVO);
        return success(convertList(Arrays.asList(HrmEmployeeStatusTabEnum.values()),
                status -> new HrmEmployeeStatusCountRespVO(status.getStatus(),
                        countMap.getOrDefault(status.getStatus(), 0L))));
    }

    /**
     * 获取员工部门统计
     *
     * @return 员工部门统计列表
     */
    @GetMapping("/dept-statistics")
    @Operation(summary = "获取员工部门统计")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<List<HrmEmployeeDeptStatisticsRespVO>> getEmployeeDeptStatistics() {
        Map<Long, Map<Integer, Long>> countMap = employeeService.getEmployeeCountMapByDeptAndType();
        return success(convertList(countMap.entrySet(), entry -> {
            Map<Integer, Long> typeCountMap = entry.getValue();
            long activeCount = sum(typeCountMap.values(), Long::longValue);
            return new HrmEmployeeDeptStatisticsRespVO(entry.getKey(), activeCount,
                    typeCountMap.getOrDefault(HrmEmployeeTypeEnum.FORMAL.getType(), 0L),
                    typeCountMap.getOrDefault(HrmEmployeeTypeEnum.INFORMAL.getType(), 0L));
        }));
    }

    /**
     * 构建员工档案
     *
     * @param employee 员工
     * @return 员工档案
     */
    private HrmEmployeeRespVO buildEmployeeRespVO(HrmEmployeeDO employee) {
        if (employee == null) {
            return null;
        }
        return getFirst(buildEmployeeRespVOList(Collections.singletonList(employee)));
    }

    /**
     * 构建员工档案列表
     *
     * @param list 员工列表
     * @return 员工档案列表
     */
    private List<HrmEmployeeRespVO> buildEmployeeRespVOList(List<HrmEmployeeDO> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        // 1.1 后台用户信息
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertSet(list, HrmEmployeeDO::getUserId));
        // 1.2 部门信息
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(list, HrmEmployeeDO::getDeptId));
        // 1.3 直属上级员工信息
        Map<Long, HrmEmployeeDO> leaderEmployeeMap = employeeService.getEmployeeMap(convertSet(list, HrmEmployeeDO::getLeaderEmployeeId));
        // 1.4 招聘渠道信息
        Map<Long, HrmRecruitChannelDO> channelMap = recruitChannelService.getRecruitChannelMap(convertSet(list, HrmEmployeeDO::getChannelId));
        // 1.5 工资卡和社保资料
        Set<Long> employeeIds = convertSet(list, HrmEmployeeDO::getId);
        Map<Long, HrmEmployeeSalaryCardDO> salaryCardMap = employeeSalaryCardService.getSalaryCardMap(employeeIds);
        Map<Long, HrmInsuranceEmployeeInfoDO> insuranceEmployeeInfoMap = insuranceEmployeeInfoService.getInsuranceEmployeeInfoMap(employeeIds);

        // 2. 拼接响应
        LocalDate today = LocalDate.now();
        return BeanUtils.toBean(list, HrmEmployeeRespVO.class, vo -> {
            MapUtils.findAndThen(userMap, vo.getUserId(), user -> vo.setUserNickname(user.getNickname()));
            MapUtils.findAndThen(deptMap, vo.getDeptId(), dept -> vo.setDeptName(dept.getName()));
            MapUtils.findAndThen(leaderEmployeeMap, vo.getLeaderEmployeeId(), leader -> vo.setLeaderEmployeeName(leader.getName()));
            MapUtils.findAndThen(channelMap, vo.getChannelId(), channel -> vo.setChannelName(channel.getName()));
            MapUtils.findAndThen(salaryCardMap, vo.getId(), salaryCard -> vo
                    .setSalaryCardNumber(salaryCard.getBankCardNumber())
                    .setSalaryCardAreaId(salaryCard.getBankAreaId())
                    .setSalaryCardAreaName(AreaUtils.format(salaryCard.getBankAreaId()))
                    .setSalaryCardBankName(salaryCard.getBankName())
                    .setSalaryCardBankBranchName(salaryCard.getBankBranchName()));
            MapUtils.findAndThen(insuranceEmployeeInfoMap, vo.getId(), socialSecurity -> vo
                    .setSocialSecurityNumber(socialSecurity.getSocialSecurityNumber())
                    .setAccumulationFundNumber(socialSecurity.getAccumulationFundNumber()));
            if (vo.getBirthday() != null) {
                vo.setAge(getYearsBetween(vo.getBirthday().toLocalDate(), today));
            }
            if (vo.getCompanyAgeStartTime() != null) {
                vo.setCompanyAge(getYearsBetween(vo.getCompanyAgeStartTime().toLocalDate(), today));
            }
        });
    }

    /**
     * 构建员工精简分页列表
     *
     * @param list 员工列表
     * @return 员工精简档案列表
     */
    private List<HrmEmployeeRespVO> buildEmployeeSimpleRespVOList(List<HrmEmployeeDO> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        // 1. 查询部门和直属上级信息
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(list, HrmEmployeeDO::getDeptId));
        Map<Long, HrmEmployeeDO> leaderEmployeeMap = employeeService.getEmployeeMap(convertSet(list, HrmEmployeeDO::getLeaderEmployeeId));

        // 2. 拼接精简响应
        return convertList(list, employee -> {
            HrmEmployeeRespVO vo = new HrmEmployeeRespVO()
                    .setId(employee.getId()).setName(employee.getName())
                    .setJobNumber(employee.getJobNumber()).setMobile(employee.getMobile())
                    .setDeptId(employee.getDeptId()).setLeaderEmployeeId(employee.getLeaderEmployeeId())
                    .setPostName(employee.getPostName()).setPostLevel(employee.getPostLevel())
                    .setEntryStatus(employee.getEntryStatus()).setStatus(employee.getStatus());
            MapUtils.findAndThen(deptMap, employee.getDeptId(), dept -> vo.setDeptName(dept.getName()));
            MapUtils.findAndThen(leaderEmployeeMap, employee.getLeaderEmployeeId(), leader -> vo.setLeaderEmployeeName(leader.getName()));
            return vo;
        });
    }

    /**
     * 构建导出员工档案列表
     *
     * @param list 员工档案列表
     * @return 导出员工档案列表
     */
    private List<HrmEmployeeRespVO> buildEmployeeExportRespVOList(List<HrmEmployeeDO> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        // 1. 查询导出展示信息，不加载工资卡和社保等敏感聚合
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertSet(list, HrmEmployeeDO::getUserId));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(list, HrmEmployeeDO::getDeptId));
        Map<Long, HrmEmployeeDO> leaderEmployeeMap = employeeService.getEmployeeMap(convertSet(list, HrmEmployeeDO::getLeaderEmployeeId));
        Map<Long, HrmRecruitChannelDO> channelMap = recruitChannelService.getRecruitChannelMap(convertSet(list, HrmEmployeeDO::getChannelId));

        // 2. 拼接安全导出字段
        return convertList(list, employee -> {
            HrmEmployeeRespVO vo = new HrmEmployeeRespVO()
                    .setId(employee.getId()).setName(employee.getName())
                    .setJobNumber(employee.getJobNumber()).setMobile(employee.getMobile())
                    .setPostName(employee.getPostName()).setPostLevel(employee.getPostLevel())
                    .setEntryStatus(employee.getEntryStatus()).setStatus(employee.getStatus()).setType(employee.getType())
                    .setEntryTime(employee.getEntryTime()).setRegularTime(employee.getRegularTime())
                    .setLeaveTime(employee.getLeaveTime())
                    .setWorkCity(employee.getWorkCity()).setWorkAddress(employee.getWorkAddress());
            MapUtils.findAndThen(userMap, employee.getUserId(), user -> vo.setUserNickname(user.getNickname()));
            MapUtils.findAndThen(deptMap, employee.getDeptId(), dept -> vo.setDeptName(dept.getName()));
            MapUtils.findAndThen(leaderEmployeeMap, employee.getLeaderEmployeeId(), leader -> vo.setLeaderEmployeeName(leader.getName()));
            MapUtils.findAndThen(channelMap, employee.getChannelId(), channel -> vo.setChannelName(channel.getName()));
            return vo;
        });
    }
}
