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
@TableName("trade_brokerage_user")
@EqualsAndHashCode(callSuper = true)
public class BrokerageUserDO extends BaseDO {

    /**
     * 用户 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 推广员 Id
     */
    @TableField("bind_user_id")
    private Long bindUserId;

    /**
     * 推广员绑定时间
     */
    @TableField("bind_user_time")
    private LocalDateTime bindUserTime;

    /**
     * 是否成为推广员
     */
    @TableField("brokerage_enabled")
    private Boolean brokerageEnabled;

    /**
     * 成为分销员时间
     */
    @TableField("brokerage_time")
    private LocalDateTime brokerageTime;

    /**
     * 可用佣金
     */
    @TableField("brokerage_price")
    private Integer brokeragePrice;

    /**
     * 冻结佣金
     */
    @TableField("frozen_price")
    private Integer frozenPrice;
}
