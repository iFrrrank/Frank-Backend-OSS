package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.UserDO;
import com.frank.cloud.module.system.entity.vo.UserPageReqVO;
import com.frank.cloud.module.system.entity.vo.UserSaveReqVO;

import javax.validation.Valid;

public interface UserService {

    /**
     * 新增用户
     *
     * @param createReqVO 创建用户请求
     * @return 用户 Id
     */
    Long createUser(@Valid UserSaveReqVO createReqVO);

    /**
     * 修改用户
     *
     * @param updateReqVO 修改用户请求
     */
    void updateUser(@Valid UserSaveReqVO updateReqVO);

    /**
     * 删除用户
     *
     * @param id 用户 Id
     */
    void deleteUser(Long id);

    /**
     * 重置用户密码
     *
     * @param id       用户 Id
     * @param password 密码
     */
    void updateUserPassword(Long id, String password);

    /**
     * 修改用户状态
     *
     * @param id     用户 Id
     * @param status 用户状态
     */
    void updateUserStatus(Long id, Integer status);

    /**
     * 获取用户分页列表
     *
     * @param pageReqVO 用户分页列表请求
     * @return 用户分页列表
     */
    PageResult<UserDO> getUserPage(UserPageReqVO pageReqVO);
}
