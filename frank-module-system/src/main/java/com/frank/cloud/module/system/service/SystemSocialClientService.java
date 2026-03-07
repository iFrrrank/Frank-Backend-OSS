package com.frank.cloud.module.system.service;

import cn.binarywang.wx.miniapp.bean.WxMaPhoneNumberInfo;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.SocialWxQrcodeReqDTO;
import com.frank.cloud.module.api.dto.SocialWxaOrderNotifyConfirmReceiveReqDTO;
import com.frank.cloud.module.api.dto.SocialWxaOrderUploadShippingInfoReqDTO;
import com.frank.cloud.module.api.dto.SocialWxaSubscribeMessageSendReqDTO;
import com.frank.cloud.module.enums.SocialTypeEnum;
import com.frank.cloud.module.system.entity.SystemSocialClientDO;
import com.frank.cloud.module.system.entity.vo.SystemSocialClientPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemSocialClientSaveReqVO;
import com.xingyuv.jushauth.model.AuthUser;
import me.chanjar.weixin.common.bean.WxJsapiSignature;
import me.chanjar.weixin.common.bean.subscribemsg.TemplateInfo;

import javax.validation.Valid;
import java.util.List;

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

    /**
     * 创建微信公众号的 JS SDK 初始化所需的签名
     *
     * @param userType 用户类型
     * @param url      访问的 URL 地址
     * @return 签名
     */
    WxJsapiSignature createWxMpJsapiSignature(Integer userType, String url);

    /**
     * 获取微信小程序的手机信息
     *
     * @param userType  用户类型
     * @param phoneCode 手机授权码
     * @return 手机信息
     */
    WxMaPhoneNumberInfo getWxMaPhoneNumberInfo(Integer userType, String phoneCode);

    /**
     * 获取小程序二维码
     *
     * @param reqVO 获取小程序二维码请求
     * @return 小程序二维码
     */
    byte[] getWxaQrcode(SocialWxQrcodeReqDTO reqVO);

    /**
     * 获取微信小程订阅模板
     * 缓存目的：考虑到微信小程序订阅消息选择好模版后几乎不会变动，缓存增加查询效率
     *
     * @param userType 用户类型
     * @return 微信小程订阅模板
     */
    List<TemplateInfo> getSubscribeTemplateList(Integer userType);

    /**
     * 发送微信小程序订阅消息
     *
     * @param reqDTO     微信小程序订阅消息发送请求
     * @param templateId 微信小程订阅模板 Id
     * @param openId     会员 openId
     */
    void sendSubscribeMessage(SocialWxaSubscribeMessageSendReqDTO reqDTO, String templateId, String openId);

    /**
     * 上传订单发货到微信小程序
     *
     * @param userType 用户类型
     * @param reqDTO   小程序订单上传购物详情请求
     */
    void uploadWxaOrderShippingInfo(Integer userType, SocialWxaOrderUploadShippingInfoReqDTO reqDTO);

    /**
     * 通知订单收货到微信小程序
     *
     * @param userType 用户类型
     * @param reqDTO   小程序订单上传购物详情请求
     */
    void notifyWxaOrderConfirmReceive(Integer userType, SocialWxaOrderNotifyConfirmReceiveReqDTO reqDTO);
}
