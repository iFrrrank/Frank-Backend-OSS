package com.frank.cloud.module.member.service;

import com.frank.cloud.module.member.entity.MemberUserDO;

import java.util.Collection;
import java.util.List;

public interface MemberUserService {

    /**
     * 获取指定用户分组下的用户数量
     *
     * @param groupId 用户分组 Id
     * @return 用户数量
     */
    Long getUserCountByGroupId(Long groupId);

    /**
     * 获取指定用户等级下的用户数量
     *
     * @param levelId 用户等级 Id
     * @return 用户数量
     */
    Long getUserCountByLevelId(Long levelId);

    /**
     * 通过用户昵称模糊匹配会员列表
     *
     * @param nickname 用户昵称，模糊匹配
     * @return 会员列表
     */
    List<MemberUserDO> getUserListByNickname(String nickname);

    /**
     * 获取会员列表
     *
     * @param ids 会员 Ids
     * @return 会员列表
     */
    List<MemberUserDO> getUserList(Collection<Long> ids);

    /**
     * 获取指定会员标签下的用户数量
     *
     * @param tagId 会员标签 Id
     * @return 用户数量
     */
    Long getUserCountByTagId(Long tagId);
}
