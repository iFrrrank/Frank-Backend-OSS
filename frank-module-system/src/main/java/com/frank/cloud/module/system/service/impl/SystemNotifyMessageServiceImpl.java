package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.system.entity.SystemNotifyMessageDO;
import com.frank.cloud.module.system.entity.SystemNotifyTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyMessageMyPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyMessagePageReqVO;
import com.frank.cloud.module.system.mapper.SystemNotifyMessageMapper;
import com.frank.cloud.module.system.service.SystemNotifyMessageService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Map;

@Service
@Validated
public class SystemNotifyMessageServiceImpl implements SystemNotifyMessageService {

    @Resource
    private SystemNotifyMessageMapper notifyMessageMapper;

    /**
     * 获取站内信
     *
     * @param id 站内信 Id
     * @return 站内信
     */
    @Override
    public SystemNotifyMessageDO getNotifyMessage(Long id) {
        return notifyMessageMapper.selectById(id);
    }

    /**
     * 获取站内信分页列表
     *
     * @param pageVO 站内信分页请求
     * @return 站内信分页列表
     */
    @Override
    public PageResult<SystemNotifyMessageDO> getNotifyMessagePage(SystemNotifyMessagePageReqVO pageVO) {
        return notifyMessageMapper.selectPage(pageVO);
    }

    /**
     * 获取【我的】站内信分页列表
     *
     * @param pageReqVO 我的站内信分页请求
     * @param userId    用户 Id
     * @param userType  用户类型
     * @return 【我的】站内信分页列表
     */
    @Override
    public PageResult<SystemNotifyMessageDO> getMyMyNotifyMessagePage(SystemNotifyMessageMyPageReqVO pageReqVO, Long userId, Integer userType) {
        return notifyMessageMapper.selectPage(pageReqVO, userId, userType);
    }

    /**
     * 标记站内信为已读
     *
     * @param ids      站内信 Id 集合
     * @param userId   用户 Id
     * @param userType 用户类型
     */
    @Override
    public void updateNotifyMessageRead(Collection<Long> ids, Long userId, Integer userType) {
        notifyMessageMapper.updateListRead(ids, userId, userType);
    }

    /**
     * 标记所有站内信为已读
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     */
    @Override
    public void updateAllNotifyMessageRead(Long userId, Integer userType) {
        notifyMessageMapper.updateListRead(userId, userType);
    }

    /**
     * 获取【我的】未读站内信列表
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     * @param size     站内信数量
     * @return 站内信列表
     */
    @Override
    public List<SystemNotifyMessageDO> getUnreadNotifyMessageList(Long userId, Integer userType, Integer size) {
        return notifyMessageMapper.selectUnreadListByUserIdAndUserType(userId, userType, size);
    }

    /**
     * 获取当前用户的未读站内信数量
     *
     * @param userId   用户 Id
     * @param userType 用户类型
     * @return 未读站内信数量
     */
    @Override
    public Long getUnreadNotifyMessageCount(Long userId, Integer userType) {
        return notifyMessageMapper.selectUnreadCountByUserIdAndUserType(userId, userType);
    }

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
    @Override
    public Long createNotifyMessage(Long userId, Integer userType, SystemNotifyTemplateDO template, String templateContent, Map<String, Object> templateParams) {
        SystemNotifyMessageDO message = new SystemNotifyMessageDO().setUserId(userId).setUserType(userType)
                .setTemplateId(template.getId()).setTemplateCode(template.getCode())
                .setTemplateType(template.getType()).setTemplateNickname(template.getNickname())
                .setTemplateContent(templateContent).setTemplateParams(templateParams).setReadStatus(false);
        notifyMessageMapper.insert(message);
        return message.getId();
    }
}
