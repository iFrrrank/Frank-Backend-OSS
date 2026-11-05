package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.MenuTypeEnum;
import com.frank.cloud.module.system.entity.SystemMenuDO;
import com.frank.cloud.module.system.entity.vo.SystemMenuListReqVO;
import com.frank.cloud.module.system.entity.vo.SystemMenuSaveVO;
import com.frank.cloud.module.system.mapper.SystemMenuMapper;
import com.frank.cloud.module.system.service.SystemMenuService;
import com.frank.cloud.module.system.service.SystemPermissionService;
import com.frank.cloud.module.system.utils.RedisKeyConstants;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MENU_COMPONENT_NAME_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MENU_EXISTS_CHILDREN;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MENU_NAME_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MENU_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MENU_PARENT_ERROR;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MENU_PARENT_NOT_DIR_OR_MENU;
import static com.frank.cloud.module.constants.ErrorCodeConstants.MENU_PARENT_NOT_EXISTS;
import static com.frank.cloud.module.system.entity.SystemMenuDO.ID_ROOT;

@Service
public class SystemMenuServiceImpl implements SystemMenuService {

    @Resource
    private SystemMenuMapper menuMapper;

    @Resource
    private SystemPermissionService permissionService;

    /**
     * 创建菜单
     *
     * @param createReqVO 创建菜单请求
     * @return 菜单 Id
     */
    @Override
    @CacheEvict(value = RedisKeyConstants.PERMISSION_MENU_ID_LIST, key = "#createReqVO.permission", condition = "#createReqVO.permission != null")
    public Long createMenu(SystemMenuSaveVO createReqVO) {
        // 校验父菜单是否存在
        validateParentMenu(createReqVO.getParentId(), null);
        // 校验菜单（自己）
        validateMenu(createReqVO.getParentId(), createReqVO.getName(), null);
        validateMenuComponentName(createReqVO.getComponentName(), null);

        // 插入数据库
        SystemMenuDO menu = BeanUtils.toBean(createReqVO, SystemMenuDO.class);
        initMenuProperty(menu);
        menuMapper.insert(menu);
        // 返回
        return menu.getId();
    }

    /**
     * 修改菜单
     *
     * @param updateReqVO 修改菜单请求
     */
    @Override
    @CacheEvict(value = RedisKeyConstants.PERMISSION_MENU_ID_LIST, allEntries = true)
    // allEntries 清空所有缓存，因为 permission 如果变更，涉及到新老两个 permission。直接清理，简单有效
    public void updateMenu(SystemMenuSaveVO updateReqVO) {
        // 校验更新的菜单是否存在
        if (menuMapper.selectById(updateReqVO.getId()) == null) {
            throw exception(MENU_NOT_EXISTS);
        }
        // 校验父菜单存在
        validateParentMenu(updateReqVO.getParentId(), updateReqVO.getId());
        // 校验菜单（自己）
        validateMenu(updateReqVO.getParentId(), updateReqVO.getName(), updateReqVO.getId());
        validateMenuComponentName(updateReqVO.getComponentName(), updateReqVO.getId());

        // 更新到数据库
        SystemMenuDO updateObj = BeanUtils.toBean(updateReqVO, SystemMenuDO.class);
        initMenuProperty(updateObj);
        menuMapper.updateById(updateObj);
    }

    /**
     * 删除菜单
     *
     * @param id 菜单 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(value = RedisKeyConstants.PERMISSION_MENU_ID_LIST, allEntries = true)
    // allEntries 清空所有缓存，因为此时不知道 id 对应的 permission 是多少。直接清理，简单有效
    public void deleteMenu(Long id) {
        // 校验是否还有子菜单
        if (menuMapper.selectCountByParentId(id) > 0) {
            throw exception(MENU_EXISTS_CHILDREN);
        }
        // 校验删除的菜单是否存在
        if (menuMapper.selectById(id) == null) {
            throw exception(MENU_NOT_EXISTS);
        }
        // 标记删除
        menuMapper.deleteById(id);
        // 删除授予给角色的权限
        permissionService.processMenuDeleted(id);
    }

    /**
     * 批量删除菜单
     *
     * @param ids 菜单 Id 列表
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(value = RedisKeyConstants.PERMISSION_MENU_ID_LIST, allEntries = true)
    public void deleteMenuList(List<Long> ids) {
        // 校验是否还有子菜单
        ids.forEach(id -> {
            if (menuMapper.selectCountByParentId(id) > 0) {
                throw exception(MENU_EXISTS_CHILDREN);
            }
        });

        // 标记删除
        menuMapper.deleteByIds(ids);
        // 删除授予给角色的权限
        ids.forEach(id -> permissionService.processMenuDeleted(id));
    }

    /**
     * 获取菜单列表
     *
     * @param reqVO 获取菜单列表请求
     * @return 菜单列表
     */
    @Override
    public List<SystemMenuDO> getMenuList(SystemMenuListReqVO reqVO) {
        return menuMapper.selectList(reqVO);
    }

    /**
     * 获取所有菜单列表
     *
     * @return 菜单列表
     */
    @Override
    public List<SystemMenuDO> getMenuList() {
        return menuMapper.selectList();
    }

