package com.frank.cloud.module.bpm.service;

import com.frank.cloud.module.bpm.entity.vo.UserGroupSaveReqVO;

import javax.validation.Valid;

public interface UserGroupService {

    /**
     * 创建用户组
     *
     * @param createReqVO 创建用户组请求
     * @return 用户组 Id
     */
    Long createUserGroup(@Valid UserGroupSaveReqVO createReqVO);
}
