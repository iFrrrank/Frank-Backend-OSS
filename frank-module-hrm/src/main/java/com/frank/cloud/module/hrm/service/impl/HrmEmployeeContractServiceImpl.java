package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.HrmEmployeeContractTypeEnum;
import com.frank.cloud.module.hrm.entity.HrmEmployeeContractDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeContractSaveReqVO;
import com.frank.cloud.module.hrm.mapper.HrmEmployeeContractMapper;
import com.frank.cloud.module.hrm.service.HrmEmployeeContractService;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

import static cn.hutool.core.util.ObjectUtil.notEqual;
import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.date.LocalDateTimeUtils.getDayBeginTime;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_CONTRACT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_RESOURCE_BELONG_INVALID;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_CONTRACT_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_CONTRACT_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_CONTRACT_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_CONTRACT_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_CONTRACT_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_CONTRACT_UPDATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_TYPE;

@Service
@Validated
public class HrmEmployeeContractServiceImpl implements HrmEmployeeContractService {

    @Resource
    private HrmEmployeeContractMapper contractMapper;

    @Resource
    private HrmEmployeeService employeeService;

    /**
     * 创建员工合同
     *
     * @param reqVO 创建员工合同请求
     * @return 员工合同 Id
     */
    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_CONTRACT_CREATE_SUB_TYPE, bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_CONTRACT_CREATE_SUCCESS)
    public Long createContract(HrmEmployeeContractSaveReqVO reqVO) {
        // 1. 校验员工
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());

        // 2. 创建合同
        HrmEmployeeContractDO contract = BeanUtils.toBean(reqVO, HrmEmployeeContractDO.class)
                .setStartTime(getDayBeginTime(reqVO.getStartTime()))
                .setEndTime(getDayBeginTime(reqVO.getEndTime()))
                .setSignTime(getDayBeginTime(reqVO.getSignTime()));
        if (HrmEmployeeContractTypeEnum.NON_FIXED_TERM_LABOR_CONTRACT.getType().equals(contract.getType())) {
            contract.setTerm(null);
        }
        contractMapper.insert(contract);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("contract", contract);
        return contract.getId();
    }

    /**
     * 更新员工合同
     *
     * @param reqVO 更新员工合同请求
     */
    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_CONTRACT_UPDATE_SUB_TYPE, bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_CONTRACT_UPDATE_SUCCESS)
    public void updateContract(HrmEmployeeContractSaveReqVO reqVO) {
        // 1. 校验员工和合同
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        HrmEmployeeContractDO contract = validateContractExists(reqVO.getId());
        if (notEqual(contract.getEmployeeId(), reqVO.getEmployeeId())) {
            throw exception(EMPLOYEE_RESOURCE_BELONG_INVALID, "合同");
        }

        // 2. 更新合同
        contractMapper.updateById(BeanUtils.toBean(reqVO, HrmEmployeeContractDO.class)
                .setEmployeeId(null)
                .setStartTime(getDayBeginTime(reqVO.getStartTime()))
                .setEndTime(getDayBeginTime(reqVO.getEndTime()))
                .setSignTime(getDayBeginTime(reqVO.getSignTime())));
        if (HrmEmployeeContractTypeEnum.NON_FIXED_TERM_LABOR_CONTRACT.getType().equals(reqVO.getType())) {
            contractMapper.updateTermById(reqVO.getId(), null);
        }

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(contract, HrmEmployeeContractSaveReqVO.class));
    }

    /**
     * 删除员工合同
     *
     * @param id 员工合同 Id
     */
    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_CONTRACT_DELETE_SUB_TYPE, bizNo = "{{#contract.employeeId}}", success = HRM_EMPLOYEE_CONTRACT_DELETE_SUCCESS)
    public void deleteContract(Long id) {
        // 1. 校验员工合同存在
        HrmEmployeeContractDO contract = validateContractExists(id);

        // 2. 删除员工合同
        contractMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("contract", contract);
    }

    /**
     * 校验员工合同是否存在
     *
     * @param id 合同 Id
     * @return 员工合同
     */
    @Override
    public HrmEmployeeContractDO validateContractExists(Long id) {
        HrmEmployeeContractDO contract = contractMapper.selectById(id);
        if (contract == null) {
            throw exception(EMPLOYEE_CONTRACT_NOT_EXISTS);
        }
        return contract;
    }

    /**
     * 获取员工合同列表
     *
     * @param employeeId 员工 Id
     * @return 员工合同列表
     */
    @Override
    public List<HrmEmployeeContractDO> getContractListByEmployeeId(Long employeeId) {
        return contractMapper.selectListByEmployeeId(employeeId);
    }

    /**
     * 获取指定月份到期合同的员工数量
     *
     * @param endTimes 合同结束时间范围
     * @return 员工数量
     */
    @Override
    public Long getExpireEmployeeCountInMonth(LocalDateTime[] endTimes) {
        return contractMapper.selectCountByEndTimeBetween(endTimes);
    }
}
