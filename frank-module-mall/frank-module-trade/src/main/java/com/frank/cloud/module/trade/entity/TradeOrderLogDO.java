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

@Data
@ToString
@Accessors(chain = true)
@TableName("trade_order_log")
@EqualsAndHashCode(callSuper = true)
public class TradeOrderLogDO extends BaseDO {

    /**
     * 用户类型 - 系统
     * 例如：Job 自动过期订单时，通过系统自动操作
     */
    public static final Integer USER_TYPE_SYSTEM = 0;

    /**
     * 用户 Id - 系统
     */
    public static final Long USER_ID_SYSTEM = 0L;

    /**
     * 日志 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 用户类型
     */
    @TableField("user_type")
    private Byte userType;

    /**
     * 订单号
     */
    @TableField("order_id")
    private Long orderId;

    /**
     * 操作前状态
     */
    @TableField("before_status")
    private Byte beforeStatus;

    /**
     * 操作后状态
     */
    @TableField("after_status")
    private Byte afterStatus;

    /**
     * 操作类型
     */
    @TableField("operate_type")
    private Integer operateType;

    /**
     * 操作内容
     */
    @TableField("content")
    private String content;
}
