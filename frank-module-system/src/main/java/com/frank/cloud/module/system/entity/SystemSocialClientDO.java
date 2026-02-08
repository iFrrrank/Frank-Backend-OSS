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
@TableName("system_social_client")
@EqualsAndHashCode(callSuper = true)
public class SystemSocialClientDO extends BaseDO {

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 应用名
     */
    @TableField("name")
    private String name;

    /**
     * 社交平台的类型
     */
    @TableField("social_type")
    private Integer socialType;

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
     * 客户端密钥
     */
    @TableField("client_secret")
    private String clientSecret;

    /**
     * 代理 Id
     */
    @TableField("agent_id")
    private String agentId;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;
}
