package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmEmployeeTrainingExperienceDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeTrainingExperienceSaveReqVO;
import com.frank.cloud.module.hrm.mapper.HrmEmployeeTrainingExperienceMapper;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.frank.cloud.module.hrm.service.HrmEmployeeTrainingExperienceService;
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
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_TRAINING_EXPERIENCE_NOT_EXISTS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_TRAINING_EXPERIENCE_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_TRAINING_EXPERIENCE_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_TRAINING_EXPERIENCE_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_TRAINING_EXPERIENCE_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_TRAINING_EXPERIENCE_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_TRAINING_EXPERIENCE_UPDATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_TYPE;

@Service
@Validated
public class HrmEmployeeTrainingExperienceServiceImpl implements HrmEmployeeTrainingExperienceService {

    @Resource
    private HrmEmployeeTrainingExperienceMapper trainingExperienceMapper;

    @Resource
    private HrmEmployeeService employeeService;

    /**
     * 创建员工培训经历
     *
     * @param reqVO 创建员工培训经历请求
     * @return 员工培训经历 Id
     */
    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_TRAINING_EXPERIENCE_CREATE_SUB_TYPE, bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_TRAINING_EXPERIENCE_CREATE_SUCCESS)
    public Long createTrainingExperience(HrmEmployeeTrainingExperienceSaveReqVO reqVO) {
        // 1. 校验员工
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());

        // 2. 创建培训经历
        HrmEmployeeTrainingExperienceDO trainingExperience = BeanUtils.toBean(reqVO, HrmEmployeeTrainingExperienceDO.class)
                .setStartTime(getDayBeginTime(reqVO.getStartTime()))
                .setEndTime(getDayBeginTime(reqVO.getEndTime()));
        trainingExperienceMapper.insert(trainingExperience);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("trainingExperience", trainingExperience);
        return trainingExperience.getId();
    }

    /**
     * 更新员工培训经历
     *
     * @param reqVO 更新员工培训经历请求
     */
    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_TRAINING_EXPERIENCE_UPDATE_SUB_TYPE, bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_TRAINING_EXPERIENCE_UPDATE_SUCCESS)
    public void updateTrainingExperience(HrmEmployeeTrainingExperienceSaveReqVO reqVO) {
        // 1. 校验员工和培训经历
        employeeService.validateEmployeeExists(reqVO.getEmployeeId());
        HrmEmployeeTrainingExperienceDO trainingExperience = validateTrainingExperienceExists(reqVO.getId());
        if (notEqual(trainingExperience.getEmployeeId(), reqVO.getEmployeeId())) {
            throw exception(EMPLOYEE_RESOURCE_BELONG_INVALID, "培训经历");
        }

        // 2. 更新培训经历
        trainingExperienceMapper.updateById(BeanUtils.toBean(reqVO, HrmEmployeeTrainingExperienceDO.class)
                .setEmployeeId(null)
                .setStartTime(getDayBeginTime(reqVO.getStartTime()))
                .setEndTime(getDayBeginTime(reqVO.getEndTime())));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(trainingExperience, HrmEmployeeTrainingExperienceSaveReqVO.class));
    }

    /**
     * 删除员工培训经历
     *
     * @param id 员工培训经历 Id
     */
    @Override
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_TRAINING_EXPERIENCE_DELETE_SUB_TYPE, bizNo = "{{#trainingExperience.employeeId}}", success = HRM_EMPLOYEE_TRAINING_EXPERIENCE_DELETE_SUCCESS)
    public void deleteTrainingExperience(Long id) {
        // 1. 校验员工培训经历存在
        HrmEmployeeTrainingExperienceDO trainingExperience = validateTrainingExperienceExists(id);

        // 2. 删除员工培训经历
        trainingExperienceMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("trainingExperience", trainingExperience);
    }

    /**
     * 校验员工培训经历是否存在
     *
     * @param id 培训经历 Id
     * @return 培训经历
     */
    @Override
    public HrmEmployeeTrainingExperienceDO validateTrainingExperienceExists(Long id) {
        HrmEmployeeTrainingExperienceDO trainingExperience = trainingExperienceMapper.selectById(id);
        if (trainingExperience == null) {
            throw exception(EMPLOYEE_TRAINING_EXPERIENCE_NOT_EXISTS);
        }
        return trainingExperience;
    }

    /**
     * 获取员工培训经历列表
     *
     * @param employeeId 员工 Id
     * @return 员工培训经历列表
     */
    @Override
    public List<HrmEmployeeTrainingExperienceDO> getTrainingExperienceListByEmployeeId(Long employeeId) {
        return trainingExperienceMapper.selectListByEmployeeId(employeeId);
    }
}
