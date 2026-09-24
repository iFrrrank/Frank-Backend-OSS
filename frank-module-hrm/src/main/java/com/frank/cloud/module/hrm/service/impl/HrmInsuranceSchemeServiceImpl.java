package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.module.hrm.entity.HrmInsuranceSchemeDO;
import com.frank.cloud.module.hrm.mapper.HrmInsuranceSchemeMapper;
import com.frank.cloud.module.hrm.service.HrmInsuranceSchemeService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.INSURANCE_SCHEME_NOT_EXISTS;

@Service
@Validated
public class HrmInsuranceSchemeServiceImpl implements HrmInsuranceSchemeService {

    @Resource
    private HrmInsuranceSchemeMapper insuranceSchemeMapper;

    /**
     * 根据名称获取社保方案
     *
     * @param name 方案名称
     * @return 社保方案
     */
    @Override
    public HrmInsuranceSchemeDO getSchemeByName(String name) {
        return insuranceSchemeMapper.selectByName(name);
    }

    /**
     * 校验社保方案是否存在
     *
     * @param id 社保方案 Id
     * @return 社保方案
     */
    @Override
    public HrmInsuranceSchemeDO validateSchemeExists(Long id) {
        HrmInsuranceSchemeDO scheme = insuranceSchemeMapper.selectById(id);
        if (scheme == null) {
            throw exception(INSURANCE_SCHEME_NOT_EXISTS);
        }
        return scheme;
    }

    /**
     * 获取社保方案
     *
     * @param id 社保方案 Id
     * @return 社保方案
     */
    @Override
    public HrmInsuranceSchemeDO getScheme(Long id) {
        return insuranceSchemeMapper.selectById(id);
    }
}
