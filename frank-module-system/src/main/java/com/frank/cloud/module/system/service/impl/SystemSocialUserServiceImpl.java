package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Assert;
import com.frank.cloud.framework.common.exception.ServiceException;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.SocialUserBindReqDTO;
import com.frank.cloud.module.api.dto.SocialUserRespDTO;
import com.frank.cloud.module.enums.SocialTypeEnum;
import com.frank.cloud.module.system.entity.SystemSocialUserBindDO;
import com.frank.cloud.module.system.entity.SystemSocialUserDO;
import com.frank.cloud.module.system.entity.vo.SystemSocialUserPageReqVO;
import com.frank.cloud.module.system.mapper.SystemSocialUserBindMapper;
import com.frank.cloud.module.system.mapper.SystemSocialUserMapper;
import com.frank.cloud.module.system.service.SystemSocialClientService;
import com.frank.cloud.module.system.service.SystemSocialUserService;
import com.xingyuv.jushauth.model.AuthUser;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.validation.constraints.NotNull;
import java.util.Collections;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.json.JsonUtils.toJsonString;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SOCIAL_USER_NOT_FOUND;

@Service
public class SystemSocialUserServiceImpl implements SystemSocialUserService {

    @Resource
    private SystemSocialUserBindMapper socialUserBindMapper;

    @Resource
    private SystemSocialUserMapper socialUserMapper;

    @Resource
    private SystemSocialClientService socialClientService;

    /**
     * 绑定社交用户
     *
     * @param reqDTO 绑定信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void bindSocialUser(SocialUserBindReqDTO reqDTO) {
        // 获取社交用户
        SystemSocialUserDO socialUser = authSocialUser(reqDTO.getSocialType(), reqDTO.getUserType(), reqDTO.getCode(), reqDTO.getState());
        Assert.notNull(socialUser, "社交用户不能为空");

        // 社交用户可能之前绑定过别的用户，需要进行解绑
        socialUserBindMapper.deleteByUserTypeAndSocialUserId(reqDTO.getUserType(), socialUser.getId());

        // 用户可能之前已经绑定过该社交类型，需要进行解绑
        socialUserBindMapper.deleteByUserTypeAndUserIdAndSocialType(reqDTO.getUserType(), reqDTO.getUserId(), socialUser.getType());

        // 绑定当前登录的社交用户
        SystemSocialUserBindDO socialUserBind = SystemSocialUserBindDO.builder().userId(reqDTO.getUserId()).userType(reqDTO.getUserType())
                .socialUserId(socialUser.getId()).socialType(socialUser.getType()).build();
        socialUserBindMapper.insert(socialUserBind);
    }

    /**
     * 取消绑定社交用户
     *
     * @param userId     用户 Id
     * @param userType   全局用户类型
     * @param socialType 社交平台类型 {@link SocialTypeEnum}
     * @param openid     社交平台的 openid
     */
    @Override
    public void unbindSocialUser(Long userId, Integer userType, Integer socialType, String openid) {
        // 获取 openid 对应的 SystemSocialUserDO 社交用户
        SystemSocialUserDO socialUser = socialUserMapper.selectByTypeAndOpenid(socialType, openid);
        if (socialUser == null) {
            throw exception(SOCIAL_USER_NOT_FOUND);
        }

        // 获取对应的社交绑定关系
        socialUserBindMapper.deleteByUserTypeAndUserIdAndSocialType(userType, userId, socialUser.getType());
    }

    /**
     * 获取社交用户
     *
     * @param id 社交用户 Id
     * @return 社交用户
     */
    @Override
    public SystemSocialUserDO getSocialUser(Long id) {
        return socialUserMapper.selectById(id);
    }

    /**
     * 获取社交用户分页列表
     *
     * @param pageReqVO 社交用户分页请求
     * @return 社交用户分页列表
     */
    @Override
    public PageResult<SystemSocialUserDO> getSocialUserPage(SystemSocialUserPageReqVO pageReqVO) {
        return socialUserMapper.selectPage(pageReqVO);
    }

