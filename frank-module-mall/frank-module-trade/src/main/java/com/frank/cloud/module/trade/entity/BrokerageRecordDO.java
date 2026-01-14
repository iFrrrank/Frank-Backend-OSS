package com.frank.cloud.module.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@ToString
@Accessors(chain = true)
@TableName("trade_brokerage_record")
@EqualsAndHashCode(callSuper = true)
public class BrokerageRecordDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 业务 Id
     */
    @TableField("biz_id")
    private String bizId;

    /**
     * 业务类型，1：订单；2：提现
     */
    @TableField("biz_type")
    private Integer bizType;

    /**
     * 标题
     */
    @TableField("title")
    private String title;

    /**
     * 金额
     */
    @TableField("price")
    private Integer price;

    /**
     * 当前总佣金
     */
    @TableField("total_price")
    private Integer totalPrice;

    /**
     * 说明
     */
    @TableField("description")
    private String description;

    /**
     * 状态，0：待结算：1：已结算；2：已取消
     */
    @TableField("status")
    private Integer status;

    /**
     * 冻结时间（天）
     */
    @TableField("frozen_days")
    private Integer frozenDays;

    /**
     * 解冻时间
     */
    @TableField("unfreeze_time")
    private LocalDateTime unfreezeTime;

    /**
     * 来源用户等级
     */
    @TableField("source_user_level")
    private Integer sourceUserLevel;

    /**
     * 来源用户 Id
     */
    @TableField("source_user_id")
    private Long sourceUserId;
}
