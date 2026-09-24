package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmInsuranceMonthEmployeeRecordDO;
import com.frank.cloud.module.hrm.entity.HrmInsuranceMonthRecordDO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceMonthEmployeeRecordCreateListReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceMonthEmployeeRecordPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceMonthEmployeeRecordUpdateReqVO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface HrmInsuranceMonthEmployeeRecordService {

    /**
     * 创建月度员工社保记录
     *
     * @param monthRecord 月度社保表
     */
    void createMonthEmployeeRecordList(HrmInsuranceMonthRecordDO monthRecord);

    /**
     * 添加参保人员
     *
     * @param reqVO 添加参保人员请求
     */
    void createMonthEmployeeRecordList(HrmInsuranceMonthEmployeeRecordCreateListReqVO reqVO);

    /**
     * 修改员工月度参保项目
     *
     * @param reqVO 员工月度参保项目修改请求
     */
    void updateMonthEmployeeRecord(HrmInsuranceMonthEmployeeRecordUpdateReqVO reqVO);

    /**
     * 批量停止员工参保
     *
     * @param ids 停止参保的员工 Ids
     */
    void stopMonthEmployeeRecordList(Collection<Long> ids);

    /**
     * 删除指定月度社保表的员工记录
     *
     * @param monthRecordId 月度社保表 Id
     */
    void deleteMonthEmployeeRecordListByMonthRecordId(Long monthRecordId);

    /**
     * 获取员工月度社保分页列表
     *
     * @param reqVO 员工月度社保分页请求
     * @return 员工月度社保分页列表
     */
    PageResult<HrmInsuranceMonthEmployeeRecordDO> getMonthEmployeeRecordPage(HrmInsuranceMonthEmployeeRecordPageReqVO reqVO);

    /**
     * 获取员工月度社保详情
     *
     * @param id 员工月度社保记录 Id
     * @return 员工月度社保详情
     */
    HrmInsuranceMonthEmployeeRecordDO getMonthEmployeeRecord(Long id);

    /**
     * 获取指定员工的月度社保记录
     *
     * @param employeeId 员工 Id
     * @param year       年份
     * @return 月度社保记录列表
     */
    List<HrmInsuranceMonthEmployeeRecordDO> getMonthEmployeeRecordListByEmployeeIdAndYear(Long employeeId, Integer year);

    /**
     * 获取指定月度社保表的员工记录
     *
     * @param monthRecordId 月度社保表 Id
     * @return 员工月度社保记录列表
     */
    List<HrmInsuranceMonthEmployeeRecordDO> getMonthEmployeeRecordListByMonthRecordId(Long monthRecordId);

    /**
     * 获取使用指定社保方案的月度记录数量
     *
     * @param schemeId 社保方案 Id
     * @return 月度记录数量
     */
    long getMonthEmployeeRecordCountBySchemeId(Long schemeId);

    /**
     * 获取各社保方案的历史月记录数量
     *
     * @param schemeIds 社保方案 Id 集合
     * @return 社保方案 Id 与历史月记录数量的映射
     */
    Map<Long, Long> getMonthEmployeeRecordCountMapBySchemeIds(Collection<Long> schemeIds);

    /**
     * 将指定社保方案下的月度员工记录迁移到新方案
     *
     * @param schemeId    旧社保方案 Id
     * @param newSchemeId 新社保方案 Id
     */
    void updateInsuranceMonthEmployeeRecordSchemeIdBySchemeId(Long schemeId, Long newSchemeId);

    /**
     * 获取本月未参保员工
     *
     * @param monthRecordId 社保表 Id
     * @return 未参保员工列表
     */
    List<HrmEmployeeDO> getUninsuredEmployeeList(Long monthRecordId);

    /**
     * 获取指定月份正常参保的员工记录 Map
     *
     * @param year  年份
     * @param month 月份
     * @return 员工 Id 与月度社保记录的映射
     */
    Map<Long, HrmInsuranceMonthEmployeeRecordDO> getNormalMonthEmployeeRecordMap(Integer year, Integer month);
}
