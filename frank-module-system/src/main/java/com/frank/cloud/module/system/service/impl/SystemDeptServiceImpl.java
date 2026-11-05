package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.datapermission.core.annotation.DataPermission;
import com.frank.cloud.module.api.dto.DeptDataPermissionRespDTO;
import com.frank.cloud.module.system.entity.SystemDeptDO;
import com.frank.cloud.module.system.entity.vo.SystemDeptListReqVO;
import com.frank.cloud.module.system.entity.vo.SystemDeptSaveReqVO;
import com.frank.cloud.module.system.mapper.SystemDeptMapper;
import com.frank.cloud.module.system.service.SystemDeptService;
import com.frank.cloud.module.system.service.SystemPermissionService;
import com.frank.cloud.module.system.utils.RedisKeyConstants;
import com.google.common.annotations.VisibleForTesting;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DEPT_EXITS_CHILDREN;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DEPT_NAME_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DEPT_NOT_ENABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DEPT_NOT_FOUND;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DEPT_NOT_IN_SCOPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DEPT_PARENT_ERROR;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DEPT_PARENT_IS_CHILD;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DEPT_PARENT_NOT_EXITS;

@Service
public class SystemDeptServiceImpl implements SystemDeptService {

    @Resource
    private SystemDeptMapper deptMapper;

    @Resource
    private SystemPermissionService permissionService;

