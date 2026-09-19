package com.frank.cloud.module.hrm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.hrm.entity.HrmEmployeeQuitInfoDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface HrmEmployeeQuitInfoMapper extends BaseMapperX<HrmEmployeeQuitInfoDO> {

    default void deleteByEmployeeId(Long employeeId) {
        delete(HrmEmployeeQuitInfoDO::getEmployeeId, employeeId);
    }
}
