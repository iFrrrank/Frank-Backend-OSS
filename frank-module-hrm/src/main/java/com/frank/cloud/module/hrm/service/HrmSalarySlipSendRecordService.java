package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmSalaryMonthEmployeeRecordDO;
import com.frank.cloud.module.hrm.entity.HrmSalarySlipSendRecordDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalarySlipSendEmployeeReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalarySlipSendRecordPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalarySlipSendReqVO;

import javax.validation.Valid;

public interface HrmSalarySlipSendRecordService {

    /**
     * 发放工资条
     *
     * @param reqVO 发放工资条请求
     * @return 工资条发放记录 Id
     */
    Long sendSalarySlip(@Valid HrmSalarySlipSendReqVO reqVO);

    /**
     * 获取工资条待发员工分页列表
     *
     * @param reqVO 工资条待发员工分页请求
     * @return 工资条待发员工分页列表
     */
    PageResult<HrmSalaryMonthEmployeeRecordDO> getSalarySlipSendEmployeePage(HrmSalarySlipSendEmployeeReqVO reqVO);

    /**
     * 删除工资条发放记录
     *
     * @param id 工资条发放记录 Id
     */
    void deleteSalarySlipSendRecord(Long id);

    /**
     * 获取工资条发放记录分页列表
     *
     * @param reqVO 工资条发放记录分页请求
     * @return 工资条发放记录分页列表
     */
    PageResult<HrmSalarySlipSendRecordDO> getSalarySlipSendRecordPage(HrmSalarySlipSendRecordPageReqVO reqVO);

    /**
     * 获取工资条发放记录
     *
     * @param id 工资条发放记录 Id
     * @return 工资条发放记录
     */
    HrmSalarySlipSendRecordDO getSalarySlipSendRecord(Long id);
}
