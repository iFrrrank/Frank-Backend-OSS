package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.system.entity.SystemDeptDO;
import com.frank.cloud.module.system.entity.vo.SystemDeptListReqVO;
import com.frank.cloud.module.system.entity.vo.SystemDeptSaveReqVO;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

public interface SystemDeptService {

    /**
     * 创建部门
     *
     * @param createReqVO 创建部门请求
     * @return 部门 Id
     */
    Long createDept(SystemDeptSaveReqVO createReqVO);

    /**
     * 更新部门
     *
     * @param updateReqVO 更新部门请求
     */
    void updateDept(SystemDeptSaveReqVO updateReqVO);

    /**
     * 删除部门
     *
     * @param id 部门 Id
     */
    void deleteDept(Long id);

    /**
     * 批量删除部门
     *
     * @param ids    部门 Id 列表
     * @param userId 操作人用户 Id
     */
    void deleteDeptList(List<Long> ids, Long userId);

    /**
     * 获取部门信息
     *
     * @param id 部门 Id
     * @return 部门信息
     */
    SystemDeptDO getDept(Long id);

    /**
     * 校验部门是否有效。如下情况，视为无效：
     * 1. 部门编号不存在
     * 2. 部门被禁用
     *
     * @param ids 部门编号数组
     */
    void validateDeptList(Collection<Long> ids);

    /**
     * 获取部门信息数组
     *
     * @param ids 部门编号数组
     * @return 部门信息数组
     */
    List<SystemDeptDO> getDeptList(Collection<Long> ids);

    /**
     * 筛选部门列表
     *
     * @param reqVO 筛选条件请求
     * @return 部门列表
     */
    List<SystemDeptDO> getDeptList(SystemDeptListReqVO reqVO);

    /**
     * 获取指定编号的部门 Map
     *
     * @param ids 部门编号数组
     * @return 部门 Map
     */
    default Map<Long, SystemDeptDO> getDeptMap(Collection<Long> ids) {
        List<SystemDeptDO> list = getDeptList(ids);
        return CollectionUtils.convertMap(list, SystemDeptDO::getId);
    }

    /**
     * 获取指定部门的所有子部门
     *
     * @param id 部门 Id
     * @return 子部门列表
     */
    default List<SystemDeptDO> getChildDeptList(Long id) {
        return getChildDeptList(Collections.singleton(id));
    }

    /**
     * 获取指定部门的所有子部门
     *
     * @param ids 部门 Ids
     * @return 子部门列表
     */
    List<SystemDeptDO> getChildDeptList(Collection<Long> ids);

    /**
     * 获取指定领导者的部门列表
     *
     * @param id 领导者用户 Id
     * @return 部门列表
     */
    List<SystemDeptDO> getDeptListByLeaderUserId(Long id);

    /**
     * 从缓存中获取所有子部门
     *
     * @param id 父部门 Id
     * @return 子部门列表
     */
    Set<Long> getChildDeptIdListFromCache(Long id);

    /**
     * 获取指定部门的所有父部门
     * 按直属父部门到根部门的顺序返回，不包含指定部门自身。
     *
     * @param id 部门 Id
     * @return 父部门列表
     */
    List<SystemDeptDO> getParentDeptList(Long id);
}
