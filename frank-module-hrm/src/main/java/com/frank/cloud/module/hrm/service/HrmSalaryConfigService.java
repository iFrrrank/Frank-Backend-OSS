package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmSalaryConfigDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryConfigCreateReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryConfigUpdateReqVO;

public interface HrmSalaryConfigService {

    /**
     * 创建薪资配置
     *
     * @param createReqVO 创建薪资配置请求
     * @return 薪资配置 Id
     */
    Long createSalaryConfig(HrmSalaryConfigCreateReqVO createReqVO);

    /**
     * 更新薪资配置
     *
     * @param updateReqVO 更新薪资配置请求
     */
    void updateSalaryConfig(HrmSalaryConfigUpdateReqVO updateReqVO);

    /**
     * 获取薪资配置
     *
     * @return 薪资配置详情
     */
    HrmSalaryConfigDO getSalaryConfig();
}
