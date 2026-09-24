package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceDailyDetailReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceDailyDetailRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceMonthDailyOverviewRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceMonthDetailRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceMonthRecordPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmAttendanceMonthRecordRespVO;

import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface HrmAttendanceStatisticsService {

    /**
     * 查询员工每日打卡明细
     *
     * @param reqVO 员工每日考勤明细
     * @return 员工每日打卡明细
     */
    HrmAttendanceDailyDetailRespVO getAttendanceDailyDetail(HrmAttendanceDailyDetailReqVO reqVO);

    /**
     * 查询员工月度考勤汇总
     *
     * @param reqVO 员工月度考勤汇总分页请求
     * @return 员工月度考勤汇总
     */
    PageResult<HrmAttendanceMonthRecordRespVO> getAttendanceMonthRecordPage(HrmAttendanceMonthRecordPageReqVO reqVO);

    /**
     * 导出员工月度考勤汇总
     *
     * @param reqVO 导出员工月度考勤汇总请求
     */
    List<HrmAttendanceMonthRecordRespVO> getAttendanceMonthRecordList(HrmAttendanceMonthRecordPageReqVO reqVO);

    /**
     * 获取指定员工的月度考勤汇总列表
     *
     * @param year        年份
     * @param month       月份
     * @param employeeIds 员工 Ids
     * @return 月度考勤汇总列表
     */
    List<HrmAttendanceMonthRecordRespVO> getAttendanceMonthRecordList(Integer year, Integer month, List<Long> employeeIds);

    /**
     * 获取指定员工的月度考勤汇总 Map
     *
     * @param year        年份
     * @param month       月份
     * @param employeeIds 员工编号数组
     * @return 员工编号与月度考勤汇总的映射
     */
    default Map<Long, HrmAttendanceMonthRecordRespVO> getAttendanceMonthRecordMap(
            Integer year, Integer month, List<Long> employeeIds) {
        return convertMap(getAttendanceMonthRecordList(year, month, employeeIds),
                HrmAttendanceMonthRecordRespVO::getEmployeeId);
    }

    /**
     * 查询员工月度打卡概况
     *
     * @param reqVO 员工月度考勤汇总分页请求
     * @return 员工月度打卡概况
     */
    PageResult<HrmAttendanceMonthDailyOverviewRespVO> getAttendanceMonthDailyOverviewPage(HrmAttendanceMonthRecordPageReqVO reqVO);

    /**
     * 导出员工月度打卡概况
     *
     * @param reqVO 员工月度考勤汇总分页请求
     */
    List<HrmAttendanceMonthDailyOverviewRespVO> getAttendanceMonthDailyOverviewList(HrmAttendanceMonthRecordPageReqVO reqVO);

    /**
     * 查询员工月度考勤详情
     *
     * @param employeeId 员工 Id
     * @param year       年份
     * @param month      月份
     * @return 员工月度考勤详情
     */
    HrmAttendanceMonthDetailRespVO getAttendanceMonthDetail(Long employeeId, Integer year, Integer month);
}
