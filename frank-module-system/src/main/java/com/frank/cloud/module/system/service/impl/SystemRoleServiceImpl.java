package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.DataScopeEnum;
import com.frank.cloud.module.enums.RoleCodeEnum;
import com.frank.cloud.module.enums.RoleTypeEnum;
import com.frank.cloud.module.system.entity.SystemRoleDO;
import com.frank.cloud.module.system.entity.vo.SystemRolePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemRoleSaveReqVO;
import com.frank.cloud.module.system.mapper.SystemRoleMapper;
import com.frank.cloud.module.system.service.SystemPermissionService;
import com.frank.cloud.module.system.service.SystemRoleService;
import com.frank.cloud.module.system.utils.RedisKeyConstants;
import com.google.common.annotations.VisibleForTesting;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ROLE_ADMIN_CODE_ERROR;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ROLE_CAN_NOT_UPDATE_SYSTEM_TYPE_ROLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ROLE_CODE_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ROLE_IS_DISABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ROLE_NAME_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ROLE_NOT_EXISTS;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_ROLE_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_ROLE_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_ROLE_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_ROLE_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_ROLE_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_ROLE_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.SYSTEM_ROLE_UPDATE_SUCCESS;

@Service
public class SystemRoleServiceImpl implements SystemRoleService {

    @Resource
    private SystemRoleMapper roleMapper;

    @Resource
    private SystemPermissionService permissionService;

