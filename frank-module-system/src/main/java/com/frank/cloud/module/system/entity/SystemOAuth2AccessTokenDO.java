package com.frank.cloud.module.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
@Accessors(chain = true)
@TableName("system_oauth2_access_token")
@EqualsAndHashCode(callSuper = true)
public class SystemOAuth2AccessTokenDO extends BaseDO {

    /**
     * 访问令牌 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 用户类型
     */
    @TableField("user_type")
    private Integer userType;

    /**
     * 用户信息
     */
    @TableField(value = "user_info", typeHandler = JacksonTypeHandler.class)
    private Map<String, String> userInfo;

    /**
     * 访问令牌
     */
    @TableField("access_token")
    private String accessToken;

    /**
     * 刷新令牌
     */
    @TableField("refresh_token")
    private String refreshToken;

    /**
     * 客户端编号
     */
    @TableField("client_id")
    private String clientId;

    /**
     * 授权范围
     */
    @TableField("scopes")
    private List<String> scopes;

    /**
     * 过期时间
     */
    @TableField("expires_time")
    private LocalDateTime expiresTime;
}
