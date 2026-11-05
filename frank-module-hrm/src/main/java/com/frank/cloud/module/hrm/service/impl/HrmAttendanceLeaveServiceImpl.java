package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.BpmProcessInstanceApi;
import com.frank.cloud.module.api.dto.BpmProcessInstanceCreateReqDTO;
import com.frank.cloud.module.enums.BpmProcessInstanceStatusEnum;
import com.frank.cloud.module.hrm.entity.HrmAttendanceLeaveDO;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceLeaveCancelReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceLeaveCreateReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceLeavePageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeListReqVO;
import com.frank.cloud.module.hrm.mapper.HrmAttendanceLeaveMapper;
import com.frank.cloud.module.hrm.service.HrmAttendanceLeaveService;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ATTENDANCE_LEAVE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ATTENDANCE_LEAVE_STATUS_INVALID;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ATTENDANCE_LEAVE_TIME_CONFLICT;

@Service
@Validated
public class HrmAttendanceLeaveServiceImpl implements HrmAttendanceLeaveService {

    public static final String LEAVE_PROCESS_KEY = "hrm_attendance_leave";

    @Resource
    private HrmAttendanceLeaveMapper attendanceLeaveMapper;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private BpmProcessInstanceApi processInstanceApi;

    /**
     * 发起员工请假申请
     *
     * @param userId 用户 Id
     * @param reqVO  请假申请信息
     * @return 请假记录 Id
     */
    @Override
    @SuppressWarnings("ExtractMethodRecommender")
    @Transactional(rollbackFor = Exception.class)
    public Long createLeave(Long userId, HrmAttendanceLeaveCreateReqVO reqVO) {
        // 1.1 校验当前用户已关联员工
        HrmEmployeeDO employee = employeeService.validateEmployeeBySelf(userId);
        // 1.2 锁定员工，避免同一员工并发创建重叠请假
        employeeService.validateEmployeeExistsForUpdate(employee.getId());
        // 1.3 校验请假时间未与审批中、已通过的申请重叠
        Long conflictCount = attendanceLeaveMapper.selectCountByEmployeeIdAndTimeRangeAndApprovalStatusIn(
                employee.getId(), new LocalDateTime[]{reqVO.getStartTime(), reqVO.getEndTime()},
                Arrays.asList(BpmProcessInstanceStatusEnum.RUNNING.getStatus(), BpmProcessInstanceStatusEnum.APPROVE.getStatus()));
        if (conflictCount > 0) {
            throw exception(ATTENDANCE_LEAVE_TIME_CONFLICT);
        }

        // 2. 创建请假记录
        HrmAttendanceLeaveDO attendanceLeave = BeanUtils.toBean(reqVO, HrmAttendanceLeaveDO.class)
                .setEmployeeId(employee.getId()).setApprovalStatus(BpmProcessInstanceStatusEnum.RUNNING.getStatus());
        attendanceLeaveMapper.insert(attendanceLeave);

        // 3. 构建流程变量并发起审批流程
        Map<String, Object> variables = new HashMap<>();
        variables.put("employeeDeptId", employee.getDeptId());
        variables.put("employeeId", employee.getId());
        variables.put("employeeName", employee.getName());
        variables.put("leaveType", reqVO.getType());
        variables.put("startTime", reqVO.getStartTime().toString());
        variables.put("endTime", reqVO.getEndTime().toString());
        variables.put("day", reqVO.getDay());
        variables.put("reason", reqVO.getReason());
        BpmProcessInstanceCreateReqDTO processInstanceCreateReqDTO = new BpmProcessInstanceCreateReqDTO();
        processInstanceCreateReqDTO.setProcessDefinitionKey(LEAVE_PROCESS_KEY);
        processInstanceCreateReqDTO.setBusinessKey(String.valueOf(attendanceLeave.getId()));
        processInstanceCreateReqDTO.setVariables(variables);
        String processInstanceId = processInstanceApi.createProcessInstance(userId, processInstanceCreateReqDTO).getCheckedData();
        attendanceLeaveMapper.updateById(new HrmAttendanceLeaveDO().setId(attendanceLeave.getId()).setProcessInstanceId(processInstanceId));
        return attendanceLeave.getId();
    }

