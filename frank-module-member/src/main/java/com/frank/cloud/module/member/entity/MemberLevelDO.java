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
@TableName("member_level")
@EqualsAndHashCode(callSuper = true)
public class MemberLevelDO extends BaseDO {

    /**
     * 等级 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 等级名称
     */
    @TableField("name")
    private String name;

    /**
     * 等级
     */
    @TableField("level")
    private Integer level;

    /**
     * 升级经验
     */
    @TableField("experience")
    private Integer experience;

    /**
     * 享受折扣
     */
    @TableField("discount_percent")
    private Integer discountPercent;

    /**
     * 等级图标
     */
    @TableField("icon")
    private String icon;

    /**
     * 等级背景图
     */
    @TableField("background_url")
    private String backgroundUrl;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;
}
