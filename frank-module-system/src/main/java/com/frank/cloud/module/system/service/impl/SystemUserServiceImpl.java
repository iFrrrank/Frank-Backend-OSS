package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.common.exception.ErrorCode;
import com.frank.cloud.framework.common.exception.ServiceException;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.common.util.validation.ValidationUtils;
import com.frank.cloud.framework.datapermission.core.util.DataPermissionUtils;
import com.frank.cloud.module.api.ConfigApi;
import com.frank.cloud.module.api.FileApi;
import com.frank.cloud.module.system.entity.SystemDeptDO;
import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.entity.SystemUserPostDO;
import com.frank.cloud.module.system.entity.vo.SystemAuthRegisterReqVO;
import com.frank.cloud.module.system.entity.vo.SystemUserImportExcelVO;
import com.frank.cloud.module.system.entity.vo.SystemUserImportRespVO;
import com.frank.cloud.module.system.entity.vo.SystemUserPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemUserProfileUpdatePasswordReqVO;
import com.frank.cloud.module.system.entity.vo.SystemUserProfileUpdateReqVO;
import com.frank.cloud.module.system.entity.vo.SystemUserSaveReqVO;
import com.frank.cloud.module.system.mapper.SystemUserMapper;
import com.frank.cloud.module.system.mapper.SystemUserPostMapper;
import com.frank.cloud.module.system.service.SystemDeptService;
import com.frank.cloud.module.system.service.SystemOAuth2TokenService;
import com.frank.cloud.module.system.service.SystemPermissionService;
import com.frank.cloud.module.system.service.SystemPostService;
import com.frank.cloud.module.system.service.SystemRoleService;
import com.frank.cloud.module.system.service.SystemUserService;
import com.google.common.annotations.VisibleForTesting;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.validation.ConstraintViolationException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.singleton;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_ADMIN_NOT_ALLOW_DELETE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_ADMIN_NOT_ALLOW_DISABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_EMAIL_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_IMPORT_INIT_PASSWORD;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_IMPORT_LIST_IS_EMPTY;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_IS_DISABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_MOBILE_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_PASSWORD_FAILED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_REGISTER_DISABLED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_USERNAME_EXISTS;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_USER_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_USER_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_USER_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_USER_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_USER_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_USER_UPDATE_PASSWORD_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_USER_UPDATE_PASSWORD_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_USER_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_USER_UPDATE_SUCCESS;


@Service
public class SystemUserServiceImpl implements SystemUserService {

    static final String USER_REGISTER_ENABLED_KEY = "system.user.register-enabled";

    @Resource
    private SystemUserMapper userMapper;

    @Resource
    private SystemUserPostMapper userPostMapper;

    @Resource
    private PasswordEncoder passwordEncoder;

    @Resource
    private SystemDeptService deptService;

    @Resource
    private SystemPostService postService;

    @Resource
    private SystemPermissionService permissionService;

    @Resource
    private SystemRoleService roleService;

    @Resource
    @Lazy
    private SystemOAuth2TokenService oauth2TokenService;

    @Value("${sys.user.init-password:12345678}")
    private String userInitPassword;

    @Resource
    private FileApi fileApi;

    @Resource
    private ConfigApi configApi;

