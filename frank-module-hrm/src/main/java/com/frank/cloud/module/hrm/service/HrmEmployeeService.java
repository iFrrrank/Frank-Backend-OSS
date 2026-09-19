package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeCreateFromUserReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeNotifyRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeSaveReqVO;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.util.List;

public interface HrmEmployeeService {

    /**
     * 创建员工档案
     *
     * @param createReqVO 创建员工档案请求
     * @return 员工档案 Id
     */
    Long createEmployee(@Valid HrmEmployeeSaveReqVO createReqVO);

    /**
     * 校验员工档案是否存在
     *
     * @param id 员工档案 Id
     * @return 员工档案
     */
    HrmEmployeeDO validateEmployeeExists(Long id);

    /**
     * 从未建档后台用户批量创建员工档案
     *
     * @param createReqVOList 创建员工档案请求列表
     * @return 员工档案 Ids
     */
    List<Long> createEmployeeList(@Valid List<HrmEmployeeCreateFromUserReqVO> createReqVOList);

    /**
     * 获取已经建立员工档案的后台用户 Ids
     *
     * @return 已经建立员工档案的后台用户 Ids
     */
    List<Long> getBoundUserIdList();

    /**
     * 发送填写员工档案通知
     *
     * @param employeeIds 员工 Ids
     * @return 发送结果
     */
    HrmEmployeeNotifyRespVO sendEmployeeProfileFillMessage(List<Long> employeeIds);

    /**
     * 更新员工档案
     *
     * @param updateReqVO 更新员工档案请求
     */
    void updateEmployee(@Valid HrmEmployeeSaveReqVO updateReqVO);

    /**
     * 删除员工档案
     *
     * @param id 员工档案 Id
     */
    void deleteEmployee(Long id);

    /**
     * 批量删除员工档案
     *
     * @param ids 员工档案 Ids
     */
    void deleteEmployeeList(@NotEmpty List<Long> ids);
}
