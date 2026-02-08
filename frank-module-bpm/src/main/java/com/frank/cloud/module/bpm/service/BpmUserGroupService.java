package com.frank.cloud.module.bpm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.bpm.entity.BpmUserGroupDO;
import com.frank.cloud.module.bpm.entity.vo.BpmUserGroupPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmUserGroupSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface BpmUserGroupService {

    /**
     * 创建用户组
     *
     * @param createReqVO 创建用户组请求
     * @return 用户组 Id
     */
    Long createUserGroup(@Valid BpmUserGroupSaveReqVO createReqVO);

    /**
     * 更新用户组
     *
     * @param updateReqVO 更新用户组请求
     */
    void updateUserGroup(@Valid BpmUserGroupSaveReqVO updateReqVO);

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
    BpmUserGroupDO getUserGroup(Long id);

    /**
     * 获取用户组分页列表
     *
     * @param pageVO 用户组分页请求
     * @return 用户组分页列表
     */
    PageResult<BpmUserGroupDO> getUserGroupPage(@Valid BpmUserGroupPageReqVO pageVO);

    /**
     * 获取指定状态的用户组列表
     *
     * @param status 状态
     * @return 用户组列表
     */
    List<BpmUserGroupDO> getUserGroupListByStatus(Integer status);
}
