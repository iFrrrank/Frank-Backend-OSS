package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmInsuranceMonthRecordDO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceMonthRecordCreateReqVO;

import java.util.List;

public interface HrmInsuranceMonthRecordService {

    /**
     * 创建首月社保表
     *
     * @param reqVO 创建首月社保表请求
     * @return 首月社保表 Id
     */
    Long createFirstMonthRecord(HrmInsuranceMonthRecordCreateReqVO reqVO);

    /**
     * 创建下月社保表
     *
     * @return 社保表 Id
     */
    Long createNextMonthRecord();

    /**
     * 删除月度社保表
     *
     * @param id 社保表 Id
     */
    void deleteMonthRecord(Long id);

    /**
     * 校验月度社保表是否可编辑，并锁定记录
     *
     * @param id 月度社保表 Id
     * @return 月度社保表
     */
    HrmInsuranceMonthRecordDO validateMonthRecordEditableForUpdate(Long id);

    /**
     * 更新月度社保表汇总
     *
     * @param id 月度社保表 Id
     */
    void updateMonthRecordSummary(Long id);

    /**
     * 校验月度社保表是否存在
     *
     * @param id 月度社保表 Id
     * @return 月度社保表
     */
    HrmInsuranceMonthRecordDO validateMonthRecordExists(Long id);

    /**
     * 校验指定年月的月度社保表是否存在
     *
     * @param year  年份
     * @param month 月份
     * @return 月度社保表
     */
    HrmInsuranceMonthRecordDO validateMonthRecordExists(Integer year, Integer month);

    /**
     * 获取月度社保表
     *
     * @param id 月度社保表 Id
     * @return 月度社保表
     */
    HrmInsuranceMonthRecordDO getMonthRecord(Long id);

    /**
     * 获取最近月度社保表
     *
     * @return 最近月度社保表
     */
    HrmInsuranceMonthRecordDO getLastMonthRecord();

    /**
     * 获取月度社保表列表
     *
     * @param year 年份
     * @return 月度社保表列表
     */
    List<HrmInsuranceMonthRecordDO> getMonthRecordList(Integer year);
}
