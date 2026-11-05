package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.util.ReUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemNotifyTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyTemplatePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyTemplateSaveReqVO;
import com.frank.cloud.module.system.mapper.SystemNotifyTemplateMapper;
import com.frank.cloud.module.system.service.SystemNotifyTemplateService;
import com.frank.cloud.module.system.utils.RedisKeyConstants;
import com.google.common.annotations.VisibleForTesting;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.NOTIFY_TEMPLATE_CODE_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.NOTIFY_TEMPLATE_NOT_EXISTS;

@Service
@Validated
@Slf4j
public class SystemNotifyTemplateServiceImpl implements SystemNotifyTemplateService {

    /**
     * 正则表达式，匹配 {} 中的变量
     */
    private static final Pattern PATTERN_PARAMS = Pattern.compile("\\{(.*?)}");

    @Resource
    private SystemNotifyTemplateMapper notifyTemplateMapper;

    /**
     * 创建站内信模版
     *
     * @param createReqVO 创建站内信模版请求
     * @return 站内信模版 Id
     */
    @Override
    public Long createNotifyTemplate(SystemNotifyTemplateSaveReqVO createReqVO) {
        // 校验站内信模板编码是否重复
        validateNotifyTemplateCodeDuplicate(null, createReqVO.getCode());

        // 插入
        SystemNotifyTemplateDO notifyTemplate = BeanUtils.toBean(createReqVO, SystemNotifyTemplateDO.class);
        notifyTemplate.setParams(parseTemplateContentParams(notifyTemplate.getContent()));
        notifyTemplateMapper.insert(notifyTemplate);
        return notifyTemplate.getId();
    }

    /**
     * 更新站内信模版
     *
     * @param updateReqVO 更新站内信模版请求
     */
    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.NOTIFY_TEMPLATE, allEntries = true)
    public void updateNotifyTemplate(SystemNotifyTemplateSaveReqVO updateReqVO) {
        // 校验站内信模版是否存在
        validateNotifyTemplateExists(updateReqVO.getId());
        // 校验站内信编码是否重复
        validateNotifyTemplateCodeDuplicate(updateReqVO.getId(), updateReqVO.getCode());

        // 更新
        SystemNotifyTemplateDO updateObj = BeanUtils.toBean(updateReqVO, SystemNotifyTemplateDO.class);
        updateObj.setParams(parseTemplateContentParams(updateObj.getContent()));
        notifyTemplateMapper.updateById(updateObj);
    }

    /**
     * 删除站内信模版
     *
     * @param id 站内信模版 Id
     */
    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.NOTIFY_TEMPLATE, allEntries = true)
    public void deleteNotifyTemplate(Long id) {
        // 校验站内信模版是否存在
        validateNotifyTemplateExists(id);
        // 删除
        notifyTemplateMapper.deleteById(id);
    }

    /**
     * 批量删除站内信模版
     *
     * @param ids 站内信模版 Ids
     */
    @Override
    @CacheEvict(cacheNames = RedisKeyConstants.NOTIFY_TEMPLATE, allEntries = true)
    public void deleteNotifyTemplateList(List<Long> ids) {
        notifyTemplateMapper.deleteByIds(ids);
    }

    /**
     * 获取站内信模版
     *
     * @param id 站内信模版 Id
     * @return 站内信模版
     */
    @Override
    public SystemNotifyTemplateDO getNotifyTemplate(Long id) {
        return notifyTemplateMapper.selectById(id);
    }

    /**
     * 获取站内信模版分页列表
     *
     * @param pageReqVO 站内信模版分页请求
     * @return 站内信模版分页列表
     */
    @Override
    public PageResult<SystemNotifyTemplateDO> getNotifyTemplatePage(SystemNotifyTemplatePageReqVO pageReqVO) {
        return notifyTemplateMapper.selectPage(pageReqVO);
    }

    /**
     * 格式化站内信模板内容
     *
     * @param content        站内信模板内容
     * @param templateParams 站内信模板参数
     * @return 格式化后的站内信模板
     */
    @Override
    public String formatNotifyTemplateContent(String content, Map<String, Object> templateParams) {
        return StrUtil.format(content, templateParams);
    }

    /**
     * 从缓存中获取站内信模板
     *
     * @param code 站内信模板编码
     * @return 站内信模板
     */
    @Override
    @Cacheable(cacheNames = RedisKeyConstants.NOTIFY_TEMPLATE, key = "#code", unless = "#result == null")
    public SystemNotifyTemplateDO getNotifyTemplateByCodeFromCache(String code) {
        return notifyTemplateMapper.selectByCode(code);
    }

    /**
     * 校验站内信模板编码是否重复
     *
     * @param id   站内信模板 Id
     * @param code 站内信模板编码
     */
    @VisibleForTesting
    void validateNotifyTemplateCodeDuplicate(Long id, String code) {
        SystemNotifyTemplateDO template = notifyTemplateMapper.selectByCode(code);
        if (template == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的字典类型
        if (id == null) {
            throw exception(NOTIFY_TEMPLATE_CODE_DUPLICATE, code);
        }
        if (!template.getId().equals(id)) {
            throw exception(NOTIFY_TEMPLATE_CODE_DUPLICATE, code);
        }
    }

    /**
     * 将站内信模板内容转换为站内信模板参数列表
     *
     * @param content 站内信模板内容
     * @return 站内信模板参数列表
     */
    @VisibleForTesting
    public List<String> parseTemplateContentParams(String content) {
        return ReUtil.findAllGroup1(PATTERN_PARAMS, content);
    }

    /**
     * 校验站内信模版是否存在
     *
     * @param id 站内信模版 Id
     */
    private void validateNotifyTemplateExists(Long id) {
        if (notifyTemplateMapper.selectById(id) == null) {
            throw exception(NOTIFY_TEMPLATE_NOT_EXISTS);
        }
    }
}
