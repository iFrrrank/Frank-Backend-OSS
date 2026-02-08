package com.frank.cloud.module.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Accessors(chain = true)
@TableName("system_oauth2_code")
@EqualsAndHashCode(callSuper = true)
public class SystemOAuth2CodeDO extends BaseDO {

    /**
     * 授权码 Id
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
     * 授权码
     */
    @TableField("code")
    private String code;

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

    /**
     * 可重定向的 URI 地址
     */
    @TableField("redirect_uri")
    private String redirectUri;

    /**
     * 状态
     */
    @TableField("state")
    private String state;
}