    /**
     * 创建部门
     *
     * @param createReqVO 创建部门请求
     * @return 部门 Id
     */
    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.DEPT_CHILDREN_ID_LIST, allEntries = true)
    // allEntries 清空所有缓存，因为操作一个部门，涉及到多个缓存
    public Long createDept(SystemDeptSaveReqVO createReqVO) {
        if (createReqVO.getParentId() == null) {
            createReqVO.setParentId(SystemDeptDO.PARENT_ID_ROOT);
        }
        // 校验父部门的有效性
        validateParentDept(null, createReqVO.getParentId());
        // 校验部门名称的唯一性
        validateDeptNameUnique(null, createReqVO.getParentId(), createReqVO.getName());

        // 插入部门
        SystemDeptDO dept = BeanUtils.toBean(createReqVO, SystemDeptDO.class);
        deptMapper.insert(dept);
        return dept.getId();
    }

    /**
     * 更新部门
     *
     * @param updateReqVO 更新部门请求
     */
    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.DEPT_CHILDREN_ID_LIST, allEntries = true)
    // allEntries 清空所有缓存，因为操作一个部门，涉及到多个缓存
    public void updateDept(SystemDeptSaveReqVO updateReqVO) {
        if (updateReqVO.getParentId() == null) {
            updateReqVO.setParentId(SystemDeptDO.PARENT_ID_ROOT);
        }
        // 校验自己存在
        validateDeptExists(updateReqVO.getId());
        // 校验父部门的有效性
        validateParentDept(updateReqVO.getId(), updateReqVO.getParentId());
        // 校验部门名的唯一性
        validateDeptNameUnique(updateReqVO.getId(), updateReqVO.getParentId(), updateReqVO.getName());

        // 更新部门
        SystemDeptDO updateObj = BeanUtils.toBean(updateReqVO, SystemDeptDO.class);
        deptMapper.updateById(updateObj);
    }

    /**
     * 删除部门
     *
     * @param id 部门 Id
     */
    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.DEPT_CHILDREN_ID_LIST, allEntries = true)
    // allEntries 清空所有缓存，因为操作一个部门，涉及到多个缓存
    public void deleteDept(Long id) {
        // 校验部门是否存在
        validateDeptExists(id);
        // 校验是否有子部门
        if (deptMapper.selectCountByParentId(id) > 0) {
            throw exception(DEPT_EXITS_CHILDREN);
        }
        // 删除部门
        deptMapper.deleteById(id);
    }

    /**
     * 批量删除部门
     *
     * @param ids    部门 Id 列表
     * @param userId 操作人用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(cacheNames = RedisKeyConstants.DEPT_CHILDREN_ID_LIST, allEntries = true)
    public void deleteDeptList(List<Long> ids, Long userId) {
        // 校验数据权限，避免越权删除部门
        validateDeptListDataScope(ids, userId);
        // 校验是否有子部门
        for (Long id : ids) {
            if (deptMapper.selectCountByParentId(id) > 0) {
                throw exception(DEPT_EXITS_CHILDREN);
            }
        }
        // 批量删除部门
        deptMapper.deleteByIds(ids);
    }

    /**
     * 获取部门信息
     *
     * @param id 部门 Id
     * @return 部门信息
     */
    @Override
    public SystemDeptDO getDept(Long id) {
        return deptMapper.selectById(id);
    }

    /**
     * 校验部门们是否有效。如下情况，视为无效：
     * 1. 部门编号不存在
     * 2. 部门被禁用
     *
     * @param ids 部门编号数组
     */
    @Override
    public void validateDeptList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        // 获取指定编号的部门 Map
        Map<Long, SystemDeptDO> deptMap = getDeptMap(ids);
        // 校验
        ids.forEach(id -> {
            SystemDeptDO dept = deptMap.get(id);
            if (dept == null) {
                throw exception(DEPT_NOT_FOUND);
            }
            if (!CommonStatusEnum.ENABLE.getStatus().equals(dept.getStatus())) {
                throw exception(DEPT_NOT_ENABLE, dept.getName());
            }
        });
    }

    /**
     * 获取部门信息数组
     *
     * @param ids 部门编号数组
     * @return 部门信息数组
     */
    @Override
    public List<SystemDeptDO> getDeptList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return deptMapper.selectByIds(ids);
    }

    /**
     * 筛选部门列表
     *
     * @param reqVO 筛选条件请求
     * @return 部门列表
     */
    @Override
    public List<SystemDeptDO> getDeptList(SystemDeptListReqVO reqVO) {
        List<SystemDeptDO> list = deptMapper.selectList(reqVO);
        list.sort(Comparator.comparing(SystemDeptDO::getSort));
        return list;
    }

    /**
     * 获取指定部门的所有子部门
     *
     * @param id 部门 Id
     * @return 子部门列表
     */
    @Override
    public List<SystemDeptDO> getChildDeptList(Long id) {
        return getChildDeptList(Collections.singleton(id));
    }

    /**
     * 获取指定部门的所有子部门
     *
     * @param ids 部门 Ids
     * @return 子部门列表
     */
    @Override
    public List<SystemDeptDO> getChildDeptList(Collection<Long> ids) {
        List<SystemDeptDO> children = new LinkedList<>();
        // 遍历每一层
        Collection<Long> parentIds = ids;
        // 使用 Short.MAX_VALUE 避免 bug 场景下，存在死循环
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            // 查询当前层，所有的子部门
            List<SystemDeptDO> depts = deptMapper.selectListByParentId(parentIds);
            // 1. 如果没有子部门，则结束遍历
            if (CollUtil.isEmpty(depts)) {
                break;
            }
            // 2. 如果有子部门，继续遍历
            children.addAll(depts);
            parentIds = convertSet(depts, SystemDeptDO::getId);
        }
        return children;
    }

    /**
     * 获取指定领导者的部门列表
     *
     * @param id 领导者用户 Id
     * @return 部门列表
     */
    @Override
    public List<SystemDeptDO> getDeptListByLeaderUserId(Long id) {
        return deptMapper.selectListByLeaderUserId(id);
    }

    /**
     * 从缓存中获取所有子部门
     *
     * @param id 父部门 Id
     * @return 子部门列表
     */
    @Override
    @DataPermission(enable = false) // 禁用数据权限，避免建立不正确的缓存
    @Cacheable(cacheNames = RedisKeyConstants.DEPT_CHILDREN_ID_LIST, key = "#id")
    public Set<Long> getChildDeptIdListFromCache(Long id) {
        List<SystemDeptDO> children = getChildDeptList(id);
        return convertSet(children, SystemDeptDO::getId);
    }

    /**
     * 获取指定部门的所有父部门
     * 按直属父部门到根部门的顺序返回，不包含指定部门自身。
     *
     * @param id 部门 Id
     * @return 父部门列表
     */
    @Override
    public List<SystemDeptDO> getParentDeptList(Long id) {
        List<SystemDeptDO> parents = new ArrayList<>();
        Set<Long> visitedDeptIds = new HashSet<>();
        visitedDeptIds.add(id);
        SystemDeptDO dept = getDept(id);
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            if (dept == null || dept.getParentId() == null
                    || ObjectUtil.equal(dept.getParentId(), SystemDeptDO.PARENT_ID_ROOT)
                    || visitedDeptIds.contains(dept.getParentId())) {
                break;
            }
            visitedDeptIds.add(dept.getParentId());
            dept = getDept(dept.getParentId());
            if (dept == null) {
                break;
            }
            parents.add(dept);
        }
        return parents;
    }

    /**
     * 校验父部门的有效性
     *
     * @param id       部门 Id
     * @param parentId 父部门 Id
     */
    @VisibleForTesting
    void validateParentDept(Long id, Long parentId) {
        if (parentId == null || SystemDeptDO.PARENT_ID_ROOT.equals(parentId)) {
            return;
        }
        // 1. 不能设置自己为父部门
        if (Objects.equals(id, parentId)) {
            throw exception(DEPT_PARENT_ERROR);
        }
        // 2. 父部门不存在
        SystemDeptDO parentDept = deptMapper.selectById(parentId);
        if (parentDept == null) {
            throw exception(DEPT_PARENT_NOT_EXITS);
        }
        // 3. 递归校验父部门，如果父部门是自己的子部门，则报错，避免形成环路
        if (id == null) { // id 为空，说明新增，不需要考虑环路
            return;
        }
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            // 3.1 校验环路
            parentId = parentDept.getParentId();
            if (Objects.equals(id, parentId)) {
                throw exception(DEPT_PARENT_IS_CHILD);
            }
            // 3.2 继续递归下一级父部门
            if (parentId == null || SystemDeptDO.PARENT_ID_ROOT.equals(parentId)) {
                break;
            }
            parentDept = deptMapper.selectById(parentId);
            if (parentDept == null) {
                break;
            }
        }
    }

    /**
     * 校验部门名称的唯一性
     *
     * @param id       部门 Id
     * @param parentId 父部门 Id
     * @param name     部门名称
     */
    @VisibleForTesting
    void validateDeptNameUnique(Long id, Long parentId, String name) {
        SystemDeptDO dept = deptMapper.selectByParentIdAndName(parentId, name);
        if (dept == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的部门
        if (id == null) {
            throw exception(DEPT_NAME_DUPLICATE);
        }
        if (ObjectUtil.notEqual(dept.getId(), id)) {
            throw exception(DEPT_NAME_DUPLICATE);
        }
    }

    /**
     * 校验部门是否存在
     *
     * @param id 部门 Id
     */
    @VisibleForTesting
    void validateDeptExists(Long id) {
        if (id == null) {
            return;
        }
        SystemDeptDO dept = deptMapper.selectById(id);
        if (dept == null) {
            throw exception(DEPT_NOT_FOUND);
        }
    }

    /**
     * 校验用户是否有指定部门列表的数据权限
     *
     * @param ids    部门 Id 列表
     * @param userId 用户 Id
     */
    private void validateDeptListDataScope(List<Long> ids, Long userId) {
        if (userId == null) {
            return;
        }
        DeptDataPermissionRespDTO permission = permissionService.getDeptDataPermission(userId);
        if (permission != null && Boolean.TRUE.equals(permission.getAll())) {
            return;
        }
        Set<Long> allowedDeptIds = permission != null ? permission.getDeptIds() : null;
        for (Long id : ids) {
            if (allowedDeptIds == null || !allowedDeptIds.contains(id)) {
                throw exception(DEPT_NOT_IN_SCOPE);
            }
        }
    }
}
