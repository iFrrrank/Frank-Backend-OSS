package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.map.MapUtil;
import com.frank.cloud.framework.common.exception.ServiceException;
import com.frank.cloud.module.api.dto.SmsCodeSendReqDTO;
import com.frank.cloud.module.api.dto.SmsCodeUseReqDTO;
import com.frank.cloud.module.api.dto.SmsCodeValidateReqDTO;
import com.frank.cloud.module.enums.SmsSceneEnum;
import com.frank.cloud.module.system.entity.SystemSmsCodeDO;
import com.frank.cloud.module.system.framework.sms.config.SystemSmsCodeProperties;
import com.frank.cloud.module.system.mapper.SystemSmsCodeMapper;
import com.frank.cloud.module.system.service.SystemSmsCodeService;
import com.frank.cloud.module.system.service.SystemSmsSendService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;

import static cn.hutool.core.util.RandomUtil.randomInt;
import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.date.DateUtils.isToday;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_CODE_EXCEED_SEND_MAXIMUM_QUANTITY_PER_DAY;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_CODE_EXPIRED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_CODE_NOT_FOUND;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_CODE_SEND_TOO_FAST;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SMS_CODE_USED;

@Service
@Validated
public class SystemSmsCodeServiceImpl implements SystemSmsCodeService {

    @Resource
    private SystemSmsCodeProperties smsCodeProperties;

    @Resource
    private SystemSmsCodeMapper smsCodeMapper;

    @Resource
    private SystemSmsSendService smsSendService;

    /**
     * 创建并发送短信验证码
     *
     * @param reqDTO 短信验证码发送请求
     */
    @Override
    public void sendSmsCode(SmsCodeSendReqDTO reqDTO) {
        SmsSceneEnum sceneEnum = SmsSceneEnum.getCodeByScene(reqDTO.getScene());
        Assert.notNull(sceneEnum, "验证码场景({}) 查找不到配置", reqDTO.getScene());
        // 创建验证码
        String code = createSmsCode(reqDTO.getMobile(), reqDTO.getScene(), reqDTO.getCreateIp());
        // 发送验证码
        smsSendService.sendSingleSms(reqDTO.getMobile(), null, null, sceneEnum.getTemplateCode(), MapUtil.of("code", code));
    }

    /**
     * 验证并使用短信验证码
     * 如果正确，则将验证码标记成已使用
     * 如果错误，则抛出 {@link ServiceException} 异常
     *
     * @param reqDTO 短信验证码使用请求
     */
    @Override
    public void useSmsCode(SmsCodeUseReqDTO reqDTO) {
        // 校验验证码是否有效
        SystemSmsCodeDO lastSmsCode = validateSmsCode(reqDTO.getMobile(), reqDTO.getCode(), reqDTO.getScene());
        // 使用验证码
        smsCodeMapper.updateById(SystemSmsCodeDO.builder().id(lastSmsCode.getId()).used(true).usedTime(LocalDateTime.now()).usedIp(reqDTO.getUsedIp()).build());
    }

    /**
     * 校验验证码是否有效
     *
     * @param reqDTO 短信验证码校验请求
     */
    @Override
    public void validateSmsCode(SmsCodeValidateReqDTO reqDTO) {
        validateSmsCode(reqDTO.getMobile(), reqDTO.getCode(), reqDTO.getScene());
    }

    /**
     * 校验验证码是否有效
     *
     * @param mobile 手机号码
     * @param code   验证码
     * @param scene  使用场景
     * @return 短信验证码
     */
    private SystemSmsCodeDO validateSmsCode(String mobile, String code, Integer scene) {
        // 校验验证码
        SystemSmsCodeDO lastSmsCode = smsCodeMapper.selectLastByMobile(mobile, code, scene);
        // 如果验证码不存在，抛出异常
        if (lastSmsCode == null) {
            throw exception(SMS_CODE_NOT_FOUND);
        }
        // 验证码已过期
        if (LocalDateTimeUtil.between(lastSmsCode.getCreateTime(), LocalDateTime.now()).toMillis() >= smsCodeProperties.getExpireTimes().toMillis()) {
            throw exception(SMS_CODE_EXPIRED);
        }
        // 判断验证码是否已被使用
        if (Boolean.TRUE.equals(lastSmsCode.getUsed())) {
            throw exception(SMS_CODE_USED);
        }
        return lastSmsCode;
    }

    /**
     * 创建短信验证码
     *
     * @param mobile 手机号码
     * @param scene  发送场景
     * @param ip     发送 IP
     * @return 短信验证码
     */
    private String createSmsCode(String mobile, Integer scene, String ip) {
        // 校验是否可以发送验证码，不用筛选场景
        SystemSmsCodeDO lastSmsCode = smsCodeMapper.selectLastByMobile(mobile, null, null);
        if (lastSmsCode != null) {
            // 发送过于频繁
            if (LocalDateTimeUtil.between(lastSmsCode.getCreateTime(), LocalDateTime.now()).toMillis() < smsCodeProperties.getSendFrequency().toMillis()) {
                throw exception(SMS_CODE_SEND_TOO_FAST);
            }
            // 必须是今天，才能计算超过当天的上限 & 超过当天发送的上限
            if (isToday(lastSmsCode.getCreateTime()) && lastSmsCode.getTodayIndex() >= smsCodeProperties.getSendMaximumQuantityPerDay()) {
                throw exception(SMS_CODE_EXCEED_SEND_MAXIMUM_QUANTITY_PER_DAY);
            }
            // TODO：每个 IP 每天可发送数量 & 每个 IP 每小时可发送数量
        }

        // 创建验证码记录
        String code = String.format("%0" + smsCodeProperties.getEndCode().toString().length() + "d", randomInt(smsCodeProperties.getBeginCode(), smsCodeProperties.getEndCode() + 1));
        SystemSmsCodeDO newSmsCode = SystemSmsCodeDO.builder().mobile(mobile).code(code).scene(scene)
                .todayIndex(lastSmsCode != null && isToday(lastSmsCode.getCreateTime()) ? lastSmsCode.getTodayIndex() + 1 : 1)
                .createIp(ip).used(false).build();
        smsCodeMapper.insert(newSmsCode);
        return code;
    }
}
