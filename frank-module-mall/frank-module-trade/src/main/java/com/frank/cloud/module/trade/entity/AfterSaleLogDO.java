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
@TableName("trade_after_sale_log")
@EqualsAndHashCode(callSuper = true)
public class AfterSaleLogDO extends BaseDO {

    /**
     * Id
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
     * 售后 Id
     */
    @TableField("after_sale_id")
    private Long afterSaleId;

    /**
     * 售后状态（之前）
     */
    @TableField("before_status")
    private Byte beforeStatus;

    /**
     * 售后状态（之后）
     */
    @TableField("after_status")
    private Byte afterStatus;

    /**
     * 操作类型
     */
    @TableField("operate_type")
    private Byte operateType;

    /**
     * 操作明细
     */
    @TableField("content")
    private String content;
}
