package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.HrmEmployeeEntryStatusEnum;
import com.frank.cloud.module.enums.HrmEmployeeStatusEnum;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmInsuranceEmployeeInfoDO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceEmployeeInfoSaveReqVO;
import com.frank.cloud.module.hrm.mapper.HrmInsuranceEmployeeInfoMapper;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.frank.cloud.module.hrm.service.HrmInsuranceEmployeeInfoService;
import com.frank.cloud.module.hrm.service.HrmInsuranceSchemeService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static cn.hutool.core.util.ObjectUtil.notEqual;
import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.module.constants.ErrorCodeConstants.*;
import static com.frank.cloud.module.constants.LogRecordConstants.*;

@Service
@Validated
public class HrmInsuranceEmployeeInfoServiceImpl implements HrmInsuranceEmployeeInfoService {

    @Resource
    private HrmInsuranceEmployeeInfoMapper insuranceEmployeeInfoMapper;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private HrmInsuranceSchemeService insuranceSchemeService;

    /**
     * 获取员工参保信息列表
     *
     * @param employeeIds 员工 Ids
     * @return 员工参保信息列表
     */
    @Override
    public List<HrmInsuranceEmployeeInfoDO> getInsuranceEmployeeInfoList(Collection<Long> employeeIds) {
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        return getLatestEmployeeInfoList(insuranceEmployeeInfoMapper.selectListByEmployeeIds(employeeIds));
    }

    /**
     * 保存员工参保信息
     *
     * @param reqVO 员工参保信息
     * @return 员工参保信息 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_INSURANCE_EMPLOYEE_INFO_TYPE, subType = HRM_INSURANCE_EMPLOYEE_INFO_SAVE_SUB_TYPE, bizNo = "{{#reqVO.employeeId}}", success = HRM_INSURANCE_EMPLOYEE_INFO_SAVE_SUCCESS)
    public Long saveInsuranceEmployeeInfo(HrmInsuranceEmployeeInfoSaveReqVO reqVO) {
        // 1. 校验员工、参保信息和参保方案
        HrmEmployeeDO employee = employeeService.validateEmployeeExistsForUpdate(reqVO.getEmployeeId());
        HrmInsuranceEmployeeInfoDO oldEmployeeInfo = insuranceEmployeeInfoMapper.selectByEmployeeId(reqVO.getEmployeeId());
        if (reqVO.getId() != null) {
            oldEmployeeInfo = validateInsuranceEmployeeInfoExists(reqVO.getId());
            if (notEqual(oldEmployeeInfo.getEmployeeId(), reqVO.getEmployeeId())) {
                throw exception(EMPLOYEE_RESOURCE_BELONG_INVALID, "参保信息");
            }
        }
        if (reqVO.getSchemeId() != null && (oldEmployeeInfo == null || notEqual(oldEmployeeInfo.getSchemeId(), reqVO.getSchemeId()))) {
            validateEmployeeEligible(employee);
            insuranceSchemeService.validateSchemeExists(reqVO.getSchemeId());
        }

        // 2. 保存员工参保信息
        HrmInsuranceEmployeeInfoDO employeeInfo = BeanUtils.toBean(reqVO, HrmInsuranceEmployeeInfoDO.class);
        if (employeeInfo.getSocialSecurityStartMonth() != null) {
            employeeInfo.setSocialSecurityStartMonth(LocalDateTimeUtils.beginOfMonth(employeeInfo.getSocialSecurityStartMonth()));
        }
        if (employeeInfo.getId() == null && oldEmployeeInfo != null) {
            employeeInfo.setId(oldEmployeeInfo.getId());
        }
        insuranceEmployeeInfoMapper.insertOrUpdate(employeeInfo);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, oldEmployeeInfo == null ? new HrmInsuranceEmployeeInfoSaveReqVO()
                : BeanUtils.toBean(oldEmployeeInfo, HrmInsuranceEmployeeInfoSaveReqVO.class));
        return employeeInfo.getId();
    }

    /**
     * 校验员工参保信息是否存在
     *
     * @param id 员工参保信息 Id
     * @return 员工参保信息
     */
    @Override
    public HrmInsuranceEmployeeInfoDO validateInsuranceEmployeeInfoExists(Long id) {
        HrmInsuranceEmployeeInfoDO employeeInfo = insuranceEmployeeInfoMapper.selectById(id);
        if (employeeInfo == null) {
            throw exception(INSURANCE_EMPLOYEE_INFO_NOT_EXISTS);
        }
        return employeeInfo;
    }

    /**
     * 获取最新的员工信息列表
     *
     * @param employeeInfos 员工信息列表
     * @return 最新的员工信息列表
     */
    private List<HrmInsuranceEmployeeInfoDO> getLatestEmployeeInfoList(List<HrmInsuranceEmployeeInfoDO> employeeInfos) {
        return new ArrayList<>(convertMap(employeeInfos, HrmInsuranceEmployeeInfoDO::getEmployeeId).values());
    }

    /**
     * 校验员工是否可以设置参保方案
     *
     * @param employee 员工
     */
    private void validateEmployeeEligible(HrmEmployeeDO employee) {
        if (!HrmEmployeeStatusEnum.FULL_TIME_STATUSES.contains(employee.getStatus()) || !HrmEmployeeEntryStatusEnum.ACTIVE_STATUSES.contains(employee.getEntryStatus())) {
            throw exception(INSURANCE_EMP_STATUS_ILLEGAL);
        }
    }
}
