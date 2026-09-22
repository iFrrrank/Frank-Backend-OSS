package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmEmployeePersonalNoteDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeePersonalNoteCreateReqVO;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;

public interface HrmEmployeePersonalNoteService {

    /**
     * 创建员工个人备忘
     *
     * @param reqVO 创建员工个人备忘请求
     * @return 员工个人备忘 Id
     */
    Long createPersonalNote(Long employeeId, @Valid HrmEmployeePersonalNoteCreateReqVO reqVO);

    /**
     * 删除员工个人备忘
     *
     * @param employeeId 员工 Id
     * @param id         员工个人备忘 Id
     */
    void deletePersonalNote(Long employeeId, Long id);

    /**
     * 获取员工指定提醒时间范围内的个人备忘
     *
     * @param employeeId    员工 Id
     * @param reminderTimes 提醒时间双闭区间
     * @return 个人备忘列表
     */
    List<HrmEmployeePersonalNoteDO> getPersonalNoteList(Long employeeId, LocalDateTime[] reminderTimes);
}
