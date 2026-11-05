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

import java.util.List;

@Data
@Accessors(chain = true)
@TableName(value = "system_oauth2_client", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class SystemOAuth2ClientDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 客户端 Id
     */
    @TableField("client_id")
    private String clientId;

    /**
     * 客户端密钥
     */
    @TableField("secret")
    private String secret;

    /**
     * 应用名
     */
    @TableField("name")
    private String name;

    /**
     * 应用图标
     */
    @TableField("logo")
    private String logo;

    /**
     * 应用描述
     */
    @TableField("description")
    private String description;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 访问令牌的有效期
     */
    @TableField("access_token_validity_seconds")
    private Integer accessTokenValiditySeconds;

    /**
     * 刷新令牌的有效期
     */
    @TableField("refresh_token_validity_seconds")
    private Integer refreshTokenValiditySeconds;

    /**
     * 可重定向的 URI 地址
     */
    @TableField(value = "redirect_uris", typeHandler = JacksonTypeHandler.class)
    private List<String> redirectUris;

    /**
     * 授权类型
     */
    @TableField(value = "authorized_grant_types", typeHandler = JacksonTypeHandler.class)
    private List<String> authorizedGrantTypes;

    /**
     * 授权范围
     */
    @TableField(value = "scopes", typeHandler = JacksonTypeHandler.class)
    private List<String> scopes;

    /**
     * 自动通过的授权范围
     */
    @TableField(value = "auto_approve_scopes", typeHandler = JacksonTypeHandler.class)
    private List<String> autoApproveScopes;

    /**
     * 权限
     */
    @TableField(value = "authorities", typeHandler = JacksonTypeHandler.class)
    private List<String> authorities;

    /**
     * 资源
     */
    @TableField(value = "resource_ids", typeHandler = JacksonTypeHandler.class)
    private List<String> resourceIds;

    /**
     * 附加信息
     */
    @TableField("additional_information")
    private String additionalInformation;
}
