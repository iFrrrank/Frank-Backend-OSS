package com.frank.cloud.module.system.entity.convert;

import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemDeptDO;
import com.frank.cloud.module.system.entity.SystemPostDO;
import com.frank.cloud.module.system.entity.SystemRoleDO;
import com.frank.cloud.module.system.entity.SystemSocialUserDO;
import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.entity.vo.SystemDeptSimpleRespVO;
import com.frank.cloud.module.system.entity.vo.SystemPostSimpleRespVO;
import com.frank.cloud.module.system.entity.vo.SystemRoleSimpleRespVO;
import com.frank.cloud.module.system.entity.vo.SystemUserProfileRespVO;
import com.frank.cloud.module.system.entity.vo.SystemUserRespVO;
import com.frank.cloud.module.system.entity.vo.SystemUserSimpleRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

@Mapper
public interface SystemUserConvert {

    SystemUserConvert INSTANCE = Mappers.getMapper(SystemUserConvert.class);

    default List<SystemUserRespVO> convertList(List<SystemUserDO> list, Map<Long, SystemDeptDO> deptMap) {
        return CollectionUtils.convertList(list, user -> convert(user, deptMap.get(user.getDeptId())));
    }

    default SystemUserRespVO convert(SystemUserDO user, SystemDeptDO dept) {
        SystemUserRespVO userVO = BeanUtils.toBean(user, SystemUserRespVO.class);
        if (dept != null) {
            userVO.setDeptName(dept.getName());
        }
        return userVO;
    }

    default SystemUserProfileRespVO convert(SystemUserDO user, List<SystemRoleDO> userRoles, SystemDeptDO dept, List<SystemPostDO> posts, List<SystemSocialUserDO> socialUsers) {
        SystemUserProfileRespVO userVO = BeanUtils.toBean(user, SystemUserProfileRespVO.class);
        userVO.setRoles(BeanUtils.toBean(userRoles, SystemRoleSimpleRespVO.class));
        userVO.setDept(BeanUtils.toBean(dept, SystemDeptSimpleRespVO.class));
        userVO.setPosts(BeanUtils.toBean(posts, SystemPostSimpleRespVO.class));
        userVO.setSocialUsers(BeanUtils.toBean(socialUsers, SystemUserProfileRespVO.SocialUser.class));
        return userVO;
    }

    default List<SystemUserSimpleRespVO> convertSimpleList(List<SystemUserDO> list, Map<Long, SystemDeptDO> deptMap) {
        return CollectionUtils.convertList(list, user -> {
            SystemUserSimpleRespVO userVO = BeanUtils.toBean(user, SystemUserSimpleRespVO.class);
            MapUtils.findAndThen(deptMap, user.getDeptId(), dept -> userVO.setDeptName(dept.getName()));
            return userVO;
        });
    }
}

