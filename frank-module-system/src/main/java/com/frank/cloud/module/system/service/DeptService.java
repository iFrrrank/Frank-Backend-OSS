package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.system.entity.DeptDO;
import com.frank.cloud.module.system.entity.vo.DeptListReqVO;
import com.frank.cloud.module.system.entity.vo.DeptSaveReqVO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface DeptService {

    /**
     * 创建部门
     *
     * @param createReqVO 创建部门请求
     * @return 部门 Id
     */
    Long createDept(DeptSaveReqVO createReqVO);

    /**
     * 更新部门
     *
     * @param updateReqVO 更新部门请求
     */
    void updateDept(DeptSaveReqVO updateReqVO);

    /**
     * 删除部门
     *
     * @param id 部门 Id
     */
    void deleteDept(Long id);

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
     * 筛选部门列表
     *
     * @param reqVO 筛选条件请求
     * @return 部门列表
     */
    List<DeptDO> getDeptList(DeptListReqVO reqVO);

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
