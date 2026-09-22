package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmEmployeePersonalNoteDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeePersonalNoteCreateReqVO;
import com.frank.cloud.module.hrm.mapper.HrmEmployeePersonalNoteMapper;
import com.frank.cloud.module.hrm.service.HrmEmployeePersonalNoteService;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_PERSONAL_NOTE_NOT_EXISTS;

@Service
@Validated
public class HrmEmployeePersonalNoteServiceImpl implements HrmEmployeePersonalNoteService {

    @Resource
    private HrmEmployeePersonalNoteMapper personalNoteMapper;

    @Resource
    private HrmEmployeeService employeeService;

    /**
     * 创建员工个人备忘
     *
     * @param reqVO 创建员工个人备忘请求
     * @return 员工个人备忘 Id
     */
    @Override
    public Long createPersonalNote(Long employeeId, HrmEmployeePersonalNoteCreateReqVO reqVO) {
        // 1. 校验员工
        employeeService.validateEmployeeExists(employeeId);

        // 2. 创建个人备忘
        HrmEmployeePersonalNoteDO personalNote = BeanUtils.toBean(reqVO, HrmEmployeePersonalNoteDO.class).setEmployeeId(employeeId);
        personalNoteMapper.insert(personalNote);
        return personalNote.getId();
    }

    /**
     * 删除员工个人备忘
     *
     * @param employeeId 员工 Id
     * @param id         员工个人备忘 Id
     */
    @Override
    public void deletePersonalNote(Long employeeId, Long id) {
        // 1. 校验个人备忘属于当前员工
        HrmEmployeePersonalNoteDO personalNote = personalNoteMapper.selectById(id);
        if (personalNote == null || ObjUtil.notEqual(personalNote.getEmployeeId(), employeeId)) {
            throw exception(EMPLOYEE_PERSONAL_NOTE_NOT_EXISTS);
        }

        // 2. 删除个人备忘
        personalNoteMapper.deleteById(id);
    }

    /**
     * 获取员工指定提醒时间范围内的个人备忘
     *
     * @param employeeId    员工 Id
     * @param reminderTimes 提醒时间双闭区间
     * @return 个人备忘列表
     */
    @Override
    public List<HrmEmployeePersonalNoteDO> getPersonalNoteList(Long employeeId, LocalDateTime[] reminderTimes) {
        return personalNoteMapper.selectListByEmployeeIdAndReminderTimeBetween(employeeId, reminderTimes);
    }
}
