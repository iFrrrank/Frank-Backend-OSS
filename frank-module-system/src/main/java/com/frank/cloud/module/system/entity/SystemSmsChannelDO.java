package com.frank.cloud.module.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@TableName("system_sms_channel")
@EqualsAndHashCode(callSuper = true)
public class SystemSmsChannelDO extends BaseDO {

    /**
     * 短信渠道 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 短信签名
     */
    @TableField("signature")
    private String signature;

    /**
     * 短信渠道编码
     */
    @TableField("code")
    private String code;

    /**
     * 开启状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 短信 API 的账号
     */
    @TableField("api_key")
    private String apiKey;

    /**
     * 短信 API 的秘钥
     */
    @TableField("api_secret")
    private String apiSecret;

    /**
     * 短信发送回调 URL
     */
    @TableField("callback_url")
    private String callbackUrl;
}