    /**
     * 新增用户
     *
     * @param createReqVO 创建用户请求
     * @return 用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SYSTEM_USER_TYPE, subType = SYSTEM_USER_CREATE_SUB_TYPE, bizNo = "{{#user.id}}", success = SYSTEM_USER_CREATE_SUCCESS)
    public Long createUser(SystemUserSaveReqVO createReqVO) {
        // 1. 校验正确性
        validateUserForCreateOrUpdate(null, createReqVO.getUsername(), createReqVO.getMobile(), createReqVO.getEmail(),
                createReqVO.getDeptId(), createReqVO.getPostIds());
        // 2.1 插入用户
        SystemUserDO user = BeanUtils.toBean(createReqVO, SystemUserDO.class);
        user.setStatus(CommonStatusEnum.ENABLE.getStatus()); // 用户状态默认开启
        user.setPassword(encodePassword(createReqVO.getPassword())); // 加密密码
        userMapper.insert(user);
        // 2.2 插入关联岗位
        if (CollectionUtil.isNotEmpty(user.getPostIds())) {
            userPostMapper.insertBatch(convertList(user.getPostIds(),
                    postId -> new SystemUserPostDO().setUserId(user.getId()).setPostId(postId)));
        }

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("user", user);
        return user.getId();
    }

    /**
     * 注册用户
     *
     * @param registerReqVO 注册用户请求
     * @return 用户详情
     */
    @Override
    public SystemUserDO registerUser(SystemAuthRegisterReqVO registerReqVO) {
        // 1.1 校验是否开启注册
        if (ObjUtil.notEqual(configApi.getConfigValueByKey(USER_REGISTER_ENABLED_KEY).getCheckedData(), "true")) {
            throw exception(USER_REGISTER_DISABLED);
        }

        // 1.2 校验正确性
        validateUserForCreateOrUpdate(null, registerReqVO.getUsername(), null, null, null, null);

        // 2. 插入用户
        SystemUserDO user = BeanUtils.toBean(registerReqVO, SystemUserDO.class);
        user.setStatus(CommonStatusEnum.ENABLE.getStatus());
        user.setPassword(encodePassword(registerReqVO.getPassword()));
        userMapper.insert(user);
        return user;
    }

    /**
     * 修改用户
     *
     * @param updateReqVO 修改用户请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SYSTEM_USER_TYPE, subType = SYSTEM_USER_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = SYSTEM_USER_UPDATE_SUCCESS)
    public void updateUser(SystemUserSaveReqVO updateReqVO) {
        updateReqVO.setPassword(null); // 特殊：此处不更新密码
        // 1. 校验正确性
        SystemUserDO oldUser = validateUserForCreateOrUpdate(updateReqVO.getId(), updateReqVO.getUsername(),
                updateReqVO.getMobile(), updateReqVO.getEmail(), updateReqVO.getDeptId(), updateReqVO.getPostIds());

        // 2.1 更新用户
        SystemUserDO updateObj = BeanUtils.toBean(updateReqVO, SystemUserDO.class);
        userMapper.updateById(updateObj);
        // 2.2 更新岗位
        updateUserPost(updateReqVO, updateObj);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(oldUser, SystemUserSaveReqVO.class));
        LogRecordContext.putVariable("user", oldUser);
    }

    /**
     * 删除用户
     *
     * @param id 用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SYSTEM_USER_TYPE, subType = SYSTEM_USER_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = SYSTEM_USER_DELETE_SUCCESS)
    public void deleteUser(Long id) {
        // 1.1 校验用户存在
        SystemUserDO user = validateUserExists(id);
        // 1.2 校验是否允许删除管理员账号
        validateUserNotAdmin(id, USER_ADMIN_NOT_ALLOW_DELETE);

        // 2.1 删除用户
        userMapper.deleteById(id);
        // 2.2 删除用户关联数据
        permissionService.processUserDeleted(id);
        // 2.3 删除用户岗位
        userPostMapper.deleteByUserId(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("user", user);
    }

    /**
     * 批量删除用户
     *
     * @param ids 用户 Id 列表
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteUserList(List<Long> ids) {
        // 1. 校验是否允许删除管理员账号
        ids.forEach(id -> validateUserNotAdmin(id, USER_ADMIN_NOT_ALLOW_DELETE));

        // 2.1 批量删除用户
        userMapper.deleteByIds(ids);
        // 2.2 删除用户关联数据与岗位
        ids.forEach(id -> {
            permissionService.processUserDeleted(id);
            userPostMapper.deleteByUserId(id);
        });
    }

    /**
     * 重置用户密码
     *
     * @param id       用户 Id
     * @param password 密码
     */
    @Override
    @LogRecord(type = SYSTEM_USER_TYPE, subType = SYSTEM_USER_UPDATE_PASSWORD_SUB_TYPE, bizNo = "{{#id}}", success = SYSTEM_USER_UPDATE_PASSWORD_SUCCESS)
    public void updateUserPassword(Long id, String password) {
        // 1. 校验用户存在
        SystemUserDO user = validateUserExists(id);

        // 2. 更新密码
        SystemUserDO updateObj = new SystemUserDO();
        updateObj.setId(id);
        updateObj.setPassword(encodePassword(password)); // 加密密码
        userMapper.updateById(updateObj);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("user", user);
        LogRecordContext.putVariable("newPassword", updateObj.getPassword());
    }

