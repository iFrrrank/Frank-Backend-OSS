package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemRoleDO;
import com.frank.cloud.module.system.entity.vo.SystemRolePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemRoleSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Set;

public interface SystemRoleService {

    /**
     * 创建角色
     *
     * @param createReqVO 创建角色请求
     * @param type        角色类型
     * @return 角色 Id
     */
    Long createRole(@Valid SystemRoleSaveReqVO createReqVO, Integer type);

    /**
     * 修改角色
     *
     * @param updateReqVO 修改角色请求
     */
    void updateRole(@Valid SystemRoleSaveReqVO updateReqVO);

    /**
     * 删除角色
     *
     * @param id 角色 Id
     */
    void deleteRole(Long id);

    /**
     * 批量删除角色
     *
     * @param ids 角色 Id 列表
     */
    void deleteRoleList(List<Long> ids);

    /**
     * 获取角色信息
     *
     * @param id 角色 Id
     * @return 角色信息
     */
    SystemRoleDO getRole(Long id);

    /**
     * 获取角色分页列表
     *
     * @param pageReqVO 角色分页请求
     * @return 角色分页列表
     */
    PageResult<SystemRoleDO> getRolePage(SystemRolePageReqVO pageReqVO);

    /**
     * 获取角色列表
     *
     * @param statuses 筛选的状态
     * @return 角色列表
     */
    List<SystemRoleDO> getRoleListByStatus(Collection<Integer> statuses);

    /**
     * 获取所有角色列表
     *
     * @return 角色列表
     */
    List<SystemRoleDO> getRoleList();

    /**
     * 获取角色列表
     *
     * @param ids 角色 Id 集合
     * @return 角色列表
     */
    List<SystemRoleDO> getRoleList(Collection<Long> ids);

    /**
     * 判断角色编号数组中，是否有管理员
     *
     * @param roleIds 角色 Id 集合
     * @return 是否有管理员
     */
    boolean hasAnySuperAdmin(Collection<Long> roleIds);

    /**
     * 从缓存中获取角色
     *
     * @param id 角色 Id
     * @return 角色
     */
    SystemRoleDO getRoleFromCache(Long id);

    /**
     * 设置角色的数据权限
     *
     * @param roleId           角色 Id
     * @param dataScope        数据范围
     * @param dataScopeDeptIds 部门 Id 集合
     */
    void updateRoleDataScope(Long roleId, Integer dataScope, Set<Long> dataScopeDeptIds);

    /**
     * 从缓存中获取角色列表
     *
     * @param ids 角色 Id 集合
     * @return 角色列表
     */
    List<SystemRoleDO> getRoleListFromCache(Collection<Long> ids);

    /**
     * 校验角色们是否有效
     *
     * @param ids 角色 Id 集合
     */
    void validateRoleList(Collection<Long> ids);
}
