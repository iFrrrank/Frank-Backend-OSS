package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.SystemMenuDO;
import com.frank.cloud.module.system.entity.vo.SystemMenuListReqVO;
import com.frank.cloud.module.system.entity.vo.SystemMenuSaveVO;

import java.util.Collection;
import java.util.List;

public interface SystemMenuService {

    /**
     * 创建菜单
     *
     * @param createReqVO 创建菜单请求
     * @return 菜单 Id
     */
    Long createMenu(SystemMenuSaveVO createReqVO);

    /**
     * 修改菜单
     *
     * @param updateReqVO 修改菜单请求
     */
    void updateMenu(SystemMenuSaveVO updateReqVO);

    /**
     * 删除菜单
     *
     * @param id 菜单 Id
     */
    void deleteMenu(Long id);

    /**
     * 批量删除菜单
     *
     * @param ids 菜单 Id 列表
     */
    void deleteMenuList(List<Long> ids);

    /**
     * 获取菜单列表
     *
     * @param reqVO 获取菜单列表请求
     * @return 菜单列表
     */
    List<SystemMenuDO> getMenuList(SystemMenuListReqVO reqVO);

    /**
     * 获取所有菜单列表
     *
     * @return 菜单列表
     */
    List<SystemMenuDO> getMenuList();

    /**
     * 获取菜单列表
     *
     * @param ids 菜单 Id 集合
     * @return 菜单列表
     */
    List<SystemMenuDO> getMenuList(Collection<Long> ids);

    /**
     * 过滤掉关闭的菜单及其子菜单
     *
     * @param menuList 菜单列表
     * @return 过滤后的菜单列表
     */
    List<SystemMenuDO> filterDisableMenus(List<SystemMenuDO> menuList);

    /**
     * 获取菜单信息
     *
     * @param id 菜单 Id
     * @return 菜单信息
     */
    SystemMenuDO getMenu(Long id);

    /**
     * 获取权限对应的菜单 Ids
     *
     * @param permission 权限标识
     * @return 菜单 Ids
     */
    List<Long> getMenuIdListByPermissionFromCache(String permission);
}