    /**
     * 修改用户个人密码
     *
     * @param id    用户 Id
     * @param reqVO 修改用户个人密码请求
     */
    @Override
    public void updateUserPassword(Long id, SystemUserProfileUpdatePasswordReqVO reqVO) {
        // 校验旧密码密码
        validateOldPassword(id, reqVO.getOldPassword());
        // 执行更新
        SystemUserDO updateObj = new SystemUserDO().setId(id);
        updateObj.setPassword(encodePassword(reqVO.getNewPassword())); // 加密密码
        userMapper.updateById(updateObj);
    }

    /**
     * 修改用户状态
     *
     * @param id     用户 Id
     * @param status 用户状态
     */
    @Override
    public void updateUserStatus(Long id, Integer status) {
        // 1.1 校验用户存在
        validateUserExists(id);
        // 1.2 如果是禁用操作，校验是否为管理员账号
        if (CommonStatusEnum.isDisable(status)) {
            validateUserNotAdmin(id, USER_ADMIN_NOT_ALLOW_DISABLE);
        }

        // 2.1 更新状态
        SystemUserDO updateObj = new SystemUserDO();
        updateObj.setId(id);
        updateObj.setStatus(status);
        userMapper.updateById(updateObj);

        // 2.2 如果是禁用用户，则删除其访问令牌，使其立即下线
        if (CommonStatusEnum.isDisable(status)) {
            oauth2TokenService.removeAccessToken(id, UserTypeEnum.ADMIN.getValue());
        }
    }

    /**
     * 获取用户分页列表
     *
     * @param pageReqVO 用户分页列表请求
     * @return 用户分页列表
     */
    @Override
    public PageResult<SystemUserDO> getUserPage(SystemUserPageReqVO pageReqVO) {
        // 如果有角色编号，查询该角色对应的用户 Id集合
        Set<Long> userIds = null;
        if (pageReqVO.getRoleId() != null) {
            userIds = permissionService.getUserRoleIdListByRoleId(singleton(pageReqVO.getRoleId()));
            if (CollUtil.isEmpty(userIds)) {
                return new PageResult<>(0L);
            }
        }
        return userMapper.selectPage(pageReqVO, getDeptCondition(pageReqVO.getDeptId()), userIds);
    }

    /**
     * 获取指定状态、指定部门的用户
     *
     * @param status 用户状态
     * @param deptId 部门 Id
     * @return 用户列表
     */
    @Override
    public List<SystemUserDO> getUserListByStatus(Integer status, Long deptId) {
        return userMapper.selectListByStatusAndDeptId(status, deptId);
    }

    /**
     * 获取用户信息
     *
     * @param id 用户 Id
     * @return 用户信息
     */
    @Override
    public SystemUserDO getUser(Long id) {
        return userMapper.selectById(id);
    }

