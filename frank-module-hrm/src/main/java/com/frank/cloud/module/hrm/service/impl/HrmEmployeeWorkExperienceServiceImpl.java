package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmEmployeeWorkExperienceDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeWorkExperienceSaveReqVO;
import com.frank.cloud.module.hrm.mapper.HrmEmployeeWorkExperienceMapper;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.frank.cloud.module.hrm.service.HrmEmployeeWorkExperienceService;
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
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_RESOURCE_BELONG_INVALID;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_WORK_EXPERIENCE_NOT_EXISTS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_WORK_EXPERIENCE_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_WORK_EXPERIENCE_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_WORK_EXPERIENCE_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_WORK_EXPERIENCE_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_WORK_EXPERIENCE_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_WORK_EXPERIENCE_UPDATE_SUCCESS;

@Service
@Validated
public class HrmEmployeeWorkExperienceServiceImpl implements HrmEmployeeWorkExperienceService {

    @Resource
    private HrmEmployeeWorkExperienceMapper workExperienceMapper;

    @Resource
    private HrmEmployeeService employeeService;

    /**
     * 创建员工工作经历
     *
     * @param reqVO 创建员工工作经历请求
     * @return 工作经历 Id
     */
    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_WORK_EXPERIENCE_CREATE_SUB_TYPE, bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_WORK_EXPERIENCE_CREATE_SUCCESS)
    public Long createWorkExperience(HrmEmployeeWorkExperienceSaveReqVO reqVO) {
        // 1. 校验员工
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());

        // 2. 创建工作经历
        HrmEmployeeWorkExperienceDO workExperience = BeanUtils.toBean(reqVO, HrmEmployeeWorkExperienceDO.class)
                .setStartTime(getDayBeginTime(reqVO.getStartTime()))
                .setEndTime(getDayBeginTime(reqVO.getEndTime()));
        workExperienceMapper.insert(workExperience);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("workExperience", workExperience);
        return workExperience.getId();
    }

    /**
     * 更新员工工作经历
     *
     * @param reqVO 更新员工工作经历请求
     */
    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_WORK_EXPERIENCE_UPDATE_SUB_TYPE, bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_WORK_EXPERIENCE_UPDATE_SUCCESS)
    public void updateWorkExperience(HrmEmployeeWorkExperienceSaveReqVO reqVO) {
        // 1. 校验员工和工作经历
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        HrmEmployeeWorkExperienceDO workExperience = validateWorkExperienceExists(reqVO.getId());
        if (notEqual(workExperience.getEmployeeId(), reqVO.getEmployeeId())) {
            throw exception(EMPLOYEE_RESOURCE_BELONG_INVALID, "工作经历");
        }

        // 2. 更新工作经历
        workExperienceMapper.updateById(BeanUtils.toBean(reqVO, HrmEmployeeWorkExperienceDO.class)
                .setEmployeeId(null)
                .setStartTime(getDayBeginTime(reqVO.getStartTime()))
                .setEndTime(getDayBeginTime(reqVO.getEndTime())));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(workExperience, HrmEmployeeWorkExperienceSaveReqVO.class));
    }

    /**
     * 删除员工工作经历
     *
     * @param id 工作经历 Id
     */
    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_WORK_EXPERIENCE_DELETE_SUB_TYPE, bizNo = "{{#workExperience.employeeId}}", success = HRM_EMPLOYEE_WORK_EXPERIENCE_DELETE_SUCCESS)
    public void deleteWorkExperience(Long id) {
        // 1. 校验员工工作经历存在
        HrmEmployeeWorkExperienceDO workExperience = validateWorkExperienceExists(id);

        // 2. 删除员工工作经历
        workExperienceMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("workExperience", workExperience);
    }

    /**
     * 校验员工工作经历是否存在
     *
     * @param id 工作经历 Id
     * @return 工作经历
     */
    @Override
    public HrmEmployeeWorkExperienceDO validateWorkExperienceExists(Long id) {
        HrmEmployeeWorkExperienceDO workExperience = workExperienceMapper.selectById(id);
        if (workExperience == null) {
            throw exception(EMPLOYEE_WORK_EXPERIENCE_NOT_EXISTS);
        }
        return workExperience;
    }

    /**
     * 获取员工工作经历列表
     *
     * @param employeeId 员工 Id
     * @return 员工工作经历列表
     */
    @Override
    public List<HrmEmployeeWorkExperienceDO> getWorkExperienceListByEmployeeId(Long employeeId) {
        return workExperienceMapper.selectListByEmployeeId(employeeId);
    }
}
