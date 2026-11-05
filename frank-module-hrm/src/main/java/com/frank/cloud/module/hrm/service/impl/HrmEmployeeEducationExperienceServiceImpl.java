package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmEmployeeEducationExperienceDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeEducationExperienceSaveReqVO;
import com.frank.cloud.module.hrm.mapper.HrmEmployeeEducationExperienceMapper;
import com.frank.cloud.module.hrm.service.HrmEmployeeEducationExperienceService;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static cn.hutool.core.util.ObjectUtil.notEqual;
import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.date.LocalDateTimeUtils.getDayBeginTime;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_EDUCATION_EXPERIENCE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_RESOURCE_BELONG_INVALID;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_EDUCATION_EXPERIENCE_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_EDUCATION_EXPERIENCE_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_EDUCATION_EXPERIENCE_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_EDUCATION_EXPERIENCE_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_EDUCATION_EXPERIENCE_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_EDUCATION_EXPERIENCE_UPDATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_TYPE;

@Service
@Validated
public class HrmEmployeeEducationExperienceServiceImpl implements HrmEmployeeEducationExperienceService {

    @Resource
    private HrmEmployeeEducationExperienceMapper educationExperienceMapper;

    @Resource
    private HrmEmployeeService employeeService;

    /**
     * 创建员工教育经历
     *
     * @param reqVO 创建员工教育经历请求
     * @return 教育经历 Id
     */
    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_EDUCATION_EXPERIENCE_CREATE_SUB_TYPE, bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_EDUCATION_EXPERIENCE_CREATE_SUCCESS)
    public Long createEducationExperience(HrmEmployeeEducationExperienceSaveReqVO reqVO) {
        // 1. 校验员工
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());

        // 2. 创建教育经历
        HrmEmployeeEducationExperienceDO educationExperience = BeanUtils.toBean(reqVO, HrmEmployeeEducationExperienceDO.class)
                .setAdmissionTime(getDayBeginTime(reqVO.getAdmissionTime()))
                .setGraduationTime(getDayBeginTime(reqVO.getGraduationTime()));
        educationExperienceMapper.insert(educationExperience);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("educationExperience", educationExperience);
        return educationExperience.getId();
    }

    /**
     * 更新员工教育经历
     *
     * @param reqVO 更新员工教育经历请求
     */
    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_EDUCATION_EXPERIENCE_UPDATE_SUB_TYPE, bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_EDUCATION_EXPERIENCE_UPDATE_SUCCESS)
    public void updateEducationExperience(HrmEmployeeEducationExperienceSaveReqVO reqVO) {
        // 1. 校验员工和教育经历
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        HrmEmployeeEducationExperienceDO educationExperience = validateEducationExperienceExists(reqVO.getId());
        if (notEqual(educationExperience.getEmployeeId(), reqVO.getEmployeeId())) {
            throw exception(EMPLOYEE_RESOURCE_BELONG_INVALID, "教育经历");
        }

        // 2. 更新教育经历
        educationExperienceMapper.updateById(BeanUtils.toBean(reqVO, HrmEmployeeEducationExperienceDO.class)
                .setEmployeeId(null)
                .setAdmissionTime(getDayBeginTime(reqVO.getAdmissionTime()))
                .setGraduationTime(getDayBeginTime(reqVO.getGraduationTime())));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT,
                BeanUtils.toBean(educationExperience, HrmEmployeeEducationExperienceSaveReqVO.class));
    }

    /**
     * 删除员工教育经历
     *
     * @param id 教育经历 Id
     */
    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_EDUCATION_EXPERIENCE_DELETE_SUB_TYPE, bizNo = "{{#educationExperience.employeeId}}", success = HRM_EMPLOYEE_EDUCATION_EXPERIENCE_DELETE_SUCCESS)
    public void deleteEducationExperience(Long id) {
        // 1. 校验员工教育经历存在
        HrmEmployeeEducationExperienceDO educationExperience = validateEducationExperienceExists(id);

        // 2. 删除员工教育经历
        educationExperienceMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("educationExperience", educationExperience);
    }

    /**
     * 校验员工教育经历是否存在
     *
     * @param id 教育经历 Id
     * @return 教育经历
     */
    @Override
    public HrmEmployeeEducationExperienceDO validateEducationExperienceExists(Long id) {
        HrmEmployeeEducationExperienceDO educationExperience = educationExperienceMapper.selectById(id);
        if (educationExperience == null) {
            throw exception(EMPLOYEE_EDUCATION_EXPERIENCE_NOT_EXISTS);
        }
        return educationExperience;
    }

    /**
     * 获取员工教育经历列表
     *
     * @param employeeId 员工 Id
     * @return 员工教育经历列表
     */
    @Override
    public List<HrmEmployeeEducationExperienceDO> getEducationExperienceListByEmployeeId(Long employeeId) {
        return educationExperienceMapper.selectListByEmployeeId(employeeId);
    }
}
