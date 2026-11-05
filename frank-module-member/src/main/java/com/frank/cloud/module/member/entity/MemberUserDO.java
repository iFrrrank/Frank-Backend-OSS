package com.frank.cloud.module.member.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.framework.mybatis.core.type.LongListTypeHandler;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

@Data
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@TableName(value = "member_user", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class MemberUserDO extends BaseDO {

    /**
     * 会员用户 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 手机号
     */
    @TableField("mobile")
    private String mobile;

    /**
     * 密码
     */
    @TableField("password")
    private String password;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 注册 IP
     */
    @TableField("register_ip")
    private String registerIp;

    /**
     * 注册终端
     */
    @TableField("register_terminal")
    private Integer registerTerminal;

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
     * 用户昵称
     */
    @TableField("nickname")
    private String nickname;

    /**
     * 头像
     */
    @TableField("avatar")
    private String avatar;

    /**
     * 真实名字
     */
    @TableField("name")
    private String name;

    /**
     * 用户性别
     */
    @TableField("sex")
    private Integer sex;

    /**
     * 所在地
     */
    @TableField("area_id")
    private Long areaId;

    /**
     * 出生日期
     */
    @TableField("birthday")
    private LocalDateTime birthday;

    /**
     * 会员备注
     */
    @TableField("mark")
    private String mark;

    /**
     * 积分
     */
    @TableField("point")
    private Integer point;

    /**
     * 用户标签 Id 列表
     */
    @TableField(value = "tag_ids", typeHandler = LongListTypeHandler.class)
    private List<Long> tagIds;

    /**
     * 等级 Id
     */
    @TableField("level_id")
    private Long levelId;

    /**
     * 经验
     */
    @TableField("experience")
    private Integer experience;

    /**
     * 用户分组 Id
     */
    @TableField("group_id")
    private Long groupId;
}
