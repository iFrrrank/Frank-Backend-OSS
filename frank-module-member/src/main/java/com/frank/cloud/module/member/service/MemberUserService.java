package com.frank.cloud.module.member.service;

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
}
