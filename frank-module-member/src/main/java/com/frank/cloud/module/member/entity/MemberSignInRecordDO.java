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
@TableName("member_sign_in_record")
@EqualsAndHashCode(callSuper = true)
public class MemberSignInRecordDO extends BaseDO {

    /**
     * 签到记录 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 签到用户
     */
    @TableField("user_id")
    private Integer userId;

    /**
     * 第几天签到
     */
    @TableField("day")
    private Integer day;

    /**
     * 签到的分数
     */
    @TableField("point")
    private Integer point;

    /**
     * 奖励经验
     */
    @TableField("experience")
    private Integer experience;
}
