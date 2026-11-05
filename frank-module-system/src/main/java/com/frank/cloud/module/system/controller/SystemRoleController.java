package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.system.entity.SystemRoleDO;
import com.frank.cloud.module.system.entity.vo.SystemRolePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemRoleRespVO;
import com.frank.cloud.module.system.entity.vo.SystemRoleSaveReqVO;
import com.frank.cloud.module.system.service.SystemRoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;

import static com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static java.util.Collections.singleton;

@RestController
@RequestMapping("/system/role")
@Validated
public class SystemRoleController {

    @Resource
    private SystemRoleService roleService;

    /**
     * 创建角色
     *
     * @param createReqVO 创建角色请求
     * @return 角色 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建角色")
    @PreAuthorize("@ss.hasPermission('system:role:create')")
    public CommonResult<Long> createRole(@Valid @RequestBody SystemRoleSaveReqVO createReqVO) {
        return success(roleService.createRole(createReqVO, null));
    }

    /**
     * 修改角色
     *
     * @param updateReqVO 修改角色请求
     * @return 修改角色是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改角色")
    @PreAuthorize("@ss.hasPermission('system:role:update')")
    public CommonResult<Boolean> updateRole(@Valid @RequestBody SystemRoleSaveReqVO updateReqVO) {
        roleService.updateRole(updateReqVO);
        return success(true);
    }

    /**
     * 删除角色
     *
     * @param id 角色 Id
     * @return 删除角色是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除角色")
    @Parameter(name = "id", description = "角色 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:role:delete')")
    public CommonResult<Boolean> deleteRole(@RequestParam("id") Long id) {
        roleService.deleteRole(id);
        return success(true);
    }

    /**
     * 批量删除角色
     *
     * @param ids 角色 Id 列表
     * @return 批量删除角色是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除角色")
    @Parameter(name = "ids", description = "角色 Id 列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('system:role:delete')")
    public CommonResult<Boolean> deleteRoleList(@RequestParam("ids") List<Long> ids) {
        roleService.deleteRoleList(ids);
        return success(true);
    }

    /**
     * 获取角色信息
     *
     * @param id 角色 Id
     * @return 角色信息
     */
    @GetMapping("/get")
    @Operation(summary = "获取角色信息")
    @PreAuthorize("@ss.hasPermission('system:role:query')")
    public CommonResult<SystemRoleRespVO> getRole(@RequestParam("id") Long id) {
        SystemRoleDO role = roleService.getRole(id);
        return success(BeanUtils.toBean(role, SystemRoleRespVO.class));
    }

    /**
     * 获取角色分页列表
     *
     * @param pageReqVO 角色分页请求
     * @return 角色分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取角色分页列表")
    @PreAuthorize("@ss.hasPermission('system:role:query')")
    public CommonResult<PageResult<SystemRoleRespVO>> getRolePage(SystemRolePageReqVO pageReqVO) {
        PageResult<SystemRoleDO> pageResult = roleService.getRolePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SystemRoleRespVO.class));
    }

    /**
     * 获取角色精简信息列表
     *
     * @return 角色精简信息列表
     */
    @GetMapping({"/list-all-simple", "/simple-list"})
    @Operation(summary = "获取角色精简信息列表", description = "只包含被开启的角色，主要用于前端的下拉选项")
    public CommonResult<List<SystemRoleRespVO>> getSimpleRoleList() {
        List<SystemRoleDO> list = roleService.getRoleListByStatus(singleton(CommonStatusEnum.ENABLE.getStatus()));
        list.sort(Comparator.comparing(SystemRoleDO::getSort));
        return success(BeanUtils.toBean(list, SystemRoleRespVO.class));
    }

    /**
     * 导出角色
     *
     * @param response    HttpServletResponse
     * @param exportReqVO 导出角色请求
     * @throws IOException IOException
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出角色")
    @ApiAccessLog(operateType = EXPORT)
    @PreAuthorize("@ss.hasPermission('system:role:export')")
    public void export(HttpServletResponse response, @Validated SystemRolePageReqVO exportReqVO) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SystemRoleDO> list = roleService.getRolePage(exportReqVO).getList();
        ExcelUtils.write(response, "角色数据.xls", "数据", SystemRoleRespVO.class, BeanUtils.toBean(list, SystemRoleRespVO.class));
    }
}
