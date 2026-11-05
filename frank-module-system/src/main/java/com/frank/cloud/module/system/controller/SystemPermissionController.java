package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.system.entity.vo.SystemPermissionAssignRoleDataScopeReqVO;
import com.frank.cloud.module.system.entity.vo.SystemPermissionAssignRoleMenuReqVO;
import com.frank.cloud.module.system.entity.vo.SystemPermissionAssignUserRoleReqVO;
import com.frank.cloud.module.system.service.SystemPermissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Set;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/system/permission")
@Validated
public class SystemPermissionController {

    @Resource
    private SystemPermissionService permissionService;

    /**
     * 获取角色拥有的菜单 Ids
     *
     * @param roleId 角色 Id
     * @return 菜单 Ids
     */
    @Operation(summary = "获取角色拥有的菜单 Ids")
    @Parameter(name = "roleId", description = "角色 Id", required = true)
    @GetMapping("/list-role-menus")
    @PreAuthorize("@ss.hasPermission('system:permission:assign-role-menu')")
    public CommonResult<Set<Long>> getRoleMenuList(@RequestParam("roleId") Long roleId) {
        return success(permissionService.getRoleMenuListByRoleId(roleId));
    }

    /**
     * 赋予角色菜单
     *
     * @param reqVO 赋予角色菜单请求
     * @return 赋予角色菜单是否成功
     */
    @PostMapping("/assign-role-menu")
    @Operation(summary = "赋予角色菜单")
    @PreAuthorize("@ss.hasPermission('system:permission:assign-role-menu')")
    public CommonResult<Boolean> assignRoleMenu(@Validated @RequestBody SystemPermissionAssignRoleMenuReqVO reqVO) {
        // 执行菜单的分配
        permissionService.assignRoleMenu(reqVO.getRoleId(), reqVO.getMenuIds());
        return success(true);
    }

    /**
     * 赋予角色数据权限
     *
     * @param reqVO 赋予角色数据权限请求
     * @return 赋予角色数据权限是否成功
     */
    @PostMapping("/assign-role-data-scope")
    @Operation(summary = "赋予角色数据权限")
    @PreAuthorize("@ss.hasPermission('system:permission:assign-role-data-scope')")
    public CommonResult<Boolean> assignRoleDataScope(@Valid @RequestBody SystemPermissionAssignRoleDataScopeReqVO reqVO) {
        permissionService.assignRoleDataScope(reqVO.getRoleId(), reqVO.getDataScope(), reqVO.getDataScopeDeptIds());
        return success(true);
    }

    /**
     * 获取管理员拥有的角色 Ids
     *
     * @param userId 用户 Id
     * @return 角色 Ids
     */
    @Operation(summary = "获取管理员拥有的角色 Id 列表")
    @Parameter(name = "userId", description = "用户 Id", required = true)
    @GetMapping("/list-user-roles")
    @PreAuthorize("@ss.hasPermission('system:permission:assign-user-role')")
    public CommonResult<Set<Long>> listAdminRoles(@RequestParam("userId") Long userId) {
        return success(permissionService.getUserRoleIdListByUserId(userId));
    }

    /**
     * 赋予用户角色
     *
     * @param reqVO 赋予用户角色请求
     * @return 赋予用户角色是否成功
     */
    @Operation(summary = "赋予用户角色")
    @PostMapping("/assign-user-role")
    @PreAuthorize("@ss.hasPermission('system:permission:assign-user-role')")
    public CommonResult<Boolean> assignUserRole(@Validated @RequestBody SystemPermissionAssignUserRoleReqVO reqVO) {
        permissionService.assignUserRole(reqVO.getUserId(), reqVO.getRoleIds());
        return success(true);
    }
}
