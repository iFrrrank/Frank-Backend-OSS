package com.frank.cloud.module.member.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.SmsCodeApi;
import com.frank.cloud.module.api.SocialClientApi;
import com.frank.cloud.module.member.entity.MemberUserDO;
import com.frank.cloud.module.member.entity.convert.MemberUserConvert;
import com.frank.cloud.module.member.entity.vo.MemberUserPageReqVO;
import com.frank.cloud.module.member.entity.vo.MemberUserUpdateReqVO;
import com.frank.cloud.module.member.mapper.MemberUserMapper;
import com.frank.cloud.module.member.service.MemberUserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_MOBILE_USED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.USER_NOT_EXISTS;

@Service
public class MemberUserServiceImpl implements MemberUserService {

    @Resource
    private MemberUserMapper memberUserMapper;

    @Resource
    private SmsCodeApi smsCodeApi;

    @Resource
    private SocialClientApi socialClientApi;

    @Resource
    private PasswordEncoder passwordEncoder;

    /**
     * 更新会员用户
     *
     * @param updateReqVO 更新会员用户请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateUser(MemberUserUpdateReqVO updateReqVO) {
        // 校验会员用户是否存在
        validateUserExists(updateReqVO.getId());
        // 校验手机号码是否唯一
        validateMobileUnique(updateReqVO.getId(), updateReqVO.getMobile());
        // 更新
        MemberUserDO updateObj = MemberUserConvert.INSTANCE.convert(updateReqVO);
        memberUserMapper.updateById(updateObj);
    }

    /**
     * 更新用户的等级和经验
     *
     * @param id         用户 Id
     * @param levelId    用户等级
     * @param experience 用户经验
     */
    @Override
    public void updateUserLevel(Long id, Long levelId, Integer experience) {
        // 0 代表无等级：防止 UpdateById 时，会被过滤掉的问题
        levelId = ObjectUtil.defaultIfNull(levelId, 0L);
        memberUserMapper.updateById(new MemberUserDO().setId(id).setLevelId(levelId).setExperience(experience));
    }

    /**
     * 更新用户积分
     *
     * @param userId 用户 Id
     * @param point  积分数量
     * @return 更新结果
     */
    @Override
    public boolean updateUserPoint(Long userId, Integer point) {
        if (point > 0) {
            memberUserMapper.updatePointIncr(userId, point);
        } else if (point < 0) {
            return memberUserMapper.updatePointDecr(userId, point) > 0;
        }
        return true;
    }

    /**
     * 获取会员用户详情
     *
     * @param id 会员用户 Id
     * @return 会员用户详情
     */
    @Override
    public MemberUserDO getUser(Long id) {
        return memberUserMapper.selectById(id);
    }

    /**
     * 获取会员用户分页列表
     *
     * @param pageVO 会员用户分页请求
     * @return 会员用户分页列表
     */
    @Override
    public PageResult<MemberUserDO> getUserPage(MemberUserPageReqVO pageVO) {
        return memberUserMapper.selectPage(pageVO);
    }

    /**
     * 获取指定用户分组下的用户数量
     *
     * @param groupId 用户分组 Id
     * @return 用户数量
     */
    @Override
    public Long getUserCountByGroupId(Long groupId) {
        return memberUserMapper.selectCountByGroupId(groupId);
    }

    /**
     * 获取指定用户等级下的用户数量
     *
     * @param levelId 用户等级 Id
     * @return 用户数量
     */
    @Override
    public Long getUserCountByLevelId(Long levelId) {
        return memberUserMapper.selectCountByLevelId(levelId);
    }

    /**
     * 通过用户昵称模糊匹配会员列表
     *
     * @param nickname 用户昵称，模糊匹配
     * @return 会员列表
     */
    @Override
    public List<MemberUserDO> getUserListByNickname(String nickname) {
        return memberUserMapper.selectListByNicknameLike(nickname);
    }

    /**
     * 获取会员列表
     *
     * @param ids 会员 Ids
     * @return 会员列表
     */
    @Override
    public List<MemberUserDO> getUserList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return memberUserMapper.selectByIds(ids);
    }

    /**
     * 获取指定会员标签下的用户数量
     *
     * @param tagId 会员标签 Id
     * @return 用户数量
     */
    @Override
    public Long getUserCountByTagId(Long tagId) {
        return memberUserMapper.selectCountByTagId(tagId);
    }

    /**
     * 通过手机号码查询会员用户
     *
     * @param mobile 手机号码
     * @return 会员用户
     */
    @Override
    public MemberUserDO getUserByMobile(String mobile) {
        return memberUserMapper.selectByMobile(mobile);
    }

    /**
     * 校验会员用户是否存在
     *
     * @param id 会员用户 Id
     */
    void validateUserExists(Long id) {
        if (id == null) {
            return;
        }
        if (memberUserMapper.selectById(id) == null) {
            throw exception(USER_NOT_EXISTS);
        }
    }

    /**
     * 校验手机号码是否唯一
     *
     * @param id     会员用户 Id
     * @param mobile 手机号码
     */
    void validateMobileUnique(Long id, String mobile) {
        if (StrUtil.isBlank(mobile)) {
            return;
        }
        MemberUserDO user = memberUserMapper.selectByMobile(mobile);
        if (user == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的用户
        if (id == null) {
            throw exception(USER_MOBILE_USED, mobile);
        }
        if (!user.getId().equals(id)) {
            throw exception(USER_MOBILE_USED, mobile);
        }
    }
}
