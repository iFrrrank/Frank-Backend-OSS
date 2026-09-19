package com.frank.cloud.module.hrm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HrmEmployeeMapper extends BaseMapperX<HrmEmployeeDO> {

    default HrmEmployeeDO selectByUserId(Long userId) {
        return selectLastOne(new LambdaQueryWrapperX<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getUserId, userId)
                .orderByAsc(HrmEmployeeDO::getId));
    }

    default HrmEmployeeDO selectByJobNumber(String jobNumber) {
        return selectLastOne(new LambdaQueryWrapperX<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getJobNumber, jobNumber)
                .orderByAsc(HrmEmployeeDO::getId));
    }

    default HrmEmployeeDO selectByMobile(String mobile) {
        return selectLastOne(new LambdaQueryWrapperX<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getMobile, mobile)
                .orderByAsc(HrmEmployeeDO::getId));
    }

    default List<HrmEmployeeDO> selectListWithUserId() {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeDO>()
                .select(HrmEmployeeDO::getUserId)
                .isNotNull(HrmEmployeeDO::getUserId));
    }
}
