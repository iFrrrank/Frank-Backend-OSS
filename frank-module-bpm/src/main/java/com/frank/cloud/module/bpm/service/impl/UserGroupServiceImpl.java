package com.frank.cloud.module.bpm.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.UserGroupDO;
import com.frank.cloud.module.bpm.entity.vo.UserGroupPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.UserGroupSaveReqVO;
import com.frank.cloud.module.bpm.mapper.UserGroupMapper;
import com.frank.cloud.module.bpm.service.UserGroupService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_GROUP_NOT_EXISTS;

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

    /**
     * 更新用户组
     *
     * @param updateReqVO 更新用户组请求
     */
    @Override
    public void updateUserGroup(UserGroupSaveReqVO updateReqVO) {
        // 校验用户组是否存在
        validateUserGroupExists(updateReqVO.getId());
        // 更新
        UserGroupDO updateObj = BeanUtils.toBean(updateReqVO, UserGroupDO.class);
        userGroupMapper.updateById(updateObj);
    }

    /**
     * 删除用户组
     *
     * @param id 用户组 Id
     */
    @Override
    public void deleteUserGroup(Long id) {
        // 校验用户组是否存在
        validateUserGroupExists(id);
        // 删除
        userGroupMapper.deleteById(id);
    }

    /**
     * 获取用户组
     *
     * @param id 用户组 Id
     * @return 用户组
     */
    @Override
    public UserGroupDO getUserGroup(Long id) {
        return userGroupMapper.selectById(id);
    }

    /**
     * 获取用户组分页列表
     *
     * @param pageVO 用户组分页请求
     * @return 用户组分页列表
     */
    @Override
    public PageResult<UserGroupDO> getUserGroupPage(UserGroupPageReqVO pageVO) {
        return userGroupMapper.selectPage(pageVO);
    }

    /**
     * 获取指定状态的用户组列表
     *
     * @param status 状态
     * @return 用户组列表
     */
    @Override
    public List<UserGroupDO> getUserGroupListByStatus(Integer status) {
        return userGroupMapper.selectListByStatus(status);
    }

    /**
     * 校验用户组是否存在
     *
     * @param id 用户组 Id
     */
    private void validateUserGroupExists(Long id) {
        if (userGroupMapper.selectById(id) == null) {
            throw exception(USER_GROUP_NOT_EXISTS);
        }
    }
}
