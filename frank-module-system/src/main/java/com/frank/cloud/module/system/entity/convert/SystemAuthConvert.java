package com.frank.cloud.module.system.entity.convert;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.dto.SmsCodeUseReqDTO;
import com.frank.cloud.module.enums.MenuTypeEnum;
import com.frank.cloud.module.system.entity.SystemMenuDO;
import com.frank.cloud.module.system.entity.SystemOAuth2AccessTokenDO;
import com.frank.cloud.module.system.entity.SystemRoleDO;
import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.entity.vo.SystemAuthLoginRespVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthPermissionInfoRespVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthSmsLoginReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.filterList;
import static com.frank.cloud.module.system.entity.SystemMenuDO.ID_ROOT;

@Mapper
public interface SystemAuthConvert {

    SystemAuthConvert INSTANCE = Mappers.getMapper(SystemAuthConvert.class);

    SystemAuthLoginRespVO convert(SystemOAuth2AccessTokenDO bean);

    default SystemAuthPermissionInfoRespVO convert(SystemUserDO user, List<SystemRoleDO> roleList, List<SystemMenuDO> menuList) {
        return SystemAuthPermissionInfoRespVO.builder()
                .user(BeanUtils.toBean(user, SystemAuthPermissionInfoRespVO.SystemUserVO.class))
                .roles(convertSet(roleList, SystemRoleDO::getCode))
                // 权限标识信息
                .permissions(convertSet(menuList, SystemMenuDO::getPermission))
                // 菜单树
                .menus(buildMenuTree(menuList))
                .build();
    }

    SmsCodeUseReqDTO convert(SystemAuthSmsLoginReqVO reqVO, Integer scene, String usedIp);

    /**
     * 将菜单列表，构建成菜单树
     *
     * @param menuList 菜单列表
     * @return 菜单树
     */
    default List<SystemAuthPermissionInfoRespVO.SystemMenuVO> buildMenuTree(List<SystemMenuDO> menuList) {
        if (CollUtil.isEmpty(menuList)) {
            return Collections.emptyList();
        }
        // 移除按钮
        menuList.removeIf(menu -> menu.getType().equals(MenuTypeEnum.BUTTON.getType()));
        // 排序，保证菜单的有序性
        menuList.sort(Comparator.comparing(SystemMenuDO::getSort));

        // 构建菜单树
        // 使用 LinkedHashMap 的原因，是为了排序 。实际也可以用 Stream API ，就是太丑了。
        Map<Long, SystemAuthPermissionInfoRespVO.SystemMenuVO> treeNodeMap = new LinkedHashMap<>();
        menuList.forEach(menu -> treeNodeMap.put(menu.getId(), SystemAuthConvert.INSTANCE.convertTreeNode(menu)));
        // 处理父子关系
        treeNodeMap.values().stream().filter(node -> !node.getParentId().equals(ID_ROOT)).forEach(childNode -> {
            // 获取父节点
            SystemAuthPermissionInfoRespVO.SystemMenuVO parentNode = treeNodeMap.get(childNode.getParentId());
            if (parentNode == null) {
                LoggerFactory.getLogger(getClass()).error("[buildRouterTree][resource({}) 找不到父资源({})]",
                        childNode.getId(), childNode.getParentId());
                return;
            }
            // 将自己添加到父节点中
            if (parentNode.getChildren() == null) {
                parentNode.setChildren(new ArrayList<>());
            }
            parentNode.getChildren().add(childNode);
        });
        // 获取到所有的根节点
        return filterList(treeNodeMap.values(), node -> ID_ROOT.equals(node.getParentId()));
    }

    SystemAuthPermissionInfoRespVO.SystemMenuVO convertTreeNode(SystemMenuDO menu);
}
