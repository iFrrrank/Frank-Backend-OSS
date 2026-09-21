package com.frank.cloud.module.hrm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.hrm.entity.HrmEmployeeQuitInfoDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface HrmEmployeeQuitInfoMapper extends BaseMapperX<HrmEmployeeQuitInfoDO> {

    default void deleteByEmployeeId(Long employeeId) {
        delete(HrmEmployeeQuitInfoDO::getEmployeeId, employeeId);
    }

    default HrmEmployeeQuitInfoDO selectByEmployeeId(Long employeeId) {
        return selectLastOne(new LambdaQueryWrapperX<HrmEmployeeQuitInfoDO>()
                .eq(HrmEmployeeQuitInfoDO::getEmployeeId, employeeId)
                .orderByAsc(HrmEmployeeQuitInfoDO::getId));
    }
}
