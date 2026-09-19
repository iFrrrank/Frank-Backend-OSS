package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.module.hrm.entity.HrmEmployeeSalaryCardDO;
import com.frank.cloud.module.hrm.mapper.HrmEmployeeSalaryCardMapper;
import com.frank.cloud.module.hrm.service.HrmEmployeeSalaryCardService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Validated
public class HrmEmployeeSalaryCardServiceImpl implements HrmEmployeeSalaryCardService {

    @Resource
    private HrmEmployeeSalaryCardMapper salaryCardMapper;

    /**
     * 获取员工工资卡列表
     *
     * @param employeeIds 员工 Ids
     * @return 员工工资卡列表
     */
    @Override
    public List<HrmEmployeeSalaryCardDO> getSalaryCardList(Collection<Long> employeeIds) {
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        // 历史重复数据按工资卡编号倒序只保留最新一张，维持员工单卡查询契约
        Map<Long, HrmEmployeeSalaryCardDO> salaryCardMap = new LinkedHashMap<>();
        for (HrmEmployeeSalaryCardDO salaryCard : salaryCardMapper.selectListByEmployeeIds(employeeIds)) {
            salaryCardMap.putIfAbsent(salaryCard.getEmployeeId(), salaryCard);
        }
        return CollUtil.newArrayList(salaryCardMap.values());
    }
}
