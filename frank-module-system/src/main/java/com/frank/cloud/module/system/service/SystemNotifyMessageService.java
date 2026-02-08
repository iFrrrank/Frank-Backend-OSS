package com.frank.cloud.module.system.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemNotifyMessageDO;
import com.frank.cloud.module.system.entity.SystemNotifyTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyMessageMyPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyMessagePageReqVO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface SystemNotifyMessageService {

    /**
     * 获取站内信
     *
     * @param id 站内信 Id
     * @return 站内信
     */
    SystemNotifyMessageDO getNotifyMessage(Long id);

    /**
     * 获取站内信分页列表
     *
     * @param pageVO 站内信分页请求
     * @return 站内信分页列表
     */
    PageResult<SystemNotifyMessageDO> getNotifyMessagePage(SystemNotifyMessagePageReqVO pageVO);

    /**
     * 获取【我的】站内信分页列表
     *
     * @param pageReqVO 我的站内信分页请求
     * @param userId    用户 Id
     * @param userType  用户类型
     * @return 【我的】站内信分页列表
     */
    PageResult<SystemNotifyMessageDO> getMyMyNotifyMessagePage(SystemNotifyMessageMyPageReqVO pageReqVO, Long userId, Integer userType);

    /**
     * 标记站内信为已读
     *
     * @param ids      站内信 Id 集合
     * @param userId   用户 Id
     * @param userType 用户类型
     */
    void updateNotifyMessageRead(Collection<Long> ids, Long userId, Integer userType);

    /**
     * 标记所有站内信为已读
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     */
    void updateAllNotifyMessageRead(Long userId, Integer userType);

    /**
     * 获取【我的】未读站内信列表
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     * @param size     站内信数量
     * @return 站内信列表
     */
    List<SystemNotifyMessageDO> getUnreadNotifyMessageList(Long userId, Integer userType, Integer size);

    /**
     * 获取当前用户的未读站内信数量
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     * @return 未读站内信数量
     */
    Long getUnreadNotifyMessageCount(Long userId, Integer userType);

    /**
     * 创建站内信
     *
     * @param userId          用户 Id
     * @param userType        用户类型
     * @param template        模版信息
     * @param templateContent 模版内容
     * @param templateParams  模版参数
     * @return 站内信 Id
     */
    Long createNotifyMessage(Long userId, Integer userType, SystemNotifyTemplateDO template, String templateContent, Map<String, Object> templateParams);
}
