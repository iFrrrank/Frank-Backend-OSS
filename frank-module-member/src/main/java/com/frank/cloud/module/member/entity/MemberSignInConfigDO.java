package com.frank.cloud.module.member.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

@Data
@ToString
@Accessors(chain = true)
@TableName("member_sign_in_config")
@EqualsAndHashCode(callSuper = true)
public class MemberSignInConfigDO extends BaseDO {

    /**
     * 签到规则 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 第几天
     */
    @TableField("day")
    private Integer day;

    /**
     * 奖励积分
     */
    @TableField("point")
    private Integer point;

    /**
     * 奖励经验
     */
    @TableField("experience")
    private Integer experience;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;
}
