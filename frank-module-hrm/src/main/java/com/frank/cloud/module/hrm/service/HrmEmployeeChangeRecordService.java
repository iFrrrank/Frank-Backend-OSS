package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmEmployeeChangeRecordDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeChangeRecordCreateReqVO;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface HrmEmployeeChangeRecordService {

    /**
     * 创建员工异动记录
     *
     * @param createReqVO 创建异动记录请求
     * @return 异动记录
     */
    HrmEmployeeChangeRecordDO createEmployeeChangeRecord(@Valid HrmEmployeeChangeRecordCreateReqVO createReqVO);

    /**
     * 更新员工异动记录的实际生效时间
     *
     * @param id          异动记录 Id
     * @param appliedTime 实际生效时间
     */
    void updateEmployeeChangeRecordAppliedTime(Long id, LocalDateTime appliedTime);

    /**
     * 获取员工异动记录列表
     *
     * @param employeeId 员工 Id
     * @return 员工异动记录列表
     */
    List<HrmEmployeeChangeRecordDO> getEmployeeChangeRecordListByEmployeeId(Long employeeId);

    /**
     * 获取指定员工和生效日期范围的异动记录列表
     *
     * @param employeeIds 员工 Ids
     * @param effectTimes 生效时间双闭区间
     * @return 异动记录列表
     */
    List<HrmEmployeeChangeRecordDO> getEmployeeChangeRecordListByEmployeeIdsAndEffectTimeBetween(Collection<Long> employeeIds, LocalDateTime[] effectTimes);
}
