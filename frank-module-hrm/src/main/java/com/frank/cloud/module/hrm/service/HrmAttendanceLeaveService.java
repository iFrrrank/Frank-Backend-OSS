package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmAttendanceLeaveDO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceLeaveCancelReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceLeaveCreateReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceLeavePageReqVO;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface HrmAttendanceLeaveService {

    /**
     * 发起员工请假申请
     *
     * @param userId 用户 Id
     * @param reqVO  请假申请信息
     * @return 请假记录 Id
     */
    Long createLeave(Long userId, HrmAttendanceLeaveCreateReqVO reqVO);

    /**
     * 取消员工请假申请
     *
     * @param userId 用户 Id
     * @param reqVO  取消申请信息
     */
    void cancelLeave(Long userId, HrmAttendanceLeaveCancelReqVO reqVO);

    /**
     * 获取当前员工的请假列表
     *
     * @param userId 用户 Id
     * @return 请假列表
     */
    List<HrmAttendanceLeaveDO> getMyAttendanceLeaveList(Long userId);

    /**
     * 获取请假详情
     *
     * @param id 请假记录 Id
     * @return 请假详情
     */
    HrmAttendanceLeaveDO getAttendanceLeave(Long id);

    /**
     * 获取请假分页列表
     *
     * @param reqVO 请假分页请求
     * @return 请假分页列表
     */
    PageResult<HrmAttendanceLeaveDO> getAttendanceLeavePage(HrmAttendanceLeavePageReqVO reqVO);

    /**
     * 获取请假列表
     *
     * @param reqVO 查询条件
     * @return 请假列表
     */
    List<HrmAttendanceLeaveDO> getAttendanceLeaveList(HrmAttendanceLeavePageReqVO reqVO);

    /**
     * 获取指定员工的请假列表
     *
     * @param employeeId 员工 Id
     * @return 请假列表
     */
    List<HrmAttendanceLeaveDO> getAttendanceLeaveListByEmployeeId(Long employeeId);

    /**
     * 获取指定员工已生效的请假列表
     *
     * @param employeeId 员工 Id
     * @return 请假列表
     */
    List<HrmAttendanceLeaveDO> getEffectiveAttendanceLeaveListByEmployeeId(Long employeeId);

    /**
     * 获取指定员工在时间范围内已生效的请假列表
     *
     * @param employeeIds 员工  Ids
     * @param leaveTimes  时间闭区间
     * @return 请假列表
     */
    List<HrmAttendanceLeaveDO> getEffectiveAttendanceLeaveListByEmployeeIdsAndTimeRange(Collection<Long> employeeIds, LocalDateTime[] leaveTimes);

    /**
     * 更新请假审批状态
     *
     * @param id                请假记录 Id
     * @param processInstanceId 流程实例 Id
     * @param status            审批状态
     * @param reason            审批原因
     */
    void updateLeaveApprovalStatus(Long id, String processInstanceId, Integer status, String reason);
}
