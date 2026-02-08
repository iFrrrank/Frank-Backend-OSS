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

@Data
@Accessors(chain = true)
@TableName("system_oauth2_approve")
@EqualsAndHashCode(callSuper = true)
public class SystemOAuth2ApproveDO extends BaseDO {

    /**
     * 批准 Id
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
     * 客户端 Id
     */
    @TableField("client_id")
    private String clientId;

    /**
     * 授权范围
     */
    @TableField("scope")
    private String scope;

    /**
     * 是否接受
     */
    @TableField("approved")
    private Boolean approved;

    /**
     * 过期时间
     */
    @TableField("expires_time")
    private LocalDateTime expiresTime;
}
