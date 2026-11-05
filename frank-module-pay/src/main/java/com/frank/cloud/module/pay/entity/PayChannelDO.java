package com.frank.cloud.module.pay.entity;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.AbstractJsonTypeHandler;
import com.fasterxml.jackson.core.type.TypeReference;
import com.frank.cloud.framework.common.util.json.JsonUtils;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.pay.framework.pay.core.client.PayClientConfig;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.NonePayClientConfig;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.alipay.AlipayPayClientConfig;
import com.frank.cloud.module.pay.framework.pay.core.client.impl.weixin.WxPayClientConfig;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.lang.reflect.Field;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@Accessors(chain = true)
@TableName(value = "pay_channel", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class PayChannelDO extends BaseDO {

    /**
     * 支付渠道 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 渠道编码
     */
    @TableField("code")
    private String code;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 渠道费率，单位：百分比
     */
    @TableField("fee_rate")
    private Double feeRate;

    /**
     * 应用 appId
     */
    @TableField("app_id")
    private Long appId;

    /**
     * 支付渠道配置
     */
    @TableField(typeHandler = PayClientConfigTypeHandler.class)
    private PayClientConfig config;

    public static class PayClientConfigTypeHandler extends AbstractJsonTypeHandler<Object> {

        public PayClientConfigTypeHandler(Class<?> type) {
            super(type);
        }

        public PayClientConfigTypeHandler(Class<?> type, Field field) {
            super(type, field);
        }

        @Override
        public Object parse(String json) {
            PayClientConfig config = JsonUtils.parseObjectQuietly(json, new TypeReference<PayClientConfig>() {
            });
            if (config != null) {
                return config;
            }

            // 兼容老版本的包路径
            String className = JsonUtils.parseObject(json, "@class", String.class);
            className = StrUtil.subAfter(className, ".", true);
            switch (className) {
                case "AlipayPayClientConfig":
                    return JsonUtils.parseObject2(json, AlipayPayClientConfig.class);
                case "WxPayClientConfig":
                    return JsonUtils.parseObject2(json, WxPayClientConfig.class);
                case "NonePayClientConfig":
                    return JsonUtils.parseObject2(json, NonePayClientConfig.class);
                default:
                    throw new IllegalArgumentException("未知的 PayClientConfig 类型：" + json);
            }
        }

        @Override
        public String toJson(Object obj) {
            return JsonUtils.toJsonString(obj);
        }
    }
}
