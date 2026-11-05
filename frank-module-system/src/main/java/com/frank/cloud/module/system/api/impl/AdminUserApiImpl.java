package com.frank.cloud.module.system.api.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.datapermission.core.annotation.DataPermission;
import com.frank.cloud.framework.datapermission.core.util.DataPermissionUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.system.entity.SystemDeptDO;
import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.service.SystemDeptService;
import com.frank.cloud.module.system.service.SystemUserService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@RestController
@Validated
public class AdminUserApiImpl implements AdminUserApi {

    @Resource
    private SystemUserService userService;

    @Resource
    private SystemDeptService deptService;

    @Override
    @DataPermission(enable = false) // 忽略数据权限，避免因为过滤，导致无法查询用户。
    public CommonResult<AdminUserRespDTO> getUser(Long id) {
        SystemUserDO user = userService.getUser(id);
        return success(BeanUtils.toBean(user, AdminUserRespDTO.class));
    }

    @Override
    @DataPermission(enable = false)
    public CommonResult<AdminUserRespDTO> getUserByMobile(String mobile) {
        return success(BeanUtils.toBean(userService.getUserByMobile(mobile), AdminUserRespDTO.class));
    }

    @Override
    public CommonResult<List<AdminUserRespDTO>> getUserListBySubordinate(Long id) {
        // 1.1 获取用户负责的部门
        SystemUserDO user = userService.getUser(id);
        if (user == null) {
            return success(Collections.emptyList());
        }
        ArrayList<Long> deptIds = new ArrayList<>();
        SystemDeptDO dept = deptService.getDept(user.getDeptId());
        if (dept == null) {
            return success(Collections.emptyList());
        }
        // 校验为负责人
        if (ObjUtil.notEqual(dept.getLeaderUserId(), id)) {
            return success(Collections.emptyList());
        }
        deptIds.add(dept.getId());
        // 1.2 获取所有子部门
        List<SystemDeptDO> childDeptList = deptService.getChildDeptList(dept.getId());
        if (CollUtil.isNotEmpty(childDeptList)) {
            deptIds.addAll(convertSet(childDeptList, SystemDeptDO::getId));
        }

        // 2. 获取部门对应的用户信息
        List<SystemUserDO> users = userService.getUserListByDeptIds(deptIds);
        // 排除自己
        users.removeIf(item -> ObjUtil.equal(item.getId(), id));
        return success(BeanUtils.toBean(users, AdminUserRespDTO.class));
    }

    @Override
    public CommonResult<List<AdminUserRespDTO>> getUserList(Collection<Long> ids) {
        // 禁用数据权限。原因：一般基于指定 id 的 API 查询，都是数据拼接为主
        return DataPermissionUtils.executeIgnore(() -> {
            List<SystemUserDO> users = userService.getUserList(ids);
            return success(BeanUtils.toBean(users, AdminUserRespDTO.class));
        });
    }

    @Override
    public CommonResult<List<AdminUserRespDTO>> getUserListByDeptIds(Collection<Long> deptIds) {
        List<SystemUserDO> users = userService.getUserListByDeptIds(deptIds);
        return success(BeanUtils.toBean(users, AdminUserRespDTO.class));
    }

    @Override
    public CommonResult<List<AdminUserRespDTO>> getUserListByPostIds(Collection<Long> postIds) {
        List<SystemUserDO> users = userService.getUserListByPostIds(postIds);
        return success(BeanUtils.toBean(users, AdminUserRespDTO.class));
    }

    @Override
    public CommonResult<List<AdminUserRespDTO>> getUserListByNickname(String nickname) {
        List<SystemUserDO> users = userService.getUserListByNickname(nickname);
        return success(BeanUtils.toBean(users, AdminUserRespDTO.class));
    }

    @Override
    public CommonResult<List<AdminUserRespDTO>> getUserListByStatus(Integer status) {
        List<SystemUserDO> users = userService.getUserListByStatus(status);
        return success(BeanUtils.toBean(users, AdminUserRespDTO.class));
    }

    @Override
    public CommonResult<Boolean> validateUserList(Collection<Long> ids) {
        userService.validateUserList(ids);
        return success(true);
    }
}
