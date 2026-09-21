package com.frank.cloud.module.hrm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.hrm.entity.HrmEmployeeSalaryCardDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface HrmEmployeeSalaryCardMapper extends BaseMapperX<HrmEmployeeSalaryCardDO> {

    default List<HrmEmployeeSalaryCardDO> selectListByEmployeeIds(Collection<Long> employeeIds) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeSalaryCardDO>()
                .in(HrmEmployeeSalaryCardDO::getEmployeeId, employeeIds)
                .orderByAsc(HrmEmployeeSalaryCardDO::getEmployeeId)
                .orderByDesc(HrmEmployeeSalaryCardDO::getId));
    }

    default HrmEmployeeSalaryCardDO selectByEmployeeId(Long employeeId) {
        return selectLastOne(new LambdaQueryWrapperX<HrmEmployeeSalaryCardDO>()
                .eq(HrmEmployeeSalaryCardDO::getEmployeeId, employeeId)
                .orderByAsc(HrmEmployeeSalaryCardDO::getId));
    }
}
