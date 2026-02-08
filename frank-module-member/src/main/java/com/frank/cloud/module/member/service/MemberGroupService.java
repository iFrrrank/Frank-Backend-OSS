package com.frank.cloud.module.member.service;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberGroupDO;
import com.frank.cloud.module.member.entity.vo.MemberGroupCreateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberGroupPageReqVO;
import com.frank.cloud.module.member.entity.vo.MemberGroupUpdateReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface MemberGroupService {

    /**
     * 创建用户分组
     *
     * @param createReqVO 创建用户分组请求
     * @return 用户分组 Id
     */
    Long createGroup(@Valid MemberGroupCreateReqVO createReqVO);

    /**
     * 更新用户分组
     *
     * @param updateReqVO 更新用户分组请求
     */
    void updateGroup(@Valid MemberGroupUpdateReqVO updateReqVO);

    /**
     * 删除用户分组
     *
     * @param id 用户分组 Id
     */
    void deleteGroup(Long id);

    /**
     * 获取用户分组
     *
     * @param id 用户分组 Id
     * @return 用户分组
     */
    MemberGroupDO getGroup(Long id);

    /**
     * 获取开启状态的用户分组列表
     *
     * @return 用户分组列表
     */
    default List<MemberGroupDO> getEnableGroupList() {
        return getGroupListByStatus(CommonStatusEnum.ENABLE.getStatus());
    }

    /**
     * 获取指定状态的用户分组列表
     *
     * @param status 状态
     * @return 用户分组列表
     */
    List<MemberGroupDO> getGroupListByStatus(Integer status);

    /**
     * 获取用户分组分页列表
     *
     * @param pageVO 用户分组分页请求
     * @return 用户分组分页列表
     */
    PageResult<MemberGroupDO> getGroupPage(@Valid MemberGroupPageReqVO pageVO);

    /**
     * 获取用户分组列表
     *
     * @param ids 用户分组 Ids
     * @return 用户分组列表
     */
    List<MemberGroupDO> getGroupList(Collection<Long> ids);
}
