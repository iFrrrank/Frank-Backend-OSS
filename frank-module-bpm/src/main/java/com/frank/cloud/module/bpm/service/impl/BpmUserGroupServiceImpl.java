package com.frank.cloud.module.bpm.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.BpmUserGroupDO;
import com.frank.cloud.module.bpm.entity.vo.BpmUserGroupPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmUserGroupSaveReqVO;
import com.frank.cloud.module.bpm.mapper.BpmUserGroupMapper;
import com.frank.cloud.module.bpm.service.BpmUserGroupService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_GROUP_NOT_EXISTS;

@Service
public class BpmUserGroupServiceImpl implements BpmUserGroupService {

    @Resource
    private BpmUserGroupMapper userGroupMapper;

    /**
     * 创建用户组
     *
     * @param createReqVO 创建用户组请求
     * @return 用户组 Id
     */
    @Override
    public Long createUserGroup(BpmUserGroupSaveReqVO createReqVO) {
        BpmUserGroupDO userGroup = BeanUtils.toBean(createReqVO, BpmUserGroupDO.class);
        userGroupMapper.insert(userGroup);
        return userGroup.getId();
    }

    /**
     * 更新用户组
     *
     * @param updateReqVO 更新用户组请求
     */
    @Override
    public void updateUserGroup(BpmUserGroupSaveReqVO updateReqVO) {
        // 校验用户组是否存在
        validateUserGroupExists(updateReqVO.getId());
        // 更新
        BpmUserGroupDO updateObj = BeanUtils.toBean(updateReqVO, BpmUserGroupDO.class);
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
    public BpmUserGroupDO getUserGroup(Long id) {
        return userGroupMapper.selectById(id);
    }

    /**
     * 获取用户组分页列表
     *
     * @param pageVO 用户组分页请求
     * @return 用户组分页列表
     */
    @Override
    public PageResult<BpmUserGroupDO> getUserGroupPage(BpmUserGroupPageReqVO pageVO) {
        return userGroupMapper.selectPage(pageVO);
    }

    /**
     * 获取指定状态的用户组列表
     *
     * @param status 状态
     * @return 用户组列表
     */
    @Override
    public List<BpmUserGroupDO> getUserGroupListByStatus(Integer status) {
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