    /**
     * 获取菜单列表
     *
     * @param ids 菜单 Id 集合
     * @return 菜单列表
     */
    @Override
    public List<SystemMenuDO> getMenuList(Collection<Long> ids) {
        // 当 ids 为空时，返回一个空的实例对象
        if (CollUtil.isEmpty(ids)) {
            return Lists.newArrayList();
        }
        // 避免数据库的 in 太多，拆分查询，再到内存中合并
        List<List<Long>> idList = CollUtil.split(new LinkedHashSet<>(ids), 1000);
        return idList.stream()
                .map(menuMapper::selectByIds)
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    /**
     * 过滤掉关闭的菜单及其子菜单
     *
     * @param menuList 菜单列表
     * @return 过滤后的菜单列表
     */
    @Override
    public List<SystemMenuDO> filterDisableMenus(List<SystemMenuDO> menuList) {
        if (CollUtil.isEmpty(menuList)) {
            return Collections.emptyList();
        }
        Map<Long, SystemMenuDO> menuMap = convertMap(menuList, SystemMenuDO::getId);

        // 遍历 menu 菜单，查找不是禁用的菜单，添加到 enabledMenus 结果
        List<SystemMenuDO> enabledMenus = new ArrayList<>();
        Set<Long> disabledMenuCache = new HashSet<>(); // 存下递归搜索过被禁用的菜单，防止重复的搜索
        for (SystemMenuDO menu : menuList) {
            if (isMenuDisabled(menu, menuMap, disabledMenuCache)) {
                continue;
            }
            enabledMenus.add(menu);
        }
        return enabledMenus;
    }

    /**
     * 获取菜单信息
     *
     * @param id 菜单 Id
     * @return 菜单信息
     */
    @Override
    public SystemMenuDO getMenu(Long id) {
        return menuMapper.selectById(id);
    }

    /**
     * 获取权限对应的菜单 Ids
     *
     * @param permission 权限标识
     * @return 菜单 Ids
     */
    @Override
    @Cacheable(value = RedisKeyConstants.PERMISSION_MENU_ID_LIST, key = "#permission")
    public List<Long> getMenuIdListByPermissionFromCache(String permission) {
        List<SystemMenuDO> menus = menuMapper.selectListByPermission(permission);
        return convertList(menus, SystemMenuDO::getId);
    }

    /**
     * 校验父菜单是否存在
     *
     * @param parentId 父菜单 Id
     * @param childId  当前菜单 Id
     */
    @VisibleForTesting
    void validateParentMenu(Long parentId, Long childId) {
        if (parentId == null || ID_ROOT.equals(parentId)) {
            return;
        }
        // 不能设置自己为父菜单
        if (parentId.equals(childId)) {
            throw exception(MENU_PARENT_ERROR);
        }
        SystemMenuDO menu = menuMapper.selectById(parentId);
        // 父菜单不存在
        if (menu == null) {
            throw exception(MENU_PARENT_NOT_EXISTS);
        }
        // 父菜单必须是目录或者菜单类型
        if (!MenuTypeEnum.DIR.getType().equals(menu.getType())
                && !MenuTypeEnum.MENU.getType().equals(menu.getType())) {
            throw exception(MENU_PARENT_NOT_DIR_OR_MENU);
        }
    }

    /**
     * 校验菜单是否合法
     *
     * @param parentId 父菜单 Id
     * @param name     菜单名字
     * @param id       菜单 Id
     */
    @VisibleForTesting
    void validateMenu(Long parentId, String name, Long id) {
        SystemMenuDO menu = menuMapper.selectByParentIdAndName(parentId, name);
        if (menu == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的菜单
        if (id == null) {
            throw exception(MENU_NAME_DUPLICATE);
        }
        if (!menu.getId().equals(id)) {
            throw exception(MENU_NAME_DUPLICATE);
        }
    }

    /**
     * 校验菜单组件名是否合法
     *
     * @param componentName 组件名
     * @param id            菜单 Id
     */
    @VisibleForTesting
    void validateMenuComponentName(String componentName, Long id) {
        if (StrUtil.isEmpty(componentName)) {
            return;
        }
        SystemMenuDO menu = menuMapper.selectByComponentName(componentName);
        if (menu == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的菜单
        if (id == null) {
            throw exception(MENU_COMPONENT_NAME_DUPLICATE);
        }
        if (!menu.getId().equals(id)) {
            throw exception(MENU_COMPONENT_NAME_DUPLICATE);
        }
    }

    /**
     * 初始化菜单的通用属性
     *
     * @param menu 菜单
     */
    private void initMenuProperty(SystemMenuDO menu) {
        // 菜单为按钮类型时，无需 component、icon、path 属性，进行置空
        if (MenuTypeEnum.BUTTON.getType().equals(menu.getType())) {
            menu.setComponent("").setComponentName("").setIcon("").setPath("");
        }
    }

    /**
     * 判断菜单是否被禁用
     *
     * @param node              菜单节点
     * @param menuMap           菜单映射：菜单 Id -> 菜单名
     * @param disabledMenuCache 禁用的菜单缓存
     * @return 菜单是否被禁用
     */
    private boolean isMenuDisabled(SystemMenuDO node, Map<Long, SystemMenuDO> menuMap, Set<Long> disabledMenuCache) {
        // 如果已经判定是禁用的节点，直接结束
        if (disabledMenuCache.contains(node.getId())) {
            return true;
        }

        // 1. 先判断自身是否禁用
        if (CommonStatusEnum.isDisable(node.getStatus())) {
            disabledMenuCache.add(node.getId());
            return true;
        }

        // 2. 遍历到 parentId 为根节点，则无需判断
        Long parentId = node.getParentId();
        if (ObjUtil.equal(parentId, ID_ROOT)) {
            return false;
        }

        // 3. 继续遍历 parent 节点
        SystemMenuDO parent = menuMap.get(parentId);
        if (parent == null || isMenuDisabled(parent, menuMap, disabledMenuCache)) {
            disabledMenuCache.add(node.getId());
            return true;
        }
        return false;
    }
}
