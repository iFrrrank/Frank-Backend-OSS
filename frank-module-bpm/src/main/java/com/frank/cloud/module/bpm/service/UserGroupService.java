package com.frank.cloud.module.bpm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.bpm.entity.UserGroupDO;
import com.frank.cloud.module.bpm.entity.vo.UserGroupPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.UserGroupSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface UserGroupService {

    /**
     * 创建用户组
     *
     * @param createReqVO 创建用户组请求
     * @return 用户组 Id
     */
    Long createUserGroup(@Valid UserGroupSaveReqVO createReqVO);

    /**
     * 更新用户组
     *
     * @param updateReqVO 更新用户组请求
     */
    void updateUserGroup(@Valid UserGroupSaveReqVO updateReqVO);

    /**
     * 删除用户组
     *
     * @param id 用户组 Id
     */
    void deleteUserGroup(Long id);

    /**
     * 获取用户组
     *
     * @param id 用户组 Id
     * @return 用户组
     */
    UserGroupDO getUserGroup(Long id);

    /**
     * 获取用户组分页列表
     *
     * @param pageVO 用户组分页请求
     * @return 用户组分页列表
     */
    PageResult<UserGroupDO> getUserGroupPage(@Valid UserGroupPageReqVO pageVO);

    /**
     * 获取指定状态的用户组列表
     *
     * @param status 状态
     * @return 用户组列表
     */
    List<UserGroupDO> getUserGroupListByStatus(Integer status);
}
