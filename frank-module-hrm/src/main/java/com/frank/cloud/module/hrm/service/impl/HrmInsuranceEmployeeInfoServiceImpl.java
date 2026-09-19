package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.module.hrm.entity.HrmInsuranceEmployeeInfoDO;
import com.frank.cloud.module.hrm.mapper.HrmInsuranceEmployeeInfoMapper;
import com.frank.cloud.module.hrm.service.HrmInsuranceEmployeeInfoService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

@Service
@Validated
public class HrmInsuranceEmployeeInfoServiceImpl implements HrmInsuranceEmployeeInfoService {

    @Resource
    private HrmInsuranceEmployeeInfoMapper insuranceEmployeeInfoMapper;

    /**
     * 获取员工参保信息列表
     *
     * @param employeeIds 员工 Ids
     * @return 员工参保信息列表
     */
    @Override
    public List<HrmInsuranceEmployeeInfoDO> getInsuranceEmployeeInfoList(Collection<Long> employeeIds) {
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        return getLatestEmployeeInfoList(insuranceEmployeeInfoMapper.selectListByEmployeeIds(employeeIds));
    }

    /**
     * 获取最新的员工信息列表
     *
     * @param employeeInfos 员工信息列表
     * @return 最新的员工信息列表
     */
    private List<HrmInsuranceEmployeeInfoDO> getLatestEmployeeInfoList(List<HrmInsuranceEmployeeInfoDO> employeeInfos) {
        return new ArrayList<>(convertMap(employeeInfos, HrmInsuranceEmployeeInfoDO::getEmployeeId).values());
    }
}
