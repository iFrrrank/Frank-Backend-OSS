package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SmsChannelDO;
import com.frank.cloud.module.system.entity.vo.SmsChannelSaveReqVO;
import com.frank.cloud.module.system.framework.sms.core.client.service.SmsClient;
import com.frank.cloud.module.system.framework.sms.core.client.service.SmsClientFactory;
import com.frank.cloud.module.system.framework.sms.core.property.SmsChannelProperties;
import com.frank.cloud.module.system.mapper.SmsChannelMapper;
import com.frank.cloud.module.system.service.SmsChannelService;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import lombok.Getter;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.Duration;

import static com.frank.cloud.framework.common.util.cache.CacheUtils.buildAsyncReloadingCache;

@Service
public class SmsChannelServiceImpl implements SmsChannelService {

    @Resource
    private SmsChannelMapper smsChannelMapper;

    @Resource
    private SmsClientFactory smsClientFactory;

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
     * 获取短信客户端
     *
     * @param id 短信客户端 Id
     * @return 短信客户端
     */
    @Override
    public SmsClient getSmsClient(Long id) {
        return idClientCache.getUnchecked(id);
    }
}