    /**
     * 批量导入用户
     *
     * @param importUsers     导入用户列表
     * @param isUpdateSupport 是否支持更新
     * @return 导入结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class) // 添加事务，异常则回滚所有导入
    public SystemUserImportRespVO importUserList(List<SystemUserImportExcelVO> importUsers, Boolean isUpdateSupport) {
        // 1.1 参数校验
        if (CollUtil.isEmpty(importUsers)) {
            throw exception(USER_IMPORT_LIST_IS_EMPTY);
        }
        // 1.2 校验初始密码是否配置
        if (StrUtil.isEmpty(userInitPassword)) {
            throw exception(USER_IMPORT_INIT_PASSWORD);
        }

        // 2. 遍历，逐个创建或更新
        SystemUserImportRespVO respVO = SystemUserImportRespVO.builder().createUsernames(new ArrayList<>()).updateUsernames(new ArrayList<>()).failureUsernames(new LinkedHashMap<>()).build();
        importUsers.forEach(importUser -> {
            // 2.1.1 校验字段是否符合要求
            try {
                SystemUserSaveReqVO saveReqVO = BeanUtils.toBean(importUser, SystemUserSaveReqVO.class);
                saveReqVO.setPassword(userInitPassword);
                ValidationUtils.validate(saveReqVO);
            } catch (ConstraintViolationException ex) {
                respVO.getFailureUsernames().put(importUser.getUsername(), ex.getMessage());
                return;
            }
            // 2.1.2 校验，判断是否有不符合的原因
            SystemUserDO existUser = userMapper.selectByUsername(importUser.getUsername());
            try {
                validateUserForCreateOrUpdate(existUser == null ? null : existUser.getId(),
                        null, importUser.getMobile(), importUser.getEmail(), importUser.getDeptId(), null);
            } catch (ServiceException ex) {
                respVO.getFailureUsernames().put(importUser.getUsername(), ex.getMessage());
                return;
            }

            // 2.2.1 判断如果不存在，在进行插入
            if (existUser == null) {
                // 设置默认密码及空岗位编号数组
                userMapper.insert(BeanUtils.toBean(importUser, SystemUserDO.class).setPassword(encodePassword(userInitPassword)).setPostIds(new HashSet<>()));
                respVO.getCreateUsernames().add(importUser.getUsername());
                return;
            }
            // 2.2.2 如果存在，判断是否允许更新
            if (!isUpdateSupport) {
                respVO.getFailureUsernames().put(importUser.getUsername(), USER_USERNAME_EXISTS.getMsg());
                return;
            }
            if (CommonStatusEnum.isDisable(importUser.getStatus())) {
                try {
                    validateUserNotAdmin(existUser.getId(), USER_ADMIN_NOT_ALLOW_DISABLE);
                } catch (ServiceException ex) {
                    respVO.getFailureUsernames().put(importUser.getUsername(), ex.getMessage());
                    return;
                }
            }
            SystemUserDO updateUser = BeanUtils.toBean(importUser, SystemUserDO.class);
            updateUser.setId(existUser.getId());
            userMapper.updateById(updateUser);
            respVO.getUpdateUsernames().add(importUser.getUsername());
        });
        return respVO;
    }

    /**
     * 更新用户最后登录信息
     *
     * @param userId  用户 Id
     * @param loginIp 登录 IP
     */
    @Override
    public void updateUserLogin(Long userId, String loginIp) {
        userMapper.updateById(new SystemUserDO().setId(userId).setLoginIp(loginIp).setLoginDate(LocalDateTime.now()));
    }

    /**
     * 通过用户名查询用户
     *
     * @param username 用户名
     * @return 用户信息
     */
    @Override
    public SystemUserDO getUserByUsername(String username) {
        return userMapper.selectByUsername(username);
    }

    /**
     * 判断密码是否匹配
     *
     * @param rawPassword     未加密的密码
     * @param encodedPassword 加密后的密码
     * @return 是否匹配
     */
    @Override
    public boolean isPasswordMatch(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }

    /**
     * 通过手机号获取用户
     *
     * @param mobile 手机号
     * @return 用户对象信息
     */
    @Override
    public SystemUserDO getUserByMobile(String mobile) {
        return userMapper.selectByMobile(mobile);
    }

    /**
     * 根据用户昵称模糊查询用户列表
     *
     * @param nickname 用户昵称
     * @return 用户列表
     */
    @Override
    public List<SystemUserDO> getUserListByNickname(String nickname) {
        return userMapper.selectListByNickname(nickname);
    }

    /**
     * 修改用户个人信息
     *
     * @param id    用户 Id
     * @param reqVO 修改用户个人信息请求
     */
    @Override
    public void updateUserProfile(Long id, SystemUserProfileUpdateReqVO reqVO) {
        // 校验正确性
        validateUserExists(id);
        validateEmailUnique(id, reqVO.getEmail());
        validateMobileUnique(id, reqVO.getMobile());
        // 执行更新
        userMapper.updateById(BeanUtils.toBean(reqVO, SystemUserDO.class).setId(id));
    }

    /**
     * 更新用户头像
     *
     * @param id         用户 Id
     * @param avatarFile 头像文件
     * @return 用户头像 URL
     * @throws Exception Exception
     */
    @Override
    public String updateUserAvatar(Long id, InputStream avatarFile) throws Exception {
        validateUserExists(id);
        // 存储文件
        String avatar = fileApi.createFile(IoUtil.readBytes(avatarFile));
        // 更新路径
        SystemUserDO sysUserDO = new SystemUserDO();
        sysUserDO.setId(id);
        sysUserDO.setAvatar(avatar);
        userMapper.updateById(sysUserDO);
        return avatar;
    }