    /**
     * 创建角色
     *
     * @param createReqVO 创建角色请求
     * @param type        角色类型
     * @return 角色 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SYSTEM_ROLE_TYPE, subType = SYSTEM_ROLE_CREATE_SUB_TYPE, bizNo = "{{#role.id}}", success = SYSTEM_ROLE_CREATE_SUCCESS)
    public Long createRole(SystemRoleSaveReqVO createReqVO, Integer type) {
        // 1. 校验角色
        validateRoleDuplicate(createReqVO.getName(), createReqVO.getCode(), null);

        // 2. 插入到数据库
        SystemRoleDO role = BeanUtils.toBean(createReqVO, SystemRoleDO.class)
                .setType(ObjectUtil.defaultIfNull(type, RoleTypeEnum.CUSTOM.getType()))
                .setStatus(ObjectUtil.defaultIfNull(createReqVO.getStatus(), CommonStatusEnum.ENABLE.getStatus()))
                .setDataScope(DataScopeEnum.ALL.getScope()); // 默认可查看所有数据。原因是，可能一些项目不需要项目权限
        roleMapper.insert(role);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("role", role);
        return role.getId();
    }

    /**
     * 修改角色
     *
     * @param updateReqVO 修改角色请求
     */
    @Override
    @CacheEvict(value = RedisKeyConstants.ROLE, key = "#updateReqVO.id")
    @LogRecord(type = SYSTEM_ROLE_TYPE, subType = SYSTEM_ROLE_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = SYSTEM_ROLE_UPDATE_SUCCESS)
    public void updateRole(SystemRoleSaveReqVO updateReqVO) {
        // 1.1 校验是否可以被更新
        SystemRoleDO role = validateRoleForUpdate(updateReqVO.getId());
        // 1.2 校验角色的唯一字段是否重复
        validateRoleDuplicate(updateReqVO.getName(), updateReqVO.getCode(), updateReqVO.getId());

        // 2. 更新到数据库
        SystemRoleDO updateObj = BeanUtils.toBean(updateReqVO, SystemRoleDO.class);
        roleMapper.updateById(updateObj);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(role, SystemRoleSaveReqVO.class));
        LogRecordContext.putVariable("role", role);
    }

    /**
     * 删除角色
     *
     * @param id 角色 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(value = RedisKeyConstants.ROLE, key = "#id")
    @LogRecord(type = SYSTEM_ROLE_TYPE, subType = SYSTEM_ROLE_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = SYSTEM_ROLE_DELETE_SUCCESS)
    public void deleteRole(Long id) {
        // 1. 校验是否可以更新
        SystemRoleDO role = validateRoleForUpdate(id);

        // 2.1 标记删除
        roleMapper.deleteById(id);
        // 2.2 删除相关数据
        permissionService.processRoleDeleted(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("role", role);
    }

    /**
     * 批量删除角色
     *
     * @param ids 角色 Id 列表
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(value = RedisKeyConstants.ROLE, allEntries = true)
    public void deleteRoleList(List<Long> ids) {
        // 1. 校验是否可以删除
        ids.forEach(this::validateRoleForUpdate);

        // 2.1 标记删除
        roleMapper.deleteByIds(ids);
        // 2.2 删除相关数据
        ids.forEach(id -> permissionService.processRoleDeleted(id));
    }

    /**
     * 获取角色信息
     *
     * @param id 角色 Id
     * @return 角色信息
     */
    @Override
    public SystemRoleDO getRole(Long id) {
        return roleMapper.selectById(id);
    }

    /**
     * 获取角色分页列表
     *
     * @param pageReqVO 角色分页请求
     * @return 角色分页列表
     */
    @Override
    public PageResult<SystemRoleDO> getRolePage(SystemRolePageReqVO pageReqVO) {
        return roleMapper.selectPage(pageReqVO);
    }

    /**
     * 获取角色列表
     *
     * @param statuses 筛选的状态
     * @return 角色列表
     */
    @Override
    public List<SystemRoleDO> getRoleListByStatus(Collection<Integer> statuses) {
        return roleMapper.selectListByStatus(statuses);
    }

    /**
     * 获取所有角色列表
     *
     * @return 角色列表
     */
    @Override
    public List<SystemRoleDO> getRoleList() {
        return roleMapper.selectList();
    }

    /**
     * 获取角色列表
     *
     * @param ids 角色 Id 集合
     * @return 角色列表
     */
    @Override
    public List<SystemRoleDO> getRoleList(Collection<Long> ids) {
        if (CollectionUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return roleMapper.selectByIds(ids);
    }

    /**
     * 判断角色编号数组中，是否有管理员
     *
     * @param roleIds 角色 Id 集合
     * @return 是否有管理员
     */
    @Override
    public boolean hasAnySuperAdmin(Collection<Long> roleIds) {
        if (CollectionUtil.isEmpty(roleIds)) {
            return false;
        }
        SystemRoleServiceImpl self = getSelf();
        return roleIds.stream().anyMatch(id -> {
            SystemRoleDO role = self.getRoleFromCache(id);
            return role != null && RoleCodeEnum.isSuperAdmin(role.getCode());
        });
    }

    /**
     * 从缓存中获取角色
     *
     * @param id 角色 Id
     * @return 角色
     */
    @Override
    @Cacheable(value = RedisKeyConstants.ROLE, key = "#id", unless = "#result == null")
    public SystemRoleDO getRoleFromCache(Long id) {
        return roleMapper.selectById(id);
    }

    /**
     * 设置角色的数据权限
     *
     * @param roleId           角色 Id
     * @param dataScope        数据范围
     * @param dataScopeDeptIds 部门 Id 集合
     */
    @Override
    @CacheEvict(value = RedisKeyConstants.ROLE, key = "#roleId")
    public void updateRoleDataScope(Long roleId, Integer dataScope, Set<Long> dataScopeDeptIds) {
        // 校验角色是否可以被更新
        validateRoleForUpdate(roleId);

        // 更新数据范围
        SystemRoleDO updateObject = new SystemRoleDO();
        updateObject.setId(roleId).setDataScope(dataScope).setDataScopeDeptIds(dataScopeDeptIds);
        roleMapper.updateById(updateObject);
    }

    /**
     * 从缓存中获取角色列表
     *
     * @param ids 角色 Id 集合
     * @return 角色列表
     */
    @Override
    public List<SystemRoleDO> getRoleListFromCache(Collection<Long> ids) {
        if (CollectionUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        // 这里采用 for 循环从缓存中获取，主要考虑 Spring CacheManager 无法批量操作的问题
        SystemRoleServiceImpl self = getSelf();
        return CollectionUtils.convertList(ids, self::getRoleFromCache);
    }

    /**
     * 校验角色们是否有效
     *
     * @param ids 角色 Id 集合
     */
    @Override
    public void validateRoleList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        // 获取角色信息
        List<SystemRoleDO> roles = roleMapper.selectByIds(ids);
        Map<Long, SystemRoleDO> roleMap = convertMap(roles, SystemRoleDO::getId);
        // 校验
        ids.forEach(id -> {
            SystemRoleDO role = roleMap.get(id);
            if (role == null) {
                throw exception(ROLE_NOT_EXISTS);
            }
            if (!CommonStatusEnum.ENABLE.getStatus().equals(role.getStatus())) {
                throw exception(ROLE_IS_DISABLE, role.getName());
            }
        });
    }

    /**
     * 校验角色的唯一字段是否重复
     *
     * @param name 角色名字
     * @param code 角色编码
     * @param id   角色 Id
     */
    @VisibleForTesting
    void validateRoleDuplicate(String name, String code, Long id) {
        // 0. 超级管理员，不允许创建
        if (RoleCodeEnum.isSuperAdmin(code)) {
            throw exception(ROLE_ADMIN_CODE_ERROR, code);
        }
        // 1. 该 name 名字被其它角色所使用
        SystemRoleDO role = roleMapper.selectByName(name);
        if (role != null && !role.getId().equals(id)) {
            throw exception(ROLE_NAME_DUPLICATE, name);
        }
        // 2. 是否存在相同编码的角色
        if (!StringUtils.hasText(code)) {
            return;
        }
        // 该 code 编码被其它角色所使用
        role = roleMapper.selectByCode(code);
        if (role != null && !role.getId().equals(id)) {
            throw exception(ROLE_CODE_DUPLICATE, code);
        }
    }

    /**
     * 校验角色是否可以被更新
     *
     * @param id 角色 Id
     */
    @VisibleForTesting
    SystemRoleDO validateRoleForUpdate(Long id) {
        SystemRoleDO role = roleMapper.selectById(id);
        if (role == null) {
            throw exception(ROLE_NOT_EXISTS);
        }
        // 内置角色，不允许删除
        if (RoleTypeEnum.SYSTEM.getType().equals(role.getType())) {
            throw exception(ROLE_CAN_NOT_UPDATE_SYSTEM_TYPE_ROLE);
        }
        return role;
    }

    /**
     * 获取自身的代理对象，解决 AOP 生效问题
     *
     * @return 自己
     */
    private SystemRoleServiceImpl getSelf() {
        return SpringUtil.getBean(getClass());
    }
}
