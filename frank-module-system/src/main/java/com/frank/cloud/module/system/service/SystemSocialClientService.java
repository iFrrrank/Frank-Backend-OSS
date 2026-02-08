package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.SocialTypeEnum;
import com.frank.cloud.module.system.entity.SystemSocialClientDO;
import com.frank.cloud.module.system.entity.vo.SystemSocialClientPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemSocialClientSaveReqVO;
import com.xingyuv.jushauth.model.AuthUser;

import javax.validation.Valid;

public interface SystemSocialClientService {

    /**
     * 创建社交客户端
     *
     * @param createReqVO 创建社交客户端请求
     * @return 社交客户端 Id
     */
    Long createSocialClient(@Valid SystemSocialClientSaveReqVO createReqVO);

    /**
     * 更新社交客户端
     *
     * @param updateReqVO 更新社交客户端请求
     */
    void updateSocialClient(@Valid SystemSocialClientSaveReqVO updateReqVO);

    /**
     * 删除社交客户端
     *
     * @param id 社交客户端 Id
     */
    void deleteSocialClient(Long id);

    /**
     * 获取社交客户端
     *
     * @param id 社交客户端 Id
     * @return 社交客户端
     */
    SystemSocialClientDO getSocialClient(Long id);

    /**
     * 获取社交客户端分页列表
     *
     * @param pageReqVO 分页请求
     * @return 社交客户端分页列表
     */
    PageResult<SystemSocialClientDO> getSocialClientPage(SystemSocialClientPageReqVO pageReqVO);

    /**
     * 请求社交平台，获取授权的用户
     *
     * @param socialType 社交平台类型
     * @param userType   用户类型
     * @param code       授权码
     * @param state      授权状态
     * @return 授权用户
     */
    AuthUser getAuthUser(Integer socialType, Integer userType, String code, String state);

    /**
     * 获取社交平台的授权 URL
     *
     * @param socialType  社交平台的类型 {@link SocialTypeEnum}
     * @param userType    用户类型
     * @param redirectUri 重定向 URL
     * @return 社交平台的授权 URL
     */
    String getAuthorizeUrl(Integer socialType, Integer userType, String redirectUri);
}
