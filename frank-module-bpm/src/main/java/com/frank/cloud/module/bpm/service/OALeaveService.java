package com.frank.cloud.module.bpm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.bpm.entity.OALeaveDO;
import com.frank.cloud.module.bpm.entity.vo.OALeaveCreateReqVO;
import com.frank.cloud.module.bpm.entity.vo.OALeavePageReqVO;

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

    /**
     * 获取请假申请分页列表
     *
     * @param userId    用户 Id
     * @param pageReqVO 请假申请分页请求
     * @return 请假申请分页列表
     */
    PageResult<OALeaveDO> getLeavePage(Long userId, OALeavePageReqVO pageReqVO);
}