    /**
     * 取消员工请假申请
     *
     * @param userId 用户 Id
     * @param reqVO  取消申请信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void cancelLeave(Long userId, HrmAttendanceLeaveCancelReqVO reqVO) {
        // 1. 校验请假申请属于当前员工，且处于审批中
        HrmEmployeeDO employee = employeeService.validateEmployeeBySelf(userId);
        HrmAttendanceLeaveDO attendanceLeave = validateAttendanceLeaveExists(reqVO.getId());
        if (ObjUtil.notEqual(attendanceLeave.getEmployeeId(), employee.getId())) {
            throw exception(ATTENDANCE_LEAVE_NOT_EXISTS);
        }
        if (ObjUtil.notEqual(attendanceLeave.getApprovalStatus(), BpmProcessInstanceStatusEnum.RUNNING.getStatus())
                || StrUtil.isBlank(attendanceLeave.getProcessInstanceId())) {
            throw exception(ATTENDANCE_LEAVE_STATUS_INVALID);
        }

        // 2. 取消审批流程并更新请假审批状态
        processInstanceApi.cancelProcessInstanceByStartUser(userId, attendanceLeave.getProcessInstanceId(), reqVO.getReason()).checkError();
        updateLeaveApprovalStatus(attendanceLeave.getId(), attendanceLeave.getProcessInstanceId(),
                BpmProcessInstanceStatusEnum.CANCEL.getStatus(), reqVO.getReason());
    }

    /**
     * 获取当前员工的请假列表
     *
     * @param userId 用户 Id
     * @return 请假列表
     */
    @Override
    public List<HrmAttendanceLeaveDO> getMyAttendanceLeaveList(Long userId) {
        return attendanceLeaveMapper.selectListByEmployeeId(employeeService.validateEmployeeBySelf(userId).getId());
    }

    /**
     * 获取请假详情
     *
     * @param id 请假记录 Id
     * @return 请假详情
     */
    @Override
    public HrmAttendanceLeaveDO getAttendanceLeave(Long id) {
        return attendanceLeaveMapper.selectById(id);
    }

    /**
     * 获取请假分页列表
     *
     * @param reqVO 请假分页请求
     * @return 请假分页列表
     */
    @Override
    public PageResult<HrmAttendanceLeaveDO> getAttendanceLeavePage(HrmAttendanceLeavePageReqVO reqVO) {
        // 1. 解析员工筛选条件
        Collection<Long> employeeIds = resolveEmployeeIds(reqVO.getEmployeeId(), reqVO.getDeptIds(), reqVO.getEmployeeKeyword());
        if (employeeIds != null && CollUtil.isEmpty(employeeIds)) {
            return PageResult.empty();
        }
        reqVO.setEmployeeIds(employeeIds);

        // 2. 查询请假分页
        return attendanceLeaveMapper.selectPage(reqVO);
    }

