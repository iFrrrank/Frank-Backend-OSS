package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmInsuranceSchemeDO;

public interface HrmInsuranceSchemeService {

    /**
     * 根据名称获取社保方案
     *
     * @param name 方案名称
     * @return 社保方案
     */
    HrmInsuranceSchemeDO getSchemeByName(String name);

    /**
     * 校验社保方案是否存在
     *
     * @param id 社保方案 Id
     * @return 社保方案
     */
    HrmInsuranceSchemeDO validateSchemeExists(Long id);

    /**
     * 获取社保方案
     *
     * @param id 社保方案 Id
     * @return 社保方案
     */
    HrmInsuranceSchemeDO getScheme(Long id);
}
