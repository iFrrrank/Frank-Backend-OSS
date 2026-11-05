package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.HrmEmployeeEntryStatusEnum;
import com.frank.cloud.module.enums.HrmEmployeeStatusEnum;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmInsuranceEmployeeInfoDO;
import com.frank.cloud.module.hrm.entity.HrmInsuranceSchemeDO;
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
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.hutool.core.util.ObjectUtil.notEqual;
import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_RESOURCE_BELONG_INVALID;
import static com.frank.cloud.module.constants.ErrorCodeConstants.INSURANCE_EMPLOYEE_INFO_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.INSURANCE_EMP_STATUS_ILLEGAL;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_INSURANCE_EMPLOYEE_INFO_SAVE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_INSURANCE_EMPLOYEE_INFO_SAVE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_INSURANCE_EMPLOYEE_INFO_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_INSURANCE_EMPLOYEE_INFO_UPDATE_SCHEME_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_INSURANCE_EMPLOYEE_INFO_UPDATE_SCHEME_SUCCESS;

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
     * 获取员工参保信息
     *
     * @param employeeId 员工 Id
     * @return 员工参保信息
     */
    @Override
    public HrmInsuranceEmployeeInfoDO getInsuranceEmployeeInfoByEmployeeId(Long employeeId) {
        return insuranceEmployeeInfoMapper.selectByEmployeeId(employeeId);
    }

    /**
     * 更新员工参保方案
     *
     * @param employeeId 员工 Id
     * @param schemeId   参保方案 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_INSURANCE_EMPLOYEE_INFO_TYPE, subType = HRM_INSURANCE_EMPLOYEE_INFO_UPDATE_SCHEME_SUB_TYPE, bizNo = "{{#employeeId}}", success = HRM_INSURANCE_EMPLOYEE_INFO_UPDATE_SCHEME_SUCCESS)
    public void updateEmployeeScheme(Long employeeId, Long schemeId) {
        // 1. 校验员工和社保方案
        HrmEmployeeDO employee = employeeService.validateEmployeeExistsForUpdate(employeeId);
        validateEmployeeEligible(employee);
        HrmInsuranceSchemeDO newScheme = insuranceSchemeService.validateSchemeExists(schemeId);

        // 2. 创建或更新员工参保方案
        HrmInsuranceEmployeeInfoDO employeeInfo = insuranceEmployeeInfoMapper.selectByEmployeeId(employeeId);
        HrmInsuranceSchemeDO oldScheme = employeeInfo == null || employeeInfo.getSchemeId() == null ? null : insuranceSchemeService.getScheme(employeeInfo.getSchemeId());
        if (employeeInfo == null) {
            employeeInfo = HrmInsuranceEmployeeInfoDO.builder().employeeId(employeeId).schemeId(schemeId).firstSocialSecurity(false).firstAccumulationFund(false).build();
            insuranceEmployeeInfoMapper.insert(employeeInfo);
        } else {
            insuranceEmployeeInfoMapper.updateById(new HrmInsuranceEmployeeInfoDO().setId(employeeInfo.getId()).setSchemeId(schemeId));
        }

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
        LogRecordContext.putVariable("oldSchemeName", oldScheme == null ? "未设置" : oldScheme.getName());
        LogRecordContext.putVariable("newSchemeName", newScheme.getName());
    }

    /**
     * 获取全部员工参保信息
     *
     * @return 员工参保信息列表
     */
    @Override
    public List<HrmInsuranceEmployeeInfoDO> getInsuranceEmployeeInfoList() {
        return getLatestEmployeeInfoList(insuranceEmployeeInfoMapper.selectListByIdDesc());
    }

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
     * 获取使用指定社保方案的员工数量
     *
     * @param schemeId 社保方案 Id
     * @return 员工数量
     */
    @Override
    public long getInsuranceEmployeeInfoCountBySchemeId(Long schemeId) {
        return getInsuranceEmployeeInfoCountMapBySchemeIds(Collections.singleton(schemeId)).getOrDefault(schemeId, 0L);
    }

    /**
     * 获取各社保方案的使用员工数量
     *
     * @param schemeIds 社保方案 Ids
     * @return 社保方案 Id 与员工数量的映射
     */
    @Override
    public Map<Long, Long> getInsuranceEmployeeInfoCountMapBySchemeIds(Collection<Long> schemeIds) {
        if (CollUtil.isEmpty(schemeIds)) {
            return Collections.emptyMap();
        }
        List<HrmInsuranceEmployeeInfoDO> employeeInfos = getInsuranceEmployeeInfoList();
        employeeInfos.removeIf(employeeInfo -> !schemeIds.contains(employeeInfo.getSchemeId()));
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(convertSet(employeeInfos, HrmInsuranceEmployeeInfoDO::getEmployeeId));
        Map<Long, Long> countMap = new HashMap<>();
        for (HrmInsuranceEmployeeInfoDO employeeInfo : employeeInfos) {
            if (employeeMap.containsKey(employeeInfo.getEmployeeId())) {
                countMap.merge(employeeInfo.getSchemeId(), 1L, Long::sum);
            }
        }
        return countMap;
    }

    /**
     * 将指定社保方案下的员工参保信息迁移到新方案
     *
     * @param schemeId    旧社保方案 Id
     * @param newSchemeId 新社保方案 Id
     */
    @Override
    public void updateInsuranceEmployeeInfoSchemeIdBySchemeId(Long schemeId, Long newSchemeId) {
        insuranceEmployeeInfoMapper.updateBySchemeId(schemeId, new HrmInsuranceEmployeeInfoDO().setSchemeId(newSchemeId));
    }

    /**
     * 在员工尚未设置社保起缴月份时进行回填
     *
     * @param employeeId 员工 Id
     * @param startMonth 社保起缴月份
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSocialSecurityStartMonthIfAbsent(Long employeeId, LocalDateTime startMonth) {
        // 1. 锁定员工，并检查起缴月份
        employeeService.validateEmployeeExistsForUpdate(employeeId);
        HrmInsuranceEmployeeInfoDO employeeInfo = insuranceEmployeeInfoMapper.selectByEmployeeId(employeeId);
        if (employeeInfo != null && employeeInfo.getSocialSecurityStartMonth() != null) {
            return;
        }

        // 2. 创建员工参保信息或回填起缴月份
        LocalDateTime socialSecurityStartMonth = LocalDateTimeUtils.beginOfMonth(startMonth);
        if (employeeInfo == null) {
            employeeInfo = HrmInsuranceEmployeeInfoDO.builder().employeeId(employeeId)
                    .firstSocialSecurity(false).firstAccumulationFund(false)
                    .socialSecurityStartMonth(socialSecurityStartMonth).build();
            insuranceEmployeeInfoMapper.insert(employeeInfo);
            return;
        }
        insuranceEmployeeInfoMapper.updateById(new HrmInsuranceEmployeeInfoDO()
                .setId(employeeInfo.getId()).setSocialSecurityStartMonth(socialSecurityStartMonth));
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
