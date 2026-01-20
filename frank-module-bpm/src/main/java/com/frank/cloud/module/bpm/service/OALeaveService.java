package com.frank.cloud.module.bpm.service;

import com.frank.cloud.module.bpm.entity.OALeaveDO;
import com.frank.cloud.module.bpm.entity.vo.OALeaveCreateReqVO;

import javax.validation.Valid;

@SuppressWarnings("checkstyle:AbbreviationAsWordInName")
public interface OALeaveService {

    /**
     * 创建请假申请
     *
     * @param userId      用户 Id
     * @param createReqVO 请假申请
     * @return 请假 Id
     */
    Long createLeave(Long userId, @Valid OALeaveCreateReqVO createReqVO);

    /**
     * 获取请假详情
     *
     * @param id 请假 Id
     * @return 请假详情
     */
    OALeaveDO getLeave(Long id);
}
