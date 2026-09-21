package com.frank.cloud.module.hrm.mapper;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.frank.cloud.module.enums.HrmEmployeeContractStatusEnum;
import com.frank.cloud.module.enums.HrmEmployeeEntryStatusEnum;
import com.frank.cloud.module.hrm.entity.HrmEmployeeContractDO;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface HrmEmployeeContractMapper extends BaseMapperX<HrmEmployeeContractDO> {

    default List<HrmEmployeeContractDO> selectListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeContractDO>()
                .eq(HrmEmployeeContractDO::getEmployeeId, employeeId)
                .orderByAsc(HrmEmployeeContractDO::getSort)
                .orderByDesc(HrmEmployeeContractDO::getId));
    }

    default Long selectCountByEndTimeBetween(LocalDateTime[] endTimes) {
        MPJLambdaWrapperX<HrmEmployeeContractDO> query = new MPJLambdaWrapperX<>();
        query.innerJoin(HrmEmployeeDO.class, HrmEmployeeDO::getId, HrmEmployeeContractDO::getEmployeeId);
        query.eq(HrmEmployeeContractDO::getExpireRemind, true)
                .eq(HrmEmployeeContractDO::getStatus, HrmEmployeeContractStatusEnum.IN_PROGRESS.getStatus())
                .in(HrmEmployeeDO::getEntryStatus, HrmEmployeeEntryStatusEnum.ACTIVE_STATUSES)
                .betweenIfPresent(HrmEmployeeContractDO::getEndTime, endTimes);
        query.selectFunc("COUNT(DISTINCT %s)", arg -> arg.accept(HrmEmployeeContractDO::getEmployeeId), "count");
        List<Map<String, Object>> result = selectMaps(query);
        return MapUtil.getLong(CollUtil.getFirst(result), "count");
    }

    @SuppressWarnings("UnusedReturnValue")
    default int updateTermById(Long id, Integer term) {
        return update(new LambdaUpdateWrapper<HrmEmployeeContractDO>()
                .eq(HrmEmployeeContractDO::getId, id)
                .set(HrmEmployeeContractDO::getTerm, term));
    }
}