    /**
     * 获取指定用户的社交用户列表
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     * @return 社交用户列表
     */
    @Override
    public List<SystemSocialUserDO> getSocialUserList(Long userId, Integer userType) {
        // 获取绑定
        List<SystemSocialUserBindDO> socialUserBinds = socialUserBindMapper.selectListByUserIdAndUserType(userId, userType);
        if (CollUtil.isEmpty(socialUserBinds)) {
            return Collections.emptyList();
        }
        // 获取社交用户
        return socialUserMapper.selectByIds(convertSet(socialUserBinds, SystemSocialUserBindDO::getSocialUserId));
    }

    /**
     * 获取社交用户
     * 在认证信息不正确的情况下，也会抛出 {@link ServiceException} 业务异常
     *
     * @param userType   用户类型
     * @param socialType 社交平台类型
     * @param code       授权码
     * @param state      state
     * @return 社交用户
     */
    @Override
    public SocialUserRespDTO getSocialUserByCode(Integer userType, Integer socialType, String code, String state) {
        // 获取社交用户
        SystemSocialUserDO socialUser = authSocialUser(socialType, userType, code, state);
        Assert.notNull(socialUser, "社交用户不能为空");

        // 获取绑定用户
        SystemSocialUserBindDO socialUserBind = socialUserBindMapper.selectByUserTypeAndSocialUserId(userType, socialUser.getId());
        return new SocialUserRespDTO(socialUser.getOpenid(), socialUser.getNickname(), socialUser.getAvatar(), socialUserBind != null ? socialUserBind.getUserId() : null);
    }

    /**
     * 通过 userId 获取社交用户
     *
     * @param userType   用户类型
     * @param userId     用户 Id
     * @param socialType 社交平台类型
     * @return 社交用户
     */
    @Override
    public SocialUserRespDTO getSocialUserByUserId(Integer userType, Long userId, Integer socialType) {
        // 获取绑定用户
        SystemSocialUserBindDO socialUserBind = socialUserBindMapper.selectByUserIdAndUserTypeAndSocialType(userId, userType, socialType);
        if (socialUserBind == null) {
            return null;
        }
        // 获取社交用户
        SystemSocialUserDO socialUser = socialUserMapper.selectById(socialUserBind.getSocialUserId());
        Assert.notNull(socialUser, "社交用户不能为空");
        return new SocialUserRespDTO(socialUser.getOpenid(), socialUser.getNickname(), socialUser.getAvatar(), socialUserBind.getUserId());
    }

    /**
     * 授权获取对应的社交用户
     * 如果授权失败，则会抛出 {@link ServiceException} 异常
     *
     * @param socialType 社交平台的类型 {@link SocialTypeEnum}
     * @param userType   用户类型
     * @param code       授权码
     * @param state      状态
     * @return 授权用户
     */
    @NotNull
    public SystemSocialUserDO authSocialUser(Integer socialType, Integer userType, String code, String state) {
        // 优先从 DB 中获取，因为 code 有且可以使用一次。
        // 在社交登录时，当未绑定 User 时，需要绑定登录，此时需要 code 使用两次
        SystemSocialUserDO socialUser = socialUserMapper.selectByTypeAndCodeAnState(socialType, code, state);
        if (socialUser != null) {
            return socialUser;
        }

        // 请求获取
        AuthUser authUser = socialClientService.getAuthUser(socialType, userType, code, state);
        Assert.notNull(authUser, "三方用户不能为空");

        // 保存到 DB 中
        socialUser = socialUserMapper.selectByTypeAndOpenid(socialType, authUser.getUuid());
        if (socialUser == null) {
            socialUser = new SystemSocialUserDO();
        }
        socialUser.setType(socialType).setCode(code).setState(state) // 需要保存 code + state 字段，保证后续可查询
                .setOpenid(authUser.getUuid()).setToken(authUser.getToken().getAccessToken()).setRawTokenInfo((toJsonString(authUser.getToken())))
                .setNickname(authUser.getNickname()).setAvatar(authUser.getAvatar()).setRawUserInfo(toJsonString(authUser.getRawUserInfo()));
        if (socialUser.getId() == null) {
            socialUserMapper.insert(socialUser);
        } else {
            socialUserMapper.updateById(socialUser);
        }
        return socialUser;
    }
}
