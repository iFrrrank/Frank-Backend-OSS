package com.frank.cloud.module.system.service;

import com.frank.cloud.module.system.entity.MenuDO;
import com.frank.cloud.module.system.entity.vo.MenuListReqVO;
import com.frank.cloud.module.system.entity.vo.MenuSaveVO;

import java.util.Collection;
import java.util.List;

public interface MenuService {

    /**
     * 创建菜单
     *
     * @param createReqVO 创建菜单请求
     * @return 菜单 Id
     */
    Long createMenu(MenuSaveVO createReqVO);

    /**
     * 修改菜单
     *
     * @param updateReqVO 修改菜单请求
     */
    void updateMenu(MenuSaveVO updateReqVO);

    /**
     * 删除菜单
     *
     * @param id 菜单 Id
     */
    void deleteMenu(Long id);

    /**
     * 获取菜单列表
     *
     * @param reqVO 获取菜单列表请求
     * @return 菜单列表
     */
    List<MenuDO> getMenuList(MenuListReqVO reqVO);

    /**
     * 获取所有菜单列表
     *
     * @return 菜单列表
     */
    List<MenuDO> getMenuList();

    /**
     * 获取菜单数组
     *
     * @param ids 菜单编号数组
     * @return 菜单数组
     */
    List<MenuDO> getMenuList(Collection<Long> ids);

    /**
     * 过滤掉关闭的菜单及其子菜单
     *
     * @param menuList 菜单列表
     * @return 过滤后的菜单列表
     */
    List<MenuDO> filterDisableMenus(List<MenuDO> menuList);

    /**
     * 获取菜单信息
     *
     * @param id 菜单 Id
     * @return 菜单信息
     */
    MenuDO getMenu(Long id);
}
