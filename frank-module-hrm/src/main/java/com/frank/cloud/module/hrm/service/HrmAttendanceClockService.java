package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmAttendanceClockDO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceClockPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceClockSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPortalAttendanceClockCreateReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPortalAttendanceClockDetailRespVO;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface HrmAttendanceClockService {

    /**
     * 创建打卡记录
     *
     * @param createReqVO 创建打卡记录请求
     * @return 打卡记录 Id
     */
    Long createAttendanceClock(HrmAttendanceClockSaveReqVO createReqVO);

    /**
     * 获取员工端当前打卡详情
     *
     * @param userId 登录用户 Id
     * @return 打卡详情
     */
    HrmPortalAttendanceClockDetailRespVO getMyAttendanceClockDetail(Long userId);

    /**
     * 员工端手机打卡
     *
     * @param userId      登录用户 Id
     * @param createReqVO 打卡请求
     * @return 打卡记录 Id
     */
    Long createMyAttendanceClock(Long userId, HrmPortalAttendanceClockCreateReqVO createReqVO);

    /**
     * 修改打卡记录
     *
     * @param updateReqVO 修改打卡记录请求
     */
    void updateAttendanceClock(HrmAttendanceClockSaveReqVO updateReqVO);

    /**
     * 删除打卡记录
     *
     * @param id 打卡记录 Id
     */
    void deleteAttendanceClock(Long id);

    /**
     * 批量删除打卡记录
     *
     * @param ids 打卡记录 Ids
     */
    void deleteAttendanceClockList(List<Long> ids);

    /**
     * 获取打卡记录
     *
     * @param id 打卡记录 Id
     * @return 打卡记录
     */
    HrmAttendanceClockDO getAttendanceClock(Long id);

    /**
     * 获取指定员工在打卡时间范围内的打卡记录
     *
     * @param employeeId 员工 Id
     * @param clockTimes 打卡时间闭区间
     * @return 打卡记录列表
     */
    List<HrmAttendanceClockDO> getAttendanceClockListByEmployeeIdAndClockTime(Long employeeId, LocalDateTime[] clockTimes);

    /**
     * 获取指定员工在打卡时间范围内的打卡记录
     *
     * @param employeeIds 员工 Ids
     * @param clockTimes  打卡时间闭区间
     * @return 打卡记录列表
     */
    List<HrmAttendanceClockDO> getAttendanceClockListByEmployeeIdsAndClockTime(Collection<Long> employeeIds, LocalDateTime[] clockTimes);

    /**
     * 获取打卡记录分页列表
     *
     * @param pageReqVO 打卡记录分页请求
     * @return 打卡记录分页列表
     */
    PageResult<HrmAttendanceClockDO> getAttendanceClockPage(HrmAttendanceClockPageReqVO pageReqVO);

    /**
     * 获取打卡记录列表
     *
     * @param reqVO 打卡记录分页请求
     * @return 打卡记录列表
     */
    List<HrmAttendanceClockDO> getAttendanceClockList(HrmAttendanceClockPageReqVO reqVO);
}