    /**
     * 获取指定部门的用户 Ids
     *
     * @param deptIds 部门 Ids
     * @return 用户 Ids
     */
    @Override
    public List<SystemUserDO> getUserListByDeptIds(Collection<Long> deptIds) {
        if (CollUtil.isEmpty(deptIds)) {
            return Collections.emptyList();
        }
        return userMapper.selectListByDeptIds(deptIds);
    }

    /**
     * 获取用户列表
     *
     * @param ids 用户 Ids
     * @return 用户列表
     */
    @Override
    public List<SystemUserDO> getUserList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return userMapper.selectByIds(ids);
    }

    /**
     * 获取所有用户列表
     *
     * @return 用户列表
     */
    @Override
    public List<SystemUserDO> getUserListAll() {
        return userMapper.selectList();
    }

    /**
     * 获取指定岗位的用户 Ids
     *
     * @param postIds 岗位数组
     * @return 用户 Ids
     */
    @Override
    public List<SystemUserDO> getUserListByPostIds(Collection<Long> postIds) {
        if (CollUtil.isEmpty(postIds)) {
            return Collections.emptyList();
        }
        Set<Long> userIds = convertSet(userPostMapper.selectListByPostIds(postIds), SystemUserPostDO::getUserId);
        if (CollUtil.isEmpty(userIds)) {
            return Collections.emptyList();
        }
        return userMapper.selectByIds(userIds);
    }

    /**
     * 校验用户是否有效。如下情况，视为无效：
     * 1. 用户 Id 不存在
     * 2. 用户被禁用
     *
     * @param ids 用户 Ids
     */
    @Override
    public void validateUserList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        // 获取用户信息
        List<SystemUserDO> users = userMapper.selectByIds(ids);
        Map<Long, SystemUserDO> userMap = CollectionUtils.convertMap(users, SystemUserDO::getId);
        // 校验
        ids.forEach(id -> {
            SystemUserDO user = userMap.get(id);
            if (user == null) {
                throw exception(USER_NOT_EXISTS);
            }
            if (!CommonStatusEnum.ENABLE.getStatus().equals(user.getStatus())) {
                throw exception(USER_IS_DISABLE, user.getNickname());
            }
        });
    }

    /**
     * 创建用户或者更新用户时校验正确性
     *
     * @param id       用户 Id
     * @param username 用户名
     * @param mobile   手机号码
     * @param email    邮箱
     * @param deptId   部门 Id
     * @param postIds  岗位 Ids
     */
    private SystemUserDO validateUserForCreateOrUpdate(Long id, String username, String mobile, String email, Long deptId, Set<Long> postIds) {
        // 关闭数据权限，避免因为没有数据权限，查询不到数据，进而导致唯一校验不正确
        return DataPermissionUtils.executeIgnore(() -> {
            // 校验用户是否存在
            SystemUserDO user = validateUserExists(id);
            // 校验用户名是否唯一
            validateUsernameUnique(id, username);
            // 校验手机号是否唯一
            validateMobileUnique(id, mobile);
            // 校验邮箱是否唯一
            validateEmailUnique(id, email);
            // 校验部门是否处于开启状态
            deptService.validateDeptList(singleton(deptId));
            // 校验岗位是否处于开启状态
            postService.validatePostList(postIds);
            return user;
        });
    }

    /**
     * 校验用户是否存在
     *
     * @param id 用户 Id
     * @return 如果存在，返回该用户
     */
    @VisibleForTesting
    SystemUserDO validateUserExists(Long id) {
        if (id == null) {
            return null;
        }
        SystemUserDO user = userMapper.selectById(id);
        if (user == null) {
            throw exception(USER_NOT_EXISTS);
        }
        return user;
    }

    /**
     * 校验用户名是否唯一
     *
     * @param id       用户 Id
     * @param username 用户名
     */
    @VisibleForTesting
    void validateUsernameUnique(Long id, String username) {
        if (StrUtil.isBlank(username)) {
            return;
        }
        SystemUserDO user = userMapper.selectByUsername(username);
        if (user == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的用户
        if (id == null) {
            throw exception(USER_USERNAME_EXISTS);
        }
        if (!user.getId().equals(id)) {
            throw exception(USER_USERNAME_EXISTS);
        }
    }

    /**
     * 校验手机号是否唯一
     *
     * @param id     用户 Id
     * @param mobile 手机号码
     */
    @VisibleForTesting
    void validateMobileUnique(Long id, String mobile) {
        if (StrUtil.isBlank(mobile)) {
            return;
        }
        SystemUserDO user = userMapper.selectByMobile(mobile);
        if (user == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的用户
        if (id == null) {
            throw exception(USER_MOBILE_EXISTS);
        }
        if (!user.getId().equals(id)) {
            throw exception(USER_MOBILE_EXISTS);
        }
    }

    /**
     * 校验邮箱是否唯一
     *
     * @param id    用户 Id
     * @param email 邮箱
     */
    @VisibleForTesting
    void validateEmailUnique(Long id, String email) {
        if (StrUtil.isBlank(email)) {
            return;
        }
        SystemUserDO user = userMapper.selectByEmail(email);
        if (user == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的用户
        if (id == null) {
            throw exception(USER_EMAIL_EXISTS);
        }
        if (!user.getId().equals(id)) {
            throw exception(USER_EMAIL_EXISTS);
        }
    }

    /**
     * 校验用户是否为管理员，管理员不允许被禁用或删除
     *
     * @param id        用户 Id
     * @param errorCode 错误码
     */
    private void validateUserNotAdmin(Long id, ErrorCode errorCode) {
        SystemUserDO user = userMapper.selectById(id);
        if (user != null && "admin".equals(user.getUsername())) {
            throw exception(errorCode);
        }
        Set<Long> roleIds = permissionService.getUserRoleIdListByUserId(id);
        if (roleService.hasAnySuperAdmin(roleIds)) {
            throw exception(errorCode);
        }
    }

    /**
     * 对密码进行加密
     *
     * @param password 密码
     * @return 加密后的密码
     */
    private String encodePassword(String password) {
        return passwordEncoder.encode(password);
    }

    /**
     * 更新岗位
     *
     * @param reqVO     修改用户请求
     * @param updateObj 更新对象
     */
    private void updateUserPost(SystemUserSaveReqVO reqVO, SystemUserDO updateObj) {
        Long userId = reqVO.getId();
        Set<Long> dbPostIds = convertSet(userPostMapper.selectListByUserId(userId), SystemUserPostDO::getPostId);
        // 计算新增和删除的岗位编号
        Set<Long> postIds = CollUtil.emptyIfNull(updateObj.getPostIds());
        Collection<Long> createPostIds = CollUtil.subtract(postIds, dbPostIds);
        Collection<Long> deletePostIds = CollUtil.subtract(dbPostIds, postIds);
        // 执行新增和删除。对于已经授权的岗位，不用做任何处理
        if (!CollectionUtil.isEmpty(createPostIds)) {
            userPostMapper.insertBatch(convertList(createPostIds, postId -> new SystemUserPostDO().setUserId(userId).setPostId(postId)));
        }
        if (!CollectionUtil.isEmpty(deletePostIds)) {
            userPostMapper.deleteByUserIdAndPostId(userId, deletePostIds);
        }
    }

    /**
     * 获取部门条件：查询指定部门的子部门编号们，包括自身
     *
     * @param deptId 部门 Id
     * @return 部门编号集合
     */
    private Set<Long> getDeptCondition(Long deptId) {
        if (deptId == null) {
            return Collections.emptySet();
        }
        Set<Long> deptIds = convertSet(deptService.getChildDeptList(deptId), SystemDeptDO::getId);
        deptIds.add(deptId); // 包括自身
        return deptIds;
    }

    /**
     * 校验旧密码
     *
     * @param id          用户 Id
     * @param oldPassword 旧密码
     */
    @VisibleForTesting
    void validateOldPassword(Long id, String oldPassword) {
        SystemUserDO user = userMapper.selectById(id);
        if (user == null) {
            throw exception(USER_NOT_EXISTS);
        }
        if (!isPasswordMatch(oldPassword, user.getPassword())) {
            throw exception(USER_PASSWORD_FAILED);
        }
    }
}
