package com.frank.cloud.module.member.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberGroupDO;
import com.frank.cloud.module.member.entity.convert.MemberGroupConvert;
import com.frank.cloud.module.member.entity.vo.MemberGroupCreateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberGroupPageReqVO;
import com.frank.cloud.module.member.entity.vo.MemberGroupUpdateReqVO;
import com.frank.cloud.module.member.mapper.MemberGroupMapper;
import com.frank.cloud.module.member.service.MemberGroupService;
import com.frank.cloud.module.member.service.MemberUserService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.GROUP_HAS_USER;
import static com.frank.cloud.module.constants.ErrorCodeConstants.GROUP_NOT_EXISTS;

@Service
public class MemberGroupServiceImpl implements MemberGroupService {

    @Resource
    private MemberGroupMapper memberGroupMapper;

    @Resource
    private MemberUserService memberUserService;

    /**
     * 创建用户分组
     *
     * @param createReqVO 创建用户分组请求
     * @return 用户分组 Id
     */
    @Override
    public Long createGroup(MemberGroupCreateReqVO createReqVO) {
        // 插入
        MemberGroupDO group = MemberGroupConvert.INSTANCE.convert(createReqVO);
        memberGroupMapper.insert(group);
        // 返回
        return group.getId();
    }

    /**
     * 更新用户分组
     *
     * @param updateReqVO 更新用户分组请求
     */
    @Override
    public void updateGroup(MemberGroupUpdateReqVO updateReqVO) {
        // 校验存在
        validateGroupExists(updateReqVO.getId());
        // 更新
        MemberGroupDO updateObj = MemberGroupConvert.INSTANCE.convert(updateReqVO);
        memberGroupMapper.updateById(updateObj);
    }

    /**
     * 删除用户分组
     *
     * @param id 用户分组 Id
     */
    @Override
    public void deleteGroup(Long id) {
        // 校验用户分组是否存在
        validateGroupExists(id);
        // 校验分组下是否有用户
        validateGroupHasUser(id);
        // 删除
        memberGroupMapper.deleteById(id);
    }

    /**
     * 获取用户分组
     *
     * @param id 用户分组 Id
     * @return 用户分组
     */
    @Override
    public MemberGroupDO getGroup(Long id) {
        return memberGroupMapper.selectById(id);
    }

    /**
     * 获取指定状态的用户分组列表
     *
     * @param status 状态
     * @return 用户分组列表
     */
    @Override
    public List<MemberGroupDO> getGroupListByStatus(Integer status) {
        return memberGroupMapper.selectListByStatus(status);
    }

    /**
     * 获取用户分组分页列表
     *
     * @param pageVO 用户分组分页请求
     * @return 用户分组分页列表
     */
    @Override
    public PageResult<MemberGroupDO> getGroupPage(MemberGroupPageReqVO pageVO) {
        return memberGroupMapper.selectPage(pageVO);
    }

    /**
     * 获取用户分组列表
     *
     * @param ids 用户分组 Ids
     * @return 用户分组列表
     */
    @Override
    public List<MemberGroupDO> getGroupList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return memberGroupMapper.selectByIds(ids);
    }

    /**
     * 校验用户分组是否存在
     *
     * @param id 用户分组 Id
     */
    void validateGroupExists(Long id) {
        if (memberGroupMapper.selectById(id) == null) {
            throw exception(GROUP_NOT_EXISTS);
        }
    }

    /**
     * 校验分组下是否有用户
     *
     * @param id 用户分组 Id
     */
    void validateGroupHasUser(Long id) {
        Long count = memberUserService.getUserCountByGroupId(id);
        if (count > 0) {
            throw exception(GROUP_HAS_USER);
        }
    }
}
