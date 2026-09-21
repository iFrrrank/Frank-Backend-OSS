package com.frank.cloud.module.hrm.mapper;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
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

    @SuppressWarnings("UnusedReturnValue")
    default int updateForEntryById(HrmEmployeeDO updateObj) {
        return update(updateObj, new LambdaUpdateWrapper<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getId, updateObj.getId())
                .set(updateObj.getDeptId() == null, HrmEmployeeDO::getDeptId, null)
                .set(updateObj.getPostName() == null, HrmEmployeeDO::getPostName, null)
                .set(updateObj.getPostLevel() == null, HrmEmployeeDO::getPostLevel, null)
                .set(updateObj.getWorkAddress() == null, HrmEmployeeDO::getWorkAddress, null)
                .set(updateObj.getLeaderEmployeeId() == null, HrmEmployeeDO::getLeaderEmployeeId, null)
                .set(updateObj.getRegularTime() == null, HrmEmployeeDO::getRegularTime, null)
                .set(HrmEmployeeDO::getLeaveTime, null));
    }

    @SuppressWarnings("UnusedReturnValue")
    default int updatePositionById(Long id, Long deptId, String postName, String postLevel, String workAddress, Long leaderEmployeeId) {
        return update(new LambdaUpdateWrapper<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getId, id)
                .set(HrmEmployeeDO::getDeptId, deptId)
                .set(HrmEmployeeDO::getPostName, postName)
                .set(HrmEmployeeDO::getPostLevel, postLevel)
                .set(HrmEmployeeDO::getWorkAddress, workAddress)
                .set(HrmEmployeeDO::getLeaderEmployeeId, leaderEmployeeId));
    }

    @SuppressWarnings("UnusedReturnValue")
    default int updateLeaveTimeById(Long id, LocalDateTime leaveTime) {
        return update(new LambdaUpdateWrapper<HrmEmployeeDO>()
                .eq(HrmEmployeeDO::getId, id)
                .set(HrmEmployeeDO::getLeaveTime, leaveTime));
    }
}
