package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.crm.entity.CustomerLimitConfigDO;
import com.frank.cloud.module.crm.entity.vo.CustomerLimitConfigPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CustomerLimitConfigMapper extends BaseMapperX<CustomerLimitConfigDO> {

    default List<CustomerLimitConfigDO> selectListByTypeAndUserIdAndDeptId(Integer type, Long userId, Long deptId) {
        LambdaQueryWrapperX<CustomerLimitConfigDO> query = new LambdaQueryWrapperX<CustomerLimitConfigDO>().eq(CustomerLimitConfigDO::getType, type);
        query.apply("FIND_IN_SET({0}, user_ids) > 0", userId);
        if (deptId != null) {
            query.apply("FIND_IN_SET({0}, dept_ids) > 0", deptId);
        }
        return selectList(query);
    }

    default PageResult<CustomerLimitConfigDO> selectPage(CustomerLimitConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CustomerLimitConfigDO>().eqIfPresent(CustomerLimitConfigDO::getType, reqVO.getType()).orderByDesc(CustomerLimitConfigDO::getId));
    }
}
