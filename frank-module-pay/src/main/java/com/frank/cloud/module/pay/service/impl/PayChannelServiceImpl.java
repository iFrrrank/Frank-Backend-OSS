package com.frank.cloud.module.pay.service.impl;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.exception.ServiceException;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.module.enums.PayChannelEnum;
import com.frank.cloud.module.pay.entity.PayChannelDO;
import com.frank.cloud.module.pay.entity.convert.PayChannelConvert;
import com.frank.cloud.module.pay.entity.vo.PayChannelCreateReqVO;
import com.frank.cloud.module.pay.entity.vo.PayChannelUpdateReqVO;
import com.frank.cloud.module.pay.framework.pay.core.client.PayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.PayClientConfig;
import com.frank.cloud.module.pay.framework.pay.core.client.PayClientFactory;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.NonePayClientConfig;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.alipay.AlipayPayClientConfig;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.weixin.WxPayClientConfig;
import com.frank.cloud.module.pay.mapper.PayChannelMapper;
import com.frank.cloud.module.pay.service.PayChannelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CHANNEL_EXIST_SAME_CHANNEL_ERROR;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CHANNEL_IS_DISABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CHANNEL_NOT_FOUND;

@Service
@Slf4j
@Validated
public class PayChannelServiceImpl implements PayChannelService {

    @Resource
    private PayChannelMapper payChannelMapper;

    @Resource
    private Validator validator;

    @Resource
    private PayClientFactory payClientFactory;

    /**
     * 创建支付渠道
     *
     * @param createReqVO 创建支付渠道请求
     * @return 支付渠道 Id
     */
    @Override
    public Long createChannel(PayChannelCreateReqVO createReqVO) {
        // 断言是否有重复的
        PayChannelDO dbChannel = getChannelByAppIdAndCode(createReqVO.getAppId(), createReqVO.getCode());
        if (dbChannel != null) {
            throw exception(CHANNEL_EXIST_SAME_CHANNEL_ERROR);
        }

        // 新增渠道
        PayChannelDO channel = PayChannelConvert.INSTANCE.convert(createReqVO).setConfig(parseConfig(createReqVO.getCode(), createReqVO.getConfig()));
        payChannelMapper.insert(channel);
        return channel.getId();
    }

    /**
     * 更新支付渠道
     *
     * @param updateReqVO 更新支付渠道请求
     */
    @Override
    public void updateChannel(PayChannelUpdateReqVO updateReqVO) {
        // 校验支付渠道是否存在
        PayChannelDO dbChannel = validateChannelExists(updateReqVO.getId());

        // 更新
        PayChannelDO channel = PayChannelConvert.INSTANCE.convert(updateReqVO).setConfig(parseConfig(dbChannel.getCode(), updateReqVO.getConfig()));
        payChannelMapper.updateById(channel);
    }

    /**
     * 删除支付渠道
     *
     * @param id 支付渠道 Id
     */
    @Override
    public void deleteChannel(Long id) {
        // 校验存在
        validateChannelExists(id);
        // 删除
        payChannelMapper.deleteById(id);
    }

    /**
     * 获取支付渠道
     *
     * @param id 支付渠道 Id
     * @return 支付渠道
     */
    @Override
    public PayChannelDO getChannel(Long id) {
        return payChannelMapper.selectById(id);
    }

    /**
     * 获取指定应用的开启的支付渠道编码列表
     *
     * @param appId 支付应用 Id
     * @return 渠道列表
     */
    @Override
    public List<PayChannelDO> getEnableChannelList(Long appId) {
        return payChannelMapper.selectListByAppId(appId, CommonStatusEnum.ENABLE.getStatus());
    }

    /**
     * 根据条件获取支付渠道
     *
     * @param appId 支付应用 Id
     * @param code  渠道编码
     * @return 支付渠道
     */
    @Override
    public PayChannelDO getChannelByAppIdAndCode(Long appId, String code) {
        return payChannelMapper.selectByAppIdAndCode(appId, code);
    }

    /**
     * 根据支付应用 ID 集合，获得支付渠道列表
     *
     * @param appIds 支付应用 Id 集合
     * @return 支付渠道列表
     */
    @Override
    public List<PayChannelDO> getChannelListByAppIds(Collection<Long> appIds) {
        return payChannelMapper.selectListByAppIds(appIds);
    }

    /**
     * 获取指定支付渠道 Id 的支付客户端
     *
     * @param channelId 支付渠道 Id
     * @return 支付客户端
     */
    @Override
    public PayClient getPayClient(Long channelId) {
        PayChannelDO channel = validPayChannel(channelId);
        return payClientFactory.createOrUpdatePayClient(channelId, channel.getCode(), channel.getConfig());
    }

    /**
     * 校验支付渠道的合法性
     * 如果不合法，抛出 {@link ServiceException} 业务异常
     *
     * @param id 支付渠道 Id
     * @return 支付渠道信息
     */
    @Override
    public PayChannelDO validPayChannel(Long id) {
        PayChannelDO channel = payChannelMapper.selectById(id);
        validPayChannel(channel);
        return channel;
    }

    /**
     * 校验支付渠道的合法性
     * 如果不合法，抛出 {@link ServiceException} 业务异常
     *
     * @param appId 支付应用 Id
     * @param code  支付渠道编码
     * @return 支付渠道
     */
    @Override
    public PayChannelDO validPayChannel(Long appId, String code) {
        PayChannelDO channel = payChannelMapper.selectByAppIdAndCode(appId, code);
        validPayChannel(channel);
        return channel;
    }

    /**
     * 校验支付渠道
     *
     * @param channel 支付渠道
     */
    private void validPayChannel(PayChannelDO channel) {
        if (channel == null) {
            throw exception(CHANNEL_NOT_FOUND);
        }
        if (CommonStatusEnum.DISABLE.getStatus().equals(channel.getStatus())) {
            throw exception(CHANNEL_IS_DISABLE);
        }
    }

    /**
     * 解析并校验配置
     *
     * @param code      支付渠道编码
     * @param configStr 配置
     * @return 支付配置
     */
    private PayClientConfig parseConfig(String code, String configStr) {
        // 解析配置
        Class<? extends PayClientConfig> payClass = PayChannelEnum.isAlipay(code) ? AlipayPayClientConfig.class : PayChannelEnum.isWeixin(code) ? WxPayClientConfig.class : NonePayClientConfig.class;
        if (ObjectUtil.isNull(payClass)) {
            throw exception(CHANNEL_NOT_FOUND);
        }
        PayClientConfig config = JsonUtils.parseObject2(configStr, payClass);
        Assert.notNull(config);

        // 验证参数
        if (config != null) {
            config.validate(validator);
        }
        return config;
    }

    /**
     * 校验支付渠道是否存在
     *
     * @param id 支付渠道 Id
     * @return 支付渠道
     */
    private PayChannelDO validateChannelExists(Long id) {
        PayChannelDO channel = payChannelMapper.selectById(id);
        if (channel == null) {
            throw exception(CHANNEL_NOT_FOUND);
        }
        return channel;
    }
}
