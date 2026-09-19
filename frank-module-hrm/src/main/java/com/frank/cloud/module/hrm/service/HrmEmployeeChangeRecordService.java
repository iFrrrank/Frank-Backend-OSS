package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmEmployeeChangeRecordDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeChangeRecordCreateReqVO;

import javax.validation.Valid;

public interface HrmEmployeeChangeRecordService {

    /**
     * 创建员工异动记录
     *
     * @param createReqVO 创建异动记录请求
     * @return 异动记录
     */
    HrmEmployeeChangeRecordDO createEmployeeChangeRecord(@Valid HrmEmployeeChangeRecordCreateReqVO createReqVO);
}
