package com.frank.cloud.gateway.filter.security;

import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 登录用户信息
 */
@Data
@Accessors(chain = true)
public class LoginUser {

    /**
     * 用户 Id
     */
    private Long id;

    /**
     * 用户类型
     */
    private Integer userType;

    /**
     * 额外的用户信息
     */
    private Map<String, String> info;

    /**
     * 授权范围
     */
    private List<String> scopes;

    /**
     * 过期时间
     */
    private LocalDateTime expiresTime;
}
