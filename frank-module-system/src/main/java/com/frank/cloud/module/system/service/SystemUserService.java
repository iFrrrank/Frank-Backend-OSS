package com.frank.cloud.module.system.service;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.entity.vo.SystemAuthRegisterReqVO;
import com.frank.cloud.module.system.entity.vo.SystemUserImportExcelVO;
import com.frank.cloud.module.system.entity.vo.SystemUserImportRespVO;
import com.frank.cloud.module.system.entity.vo.SystemUserPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemUserProfileUpdatePasswordReqVO;
import com.frank.cloud.module.system.entity.vo.SystemUserProfileUpdateReqVO;
import com.frank.cloud.module.system.entity.vo.SystemUserSaveReqVO;

import javax.validation.Valid;
import java.io.InputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface SystemUserService {

    /**
     * 新增用户
     *
     * @param createReqVO 创建用户请求
     * @return 用户 Id
     */
    Long createUser(@Valid SystemUserSaveReqVO createReqVO);

    /**
     * 注册用户
     *
     * @param registerReqVO 注册用户请求
     * @return 用户详情
     */
    SystemUserDO registerUser(@Valid SystemAuthRegisterReqVO registerReqVO);

    /**
     * 修改用户
     *
     * @param updateReqVO 修改用户请求
     */
    void updateUser(@Valid SystemUserSaveReqVO updateReqVO);

    /**
     * 删除用户
     *
     * @param id 用户 Id
     */
    void deleteUser(Long id);

    /**
     * 批量删除用户
     *
     * @param ids 用户 Id 列表
     */
    void deleteUserList(List<Long> ids);

    /**
     * 重置用户密码
     *
     * @param id       用户 Id
     * @param password 密码
     */
    void updateUserPassword(Long id, String password);

    /**
     * 修改用户个人密码
     *
     * @param id    用户 Id
     * @param reqVO 修改用户个人密码请求
     */
    void updateUserPassword(Long id, @Valid SystemUserProfileUpdatePasswordReqVO reqVO);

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
    PageResult<SystemUserDO> getUserPage(SystemUserPageReqVO pageReqVO);

    /**
     * 获取指定状态的用户
     *
     * @param status 用户状态
     * @return 用户列表
     */
    default List<SystemUserDO> getUserListByStatus(Integer status) {
        return getUserListByStatus(status, null);
    }

    /**
     * 获取指定状态、指定部门的用户
     *
     * @param status 用户状态
     * @param deptId 部门 Id
     * @return 用户列表
     */
    List<SystemUserDO> getUserListByStatus(Integer status, Long deptId);

    /**
     * 获取用户信息
     *
     * @param id 用户 Id
     * @return 用户信息
     */
    SystemUserDO getUser(Long id);

    /**
     * 批量导入用户
     *
     * @param importUsers     导入用户列表
     * @param isUpdateSupport 是否支持更新
     * @return 导入结果
     */
    SystemUserImportRespVO importUserList(List<SystemUserImportExcelVO> importUsers, Boolean isUpdateSupport);

    /**
     * 更新用户最后登录信息
     *
     * @param userId  用户 Id
     * @param loginIp 登录 IP
     */
    void updateUserLogin(Long userId, String loginIp);

    /**
     * 通过用户名查询用户
     *
     * @param username 用户名
     * @return 用户信息
     */
    SystemUserDO getUserByUsername(String username);

    /**
     * 判断密码是否匹配
     *
     * @param rawPassword     未加密的密码
     * @param encodedPassword 加密后的密码
     * @return 是否匹配
     */
    boolean isPasswordMatch(String rawPassword, String encodedPassword);

    /**
     * 通过手机号获取用户
     *
     * @param mobile 手机号
     * @return 用户对象信息
     */
    SystemUserDO getUserByMobile(String mobile);

    /**
     * 根据用户昵称模糊查询用户列表
     *
     * @param nickname 用户昵称
     * @return 用户列表
     */
    List<SystemUserDO> getUserListByNickname(String nickname);

    /**
     * 修改用户个人信息
     *
     * @param id    用户 Id
     * @param reqVO 修改用户个人信息请求
     */
    void updateUserProfile(Long id, @Valid SystemUserProfileUpdateReqVO reqVO);

    /**
     * 更新用户头像
     *
     * @param id         用户 Id
     * @param avatarFile 头像文件
     */
    String updateUserAvatar(Long id, InputStream avatarFile) throws Exception;

    /**
     * 获取指定部门的用户 Ids
     *
     * @param deptIds 部门 Ids
     * @return 用户 Ids
     */
    List<SystemUserDO> getUserListByDeptIds(Collection<Long> deptIds);

    /**
     * 获取用户列表
     *
     * @param ids 用户 Ids
     * @return 用户列表
     */
    List<SystemUserDO> getUserList(Collection<Long> ids);

    /**
     * 获取所有用户列表
     *
     * @return 用户列表
     */
    List<SystemUserDO> getUserListAll();

    /**
     * 获取用户 Map
     *
     * @param ids 用户 Ids
     * @return 用户 Map
     */
    default Map<Long, SystemUserDO> getUserMap(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return new HashMap<>();
        }
        return CollectionUtils.convertMap(getUserList(ids), SystemUserDO::getId);
    }

    /**
     * 获取指定岗位的用户 Ids
     *
     * @param postIds 岗位数组
     * @return 用户 Ids
     */
    List<SystemUserDO> getUserListByPostIds(Collection<Long> postIds);

    /**
     * 校验用户是否有效
     *
     * @param id 用户 Id
     */
    default void validateUser(Long id) {
        validateUserList(Collections.singleton(id));
    }

    /**
     * 校验用户是否有效。如下情况，视为无效：
     * 1. 用户 Id 不存在
     * 2. 用户被禁用
     *
     * @param ids 用户 Ids
     */
    void validateUserList(Collection<Long> ids);
}
