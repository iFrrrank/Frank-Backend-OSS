package com.frank.cloud.module.member.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberUserDO;
import com.frank.cloud.module.member.entity.vo.MemberUserPageReqVO;
import com.frank.cloud.module.member.entity.vo.MemberUserUpdateReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface MemberUserService {

    /**
     * 更新会员用户
     *
     * @param updateReqVO 更新会员用户请求
     */
    void updateUser(@Valid MemberUserUpdateReqVO updateReqVO);

    /**
     * 更新用户的等级和经验
     *
     * @param id         用户 Id
     * @param levelId    用户等级
     * @param experience 用户经验
     */
    void updateUserLevel(Long id, Long levelId, Integer experience);

    /**
     * 更新用户积分
     *
     * @param userId 用户 Id
     * @param point  积分数量
     * @return 更新结果
     */
    boolean updateUserPoint(Long userId, Integer point);

    /**
     * 获取会员用户详情
     *
     * @param id 会员用户 Id
     * @return 会员用户详情
     */
    MemberUserDO getUser(Long id);

    /**
     * 获取会员用户分页列表
     *
     * @param pageVO 会员用户分页请求
     * @return 会员用户分页列表
     */
    PageResult<MemberUserDO> getUserPage(@Valid MemberUserPageReqVO pageVO);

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

    /**
     * 通过手机号码查询会员用户
     *
     * @param mobile 手机号码
     * @return 会员用户
     */
    MemberUserDO getUserByMobile(String mobile);
}
