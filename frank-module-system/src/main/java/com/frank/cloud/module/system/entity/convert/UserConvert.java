package com.frank.cloud.module.system.entity.convert;

import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.DeptDO;
import com.frank.cloud.module.system.entity.PostDO;
import com.frank.cloud.module.system.entity.RoleDO;
import com.frank.cloud.module.system.entity.SocialUserDO;
import com.frank.cloud.module.system.entity.UserDO;
import com.frank.cloud.module.system.entity.vo.DeptSimpleRespVO;
import com.frank.cloud.module.system.entity.vo.PostSimpleRespVO;
import com.frank.cloud.module.system.entity.vo.RoleSimpleRespVO;
import com.frank.cloud.module.system.entity.vo.UserProfileRespVO;
import com.frank.cloud.module.system.entity.vo.UserRespVO;
import com.frank.cloud.module.system.entity.vo.UserSimpleRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

@Mapper
public interface UserConvert {

    UserConvert INSTANCE = Mappers.getMapper(UserConvert.class);

    default List<UserRespVO> convertList(List<UserDO> list, Map<Long, DeptDO> deptMap) {
        return CollectionUtils.convertList(list, user -> convert(user, deptMap.get(user.getDeptId())));
    }

    default UserRespVO convert(UserDO user, DeptDO dept) {
        UserRespVO userVO = BeanUtils.toBean(user, UserRespVO.class);
        if (dept != null) {
            userVO.setDeptName(dept.getName());
        }
        return userVO;
    }

    default UserProfileRespVO convert(UserDO user, List<RoleDO> userRoles, DeptDO dept, List<PostDO> posts, List<SocialUserDO> socialUsers) {
        UserProfileRespVO userVO = BeanUtils.toBean(user, UserProfileRespVO.class);
        userVO.setRoles(BeanUtils.toBean(userRoles, RoleSimpleRespVO.class));
        userVO.setDept(BeanUtils.toBean(dept, DeptSimpleRespVO.class));
        userVO.setPosts(BeanUtils.toBean(posts, PostSimpleRespVO.class));
        userVO.setSocialUsers(BeanUtils.toBean(socialUsers, UserProfileRespVO.SocialUser.class));
        return userVO;
    }

    default List<UserSimpleRespVO> convertSimpleList(List<UserDO> list, Map<Long, DeptDO> deptMap) {
        return CollectionUtils.convertList(list, user -> {
            UserSimpleRespVO userVO = BeanUtils.toBean(user, UserSimpleRespVO.class);
            MapUtils.findAndThen(deptMap, user.getDeptId(), dept -> userVO.setDeptName(dept.getName()));
            return userVO;
        });
    }
}

