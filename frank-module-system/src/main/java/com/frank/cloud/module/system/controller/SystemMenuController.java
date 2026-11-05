package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemMenuDO;
import com.frank.cloud.module.system.entity.vo.SystemMenuListReqVO;
import com.frank.cloud.module.system.entity.vo.SystemMenuRespVO;
import com.frank.cloud.module.system.entity.vo.SystemMenuSaveVO;
import com.frank.cloud.module.system.entity.vo.SystemMenuSimpleRespVO;
import com.frank.cloud.module.system.service.SystemMenuService;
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
import javax.validation.Valid;
import java.util.Comparator;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/system/menu")
@Validated
public class SystemMenuController {

    @Resource
    private SystemMenuService menuService;

    /**
     * 创建菜单
     *
     * @param createReqVO 创建菜单请求
     * @return 菜单 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建菜单")
    @PreAuthorize("@ss.hasPermission('system:menu:create')")
    public CommonResult<Long> createMenu(@Valid @RequestBody SystemMenuSaveVO createReqVO) {
        Long menuId = menuService.createMenu(createReqVO);
        return success(menuId);
    }

    /**
     * 修改菜单
     *
     * @param updateReqVO 修改菜单请求
     * @return 修改菜单是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改菜单")
    @PreAuthorize("@ss.hasPermission('system:menu:update')")
    public CommonResult<Boolean> updateMenu(@Valid @RequestBody SystemMenuSaveVO updateReqVO) {
        menuService.updateMenu(updateReqVO);
        return success(true);
    }

    /**
     * 删除菜单
     *
     * @param id 菜单 Id
     * @return 删除菜单是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除菜单")
    @Parameter(name = "id", description = "菜单 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:menu:delete')")
    public CommonResult<Boolean> deleteMenu(@RequestParam("id") Long id) {
        menuService.deleteMenu(id);
        return success(true);
    }

    /**
     * 批量删除菜单
     *
     * @param ids 菜单 Id 列表
     * @return 批量删除菜单是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除菜单")
    @Parameter(name = "ids", description = "菜单 Id 列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('system:menu:delete')")
    public CommonResult<Boolean> deleteMenuList(@RequestParam("ids") List<Long> ids) {
        menuService.deleteMenuList(ids);
        return success(true);
    }

    /**
     * 获取菜单列表
     *
     * @param reqVO 获取菜单列表请求
     * @return 菜单列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取菜单列表", description = "用于【菜单管理】界面")
    @PreAuthorize("@ss.hasPermission('system:menu:query')")
    public CommonResult<List<SystemMenuRespVO>> getMenuList(SystemMenuListReqVO reqVO) {
        List<SystemMenuDO> list = menuService.getMenuList(reqVO);
        list.sort(Comparator.comparing(SystemMenuDO::getSort));
        return success(BeanUtils.toBean(list, SystemMenuRespVO.class));
    }

    /**
     * 获取菜单精简信息列表
     *
     * @return 菜单精简信息列表
     */
    @GetMapping({"/list-all-simple", "simple-list"})
    @Operation(summary = "获取菜单精简信息列表", description = "只包含被开启的菜单，用于【角色分配菜单】功能的选项")
    public CommonResult<List<SystemMenuSimpleRespVO>> getSimpleMenuList() {
        SystemMenuListReqVO menuListReqVO = new SystemMenuListReqVO();
        menuListReqVO.setStatus(CommonStatusEnum.ENABLE.getStatus());
        List<SystemMenuDO> list = menuService.getMenuList(menuListReqVO);
        list = menuService.filterDisableMenus(list);
        list.sort(Comparator.comparing(SystemMenuDO::getSort));
        return success(BeanUtils.toBean(list, SystemMenuSimpleRespVO.class));
    }

    /**
     * 获取菜单信息
     *
     * @param id 菜单 Id
     * @return 菜单信息
     */
    @GetMapping("/get")
    @Operation(summary = "获取菜单信息")
    @PreAuthorize("@ss.hasPermission('system:menu:query')")
    public CommonResult<SystemMenuRespVO> getMenu(@RequestParam("id") Long id) {
        SystemMenuDO menu = menuService.getMenu(id);
        return success(BeanUtils.toBean(menu, SystemMenuRespVO.class));
    }
}
