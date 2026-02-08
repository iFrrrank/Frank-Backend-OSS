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
@TableName("system_mail_account")
@EqualsAndHashCode(callSuper = true)
public class SystemMailAccountDO extends BaseDO {

    /**
     * 邮箱账号 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 邮箱
     */
    @TableField("mail")
    private String mail;

    /**
     * 用户名
     */
    @TableField("username")
    private String username;

    /**
     * 密码
     */
    @TableField("password")
    private String password;

    /**
     * SMTP 服务器域名
     */
    @TableField("host")
    private String host;

    /**
     * SMTP 服务器端口
     */
    @TableField("port")
    private Integer port;

    /**
     * 是否开启 SSL
     */
    @TableField("ssl_enable")
    private Boolean sslEnable;

    /**
     * 是否开启 STARTTLS
     */
    @TableField("starttls_enable")
    private Boolean starttlsEnable;
}
