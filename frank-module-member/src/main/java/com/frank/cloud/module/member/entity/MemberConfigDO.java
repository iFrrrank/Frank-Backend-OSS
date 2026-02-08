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
@TableName("member_config")
@EqualsAndHashCode(callSuper = true)
public class MemberConfigDO extends BaseDO {

    /**
     * 配置 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 是否开启积分抵扣
     */
    @TableField("point_trade_deduct_enable")
    private Boolean pointTradeDeductEnable;

    /**
     * 积分抵扣（单位：分）
     */
    @TableField("point_trade_deduct_unit_price")
    private Integer pointTradeDeductUnitPrice;

    /**
     * 积分抵扣最大值
     */
    @TableField("point_trade_deduct_max_price")
    private Integer pointTradeDeductMaxPrice;

    /**
     * 1 元赠送多少分
     */
    @TableField("point_trade_give_point")
    private Long pointTradeGivePoint;
}
