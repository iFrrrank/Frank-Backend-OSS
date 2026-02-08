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
@TableName("system_social_user")
@EqualsAndHashCode(callSuper = true)
public class SystemSocialUserDO extends BaseDO {

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 社交平台的类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 社交 openId
     */
    @TableField("openid")
    private String openid;

    /**
     * 社交 token
     */
    @TableField("token")
    private String token;

    /**
     * 原始 Token 数据，一般是 JSON 格式
     */
    @TableField("raw_token_info")
    private String rawTokenInfo;

    /**
     * 用户昵称
     */
    @TableField("nickname")
    private String nickname;

    /**
     * 用户头像
     */
    @TableField("avatar")
    private String avatar;

    /**
     * 原始用户数据，一般是 JSON 格式
     */
    @TableField("raw_user_info")
    private String rawUserInfo;

    /**
     * 最后一次的认证 code
     */
    @TableField("code")
    private String code;

    /**
     * 最后一次的认证 state
     */
    @TableField("state")
    private String state;
}
