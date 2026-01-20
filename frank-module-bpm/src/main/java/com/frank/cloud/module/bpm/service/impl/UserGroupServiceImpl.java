package com.frank.cloud.module.bpm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.UserGroupDO;
import com.frank.cloud.module.bpm.entity.vo.UserGroupSaveReqVO;
import com.frank.cloud.module.bpm.mapper.UserGroupMapper;
import com.frank.cloud.module.bpm.service.UserGroupService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class UserGroupServiceImpl implements UserGroupService {

    @Resource
    private UserGroupMapper userGroupMapper;

    /**
     * 创建用户组
     *
     * @param createReqVO 创建用户组请求
     * @return 用户组 Id
     */
    @Override
    public Long createUserGroup(UserGroupSaveReqVO createReqVO) {
        UserGroupDO userGroup = BeanUtils.toBean(createReqVO, UserGroupDO.class);
        userGroupMapper.insert(userGroup);
        return userGroup.getId();
    }
}