    /**
     * 获取请假列表
     *
     * @param reqVO 查询条件
     * @return 请假列表
     */
    @Override
    public List<HrmAttendanceLeaveDO> getAttendanceLeaveList(HrmAttendanceLeavePageReqVO reqVO) {
        // 1. 解析员工筛选条件
        Collection<Long> employeeIds = resolveEmployeeIds(reqVO.getEmployeeId(), reqVO.getDeptIds(), reqVO.getEmployeeKeyword());
        if (employeeIds != null && CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        reqVO.setEmployeeIds(employeeIds);

        // 2. 查询请假列表
        return attendanceLeaveMapper.selectList(reqVO);
    }

    /**
     * 获取指定员工的请假列表
     *
     * @param employeeId 员工 Id
     * @return 请假列表
     */
    @Override
    public List<HrmAttendanceLeaveDO> getAttendanceLeaveListByEmployeeId(Long employeeId) {
        return attendanceLeaveMapper.selectListByEmployeeId(employeeId);
    }

    /**
     * 获取指定员工已生效的请假列表
     *
     * @param employeeId 员工 Id
     * @return 请假列表
     */
    @Override
    public List<HrmAttendanceLeaveDO> getEffectiveAttendanceLeaveListByEmployeeId(Long employeeId) {
        return attendanceLeaveMapper.selectListByEmployeeIdAndApprovalStatus(employeeId, BpmProcessInstanceStatusEnum.APPROVE.getStatus());
    }

    /**
     * 获取指定员工在时间范围内已生效的请假列表
     *
     * @param employeeIds 员工  Ids
     * @param leaveTimes  时间闭区间
     * @return 请假列表
     */
    @Override
    public List<HrmAttendanceLeaveDO> getEffectiveAttendanceLeaveListByEmployeeIdsAndTimeRange(
            Collection<Long> employeeIds, LocalDateTime[] leaveTimes) {
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        return attendanceLeaveMapper.selectListByEmployeeIdsAndTimeRangeAndApprovalStatus(employeeIds, leaveTimes, BpmProcessInstanceStatusEnum.APPROVE.getStatus());
    }

    /**
     * 更新请假审批状态
     *
     * @param id                请假记录 Id
     * @param processInstanceId 流程实例 Id
     * @param status            审批状态
     * @param reason            审批原因
     */
    @Override
    public void updateLeaveApprovalStatus(Long id, String processInstanceId, Integer status, String reason) {
        // 1. 仅处理当前审批流程的结束状态
        if (!BpmProcessInstanceStatusEnum.isProcessEndStatus(status)) {
            return;
        }
        HrmAttendanceLeaveDO attendanceLeave = validateAttendanceLeaveExists(id);
        if ((attendanceLeave.getProcessInstanceId() != null
                && ObjUtil.notEqual(attendanceLeave.getProcessInstanceId(), processInstanceId))
                || ObjUtil.notEqual(attendanceLeave.getApprovalStatus(), BpmProcessInstanceStatusEnum.RUNNING.getStatus())) {
            return;
        }

        // 2. 仅允许当前审批中的流程写入一次终态
        attendanceLeaveMapper.updateApprovalResultByIdAndProcessInstanceIdAndApprovalStatus(id, processInstanceId,
                BpmProcessInstanceStatusEnum.RUNNING.getStatus(), new HrmAttendanceLeaveDO().setProcessInstanceId(processInstanceId)
                        .setApprovalStatus(status).setApprovalTime(LocalDateTime.now()).setApprovalReason(reason));
    }

    /**
     * 校验请假记录是否存在
     *
     * @param id 请假记录 Id
     * @return 请假记录
     */
    private HrmAttendanceLeaveDO validateAttendanceLeaveExists(Long id) {
        HrmAttendanceLeaveDO attendanceLeave = attendanceLeaveMapper.selectById(id);
        if (attendanceLeave == null) {
            throw exception(ATTENDANCE_LEAVE_NOT_EXISTS);
        }
        return attendanceLeave;
    }

    /**
     * 解析员工 Ids
     *
     * @param employeeId      员工 Id
     * @param deptIds         部门 Ids
     * @param employeeKeyword 员工关键字
     * @return 员工 Ids
     */
    private Collection<Long> resolveEmployeeIds(Long employeeId, List<Long> deptIds, String employeeKeyword) {
        if (employeeId == null && CollUtil.isEmpty(deptIds) && StrUtil.isBlank(employeeKeyword)) {
            return null;
        }
        HrmEmployeeListReqVO employeeReqVO = new HrmEmployeeListReqVO()
                .setIds(employeeId == null ? null : Collections.singletonList(employeeId))
                .setSearch(employeeKeyword).setDeptIds(deptIds);
        return convertList(employeeService.getEmployeeList(employeeReqVO), HrmEmployeeDO::getId);
    }
}
