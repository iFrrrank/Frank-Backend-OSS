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
@TableName("member_level_record")
@EqualsAndHashCode(callSuper = true)
public class MemberLevelRecordDO extends BaseDO {

    /**
     * 等级记录 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 等级 Id
     */
    @TableField("level_id")
    private Long levelId;

    /**
     * 会员等级
     */
    @TableField("level")
    private Integer level;

    /**
     * 享受折扣
     */
    @TableField("discount_percent")
    private Integer discountPercent;

    /**
     * 升级经验
     */
    @TableField("experience")
    private Integer experience;

    /**
     * 会员此时的经验
     */
    @TableField("user_experience")
    private Integer userExperience;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 描述
     */
    @TableField("description")
    private String description;
}
