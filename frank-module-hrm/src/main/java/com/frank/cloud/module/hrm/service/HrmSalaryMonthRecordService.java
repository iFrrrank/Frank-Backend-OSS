package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.vo.HrmSalaryMonthRecordCreateReqVO;

public interface HrmSalaryMonthRecordService {

    /**
     * 创建月度工资表
     *
     * @param reqVO 创建信息
     * @return 月度工资表 Id
     */
    Long createMonthRecord(HrmSalaryMonthRecordCreateReqVO reqVO);
}
