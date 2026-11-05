package com.frank.cloud.module.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@Accessors(chain = true)
@TableName(value = "system_user", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class SystemUserDO extends BaseDO {

    /**
     * 用户 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户账号
     */
    @TableField("username")
    private String username;

    /**
     * 密码：加密后的密码
     * 因为目前使用 {@link BCryptPasswordEncoder} 加密器，所以无需自己处理 salt 盐
     */
    @TableField("password")
    private String password;

    /**
     * 用户昵称
     */
    @TableField("nickname")
    private String nickname;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 用户性别，0：女；1：男；2：未知
     */
    @TableField("sex")
    private Integer sex;

    /**
     * 用户邮箱
     */
    @TableField("email")
    private String email;

    /**
     * 手机号码
     */
    @TableField("mobile")
    private String mobile;

    /**
     * 头像地址
     */
    @TableField("avatar")
    private String avatar;

    /**
     * 部门 Id
     */
    @TableField("dept_id")
    private Long deptId;

    /**
     * 岗位编号数组
     */
    @TableField(value = "post_ids", typeHandler = JacksonTypeHandler.class)
    private Set<Long> postIds;

    /**
     * 最后登录 IP
     */
    @TableField("login_ip")
    private String loginIp;

    /**
     * 最后登录时间
     */
    @TableField("login_date")
    private LocalDateTime loginDate;

    /**
     * 最后登录地点
     */
    @TableField("location")
    private String location;

    /**
     * 账号状态，0：正常；1：停用
     * 枚举 {@link CommonStatusEnum}
     */
    @TableField("status")
    private Integer status;
}
