package com.frank.cloud.module.pay.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@TableName("pay_app")
@EqualsAndHashCode(callSuper = true)
public class PayAppDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 应用标识
     */
    @TableField("app_key")
    private String appKey;

    /**
     * 应用名
     */
    @TableField("name")
    private String name;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 支付结果的回调地址
     */
    @TableField("order_notify_url")
    private String orderNotifyUrl;

    /**
     * 退款结果的回调地址
     */
    @TableField("refund_notify_url")
    private String refundNotifyUrl;

    /**
     * 转账结果的回调地址
     */
    @TableField("transfer_notify_url")
    private String transferNotifyUrl;
}
