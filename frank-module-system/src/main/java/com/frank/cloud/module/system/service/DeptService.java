package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.system.entity.DeptDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface DeptService {

    /**
     * 获取部门信息
     *
     * @param id 部门 Id
     * @return 部门信息
     */
    DeptDO getDept(Long id);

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
    List<DeptDO> getDeptList(Collection<Long> ids);

    /**
     * 获取指定编号的部门 Map
     *
     * @param ids 部门编号数组
     * @return 部门 Map
     */
    default Map<Long, DeptDO> getDeptMap(Collection<Long> ids) {
        List<DeptDO> list = getDeptList(ids);
        return CollectionUtils.convertMap(list, DeptDO::getId);
    }

    /**
     * 获取指定部门的所有子部门
     *
     * @param id 部门 Id
     * @return 子部门列表
     */
    List<DeptDO> getChildDeptList(Long id);
}
