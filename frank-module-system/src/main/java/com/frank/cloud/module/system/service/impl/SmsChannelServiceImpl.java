package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SmsChannelDO;
import com.frank.cloud.module.system.entity.vo.SmsChannelPageReqVO;
import com.frank.cloud.module.system.entity.vo.SmsChannelSaveReqVO;
import com.frank.cloud.module.system.framework.sms.core.client.service.SmsClient;
import com.frank.cloud.module.system.framework.sms.core.client.service.SmsClientFactory;
import com.frank.cloud.module.system.framework.sms.core.property.SmsChannelProperties;
import com.frank.cloud.module.system.mapper.SmsChannelMapper;
import com.frank.cloud.module.system.service.SmsChannelService;
import com.frank.cloud.module.system.service.SmsTemplateService;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import lombok.Getter;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.Duration;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.cache.CacheUtils.buildAsyncReloadingCache;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_CHANNEL_HAS_CHILDREN;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_CHANNEL_NOT_EXISTS;

@Service
public class SmsChannelServiceImpl implements SmsChannelService {

    @Resource
    private SmsChannelMapper smsChannelMapper;

    @Resource
    private SmsClientFactory smsClientFactory;

    @Resource
    private SmsTemplateService smsTemplateService;

    /**
     * 创建短信渠道
     *
     * @param createReqVO 创建短信渠道请求
     * @return 短信渠道 Id
     */
    @Override
    public Long createSmsChannel(SmsChannelSaveReqVO createReqVO) {
        SmsChannelDO channel = BeanUtils.toBean(createReqVO, SmsChannelDO.class);
        smsChannelMapper.insert(channel);
        return channel.getId();
    }

    /**
     * {@link SmsClient} 缓存，通过它异步刷新 smsClientFactory
     */
    @Getter
    private final LoadingCache<Long, SmsClient> idClientCache = buildAsyncReloadingCache(Duration.ofSeconds(10L),
            new CacheLoader<Long, SmsClient>() {
                @Override
                public SmsClient load(Long id) {
                    // 查询，然后尝试刷新
                    SmsChannelDO channel = smsChannelMapper.selectById(id);
                    if (channel != null) {
                        SmsChannelProperties properties = BeanUtils.toBean(channel, SmsChannelProperties.class);
                        smsClientFactory.createOrUpdateSmsClient(properties);
                    }
                    return smsClientFactory.getSmsClient(id);
                }
            });
    /**
     * {@link SmsClient} 缓存，通过它异步刷新 smsClientFactory
     */
    @Getter
    private final LoadingCache<String, SmsClient> codeClientCache = buildAsyncReloadingCache(Duration.ofSeconds(60L),
            new CacheLoader<String, SmsClient>() {
                @Override
                public SmsClient load(String code) {
                    // 查询，然后尝试刷新
                    SmsChannelDO channel = smsChannelMapper.selectByCode(code);
                    if (channel != null) {
                        SmsChannelProperties properties = BeanUtils.toBean(channel, SmsChannelProperties.class);
                        smsClientFactory.createOrUpdateSmsClient(properties);
                    }
                    return smsClientFactory.getSmsClient(code);
                }
            });

    /**
     * 获取短信渠道
     *
     * @param id 短信渠道 Id
     * @return 短信渠道
     */
    @Override
    public SmsChannelDO getSmsChannel(Long id) {
        return smsChannelMapper.selectById(id);
    }

    /**
     * 更新短信渠道
     *
     * @param updateReqVO 更新短信渠道请求
     */
    @Override
    public void updateSmsChannel(SmsChannelSaveReqVO updateReqVO) {
        // 校验存在
        SmsChannelDO channel = validateSmsChannelExists(updateReqVO.getId());
        // 更新
        SmsChannelDO updateObj = BeanUtils.toBean(updateReqVO, SmsChannelDO.class);
        smsChannelMapper.updateById(updateObj);

        // 清空缓存
        clearCache(updateReqVO.getId(), channel.getCode());
    }

    /**
     * 删除短信渠道
     *
     * @param id 短信渠道 Id
     */
    @Override
    public void deleteSmsChannel(Long id) {
        // 校验短信渠道是否存在
        SmsChannelDO channel = validateSmsChannelExists(id);
        // 校验是否有在使用该账号的模版
        if (smsTemplateService.getSmsTemplateCountByChannelId(id) > 0) {
            throw exception(SMS_CHANNEL_HAS_CHILDREN);
        }
        // 删除
        smsChannelMapper.deleteById(id);

        // 清空缓存
        clearCache(id, channel.getCode());
    }

    /**
     * 获取短信客户端
     *
     * @param id 短信客户端 Id
     * @return 短信客户端
     */
    @Override
    public SmsClient getSmsClient(Long id) {
        return idClientCache.getUnchecked(id);
    }

    /**
     * 获取短信客户端
     *
     * @param channelCode 短信渠道编码
     * @return 短信客户端
     */
    @Override
    public SmsClient getSmsClient(String channelCode) {
        return codeClientCache.getUnchecked(channelCode);
    }

    /**
     * 校验短信渠道是否存在
     *
     * @param id 短信渠道 Id
     * @return 短信渠道
     */
    private SmsChannelDO validateSmsChannelExists(Long id) {
        SmsChannelDO channel = smsChannelMapper.selectById(id);
        if (channel == null) {
            throw exception(SMS_CHANNEL_NOT_EXISTS);
        }
        return channel;
    }

    /**
     * 清空指定渠道 Id 的缓存
     *
     * @param id   短信渠道 Id
     * @param code 短信渠道编码
     */
    private void clearCache(Long id, String code) {
        idClientCache.invalidate(id);
        if (StrUtil.isNotEmpty(code)) {
            codeClientCache.invalidate(code);
        }
    }

    /**
     * 获取短信渠道分页列表
     *
     * @param pageReqVO 短信渠道分页请求
     * @return 短信渠道分页列表
     */
    @Override
    public PageResult<SmsChannelDO> getSmsChannelPage(SmsChannelPageReqVO pageReqVO) {
        return smsChannelMapper.selectPage(pageReqVO);
    }

    /**
     * 获取短信渠道精简列表
     *
     * @return 短信渠道精简列表
     */
    @Override
    public List<SmsChannelDO> getSmsChannelList() {
        return smsChannelMapper.selectList();
    }
}
