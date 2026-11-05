package com.frank.cloud.module.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.framework.mybatis.core.type.LongListTypeHandler;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
@ToString
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "trade_order", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class TradeOrderDO extends BaseDO {

    /**
     * 发货物流公司 Id - 空（无需发货）
     */
    public static final Long LOGISTICS_ID_NULL = 0L;

    /**
     * 订单 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 订单流水号
     */
    @TableField("no")
    private String no;

    /**
     * 订单类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 订单来源终端
     */
    @TableField("terminal")
    private Integer terminal;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 用户 IP
     */
    @TableField("user_ip")
    private String userIp;

    /**
     * 用户备注
     */
    @TableField("user_remark")
    private String userRemark;

    /**
     * 订单状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 购买的商品数量
     */
    @TableField("product_count")
    private Integer productCount;

    /**
     * 取消类型
     */
    @TableField("cancel_type")
    private Integer cancelType;

    /**
     * 商家备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 是否评价
     */
    @TableField("comment_status")
    private Boolean commentStatus;

    /**
     * 推广人 Id
     */
    @TableField("brokerage_user_id")
    private Long brokerageUserId;

    /**
     * 支付订单 Id
     */
    @TableField("pay_order_id")
    private Long payOrderId;

    /**
     * 是否已支付：[0:未支付 1:已经支付过]
     */
    @TableField("pay_status")
    private Boolean payStatus;

    /**
     * 订单支付时间
     */
    @TableField("pay_time")
    private LocalDateTime payTime;

    /**
     * 支付成功的支付渠道
     */
    @TableField("pay_channel_code")
    private String payChannelCode;

    /**
     * 订单完成时间
     */
    @TableField("finish_time")
    private LocalDateTime finishTime;

    /**
     * 订单取消时间
     */
    @TableField("cancel_time")
    private LocalDateTime cancelTime;

    /**
     * 商品原价（总），单位：分
     */
    @TableField("total_price")
    private Integer totalPrice;

    /**
     * 订单优惠（总），单位：分
     */
    @TableField("discount_price")
    private Integer discountPrice;

    /**
     * 运费金额，单位：分
     */
    @TableField("delivery_price")
    private Integer deliveryPrice;

    /**
     * 订单调价（总），单位：分
     */
    @TableField("adjust_price")
    private Integer adjustPrice;

    /**
     * 应付金额（总），单位：分
     */
    @TableField("pay_price")
    private Integer payPrice;

    /**
     * 配送类型
     */
    @TableField("delivery_type")
    private Integer deliveryType;

    /**
     * 发货物流公司 Id
     */
    @TableField("logistics_id")
    private Long logisticsId;

    /**
     * 物流公司单号
     */
    @TableField("logistics_no")
    private String logisticsNo;

    /**
     * 发货时间
     */
    @TableField("delivery_time")
    private LocalDateTime deliveryTime;

    /**
     * 收货时间
     */
    @TableField("receive_time")
    private LocalDateTime receiveTime;

    /**
     * 收件人名称
     */
    @TableField("receiver_name")
    private String receiverName;

    /**
     * 收件人手机
     */
    @TableField("receiver_mobile")
    private String receiverMobile;

    /**
     * 收件人地区 Id
     */
    @TableField("receiver_area_id")
    private Integer receiverAreaId;

    /**
     * 收件人详细地址
     */
    @TableField("receiver_detail_address")
    private String receiverDetailAddress;

    /**
     * 自提门店 Id
     */
    @TableField("pick_up_store_id")
    private Long pickUpStoreId;

    /**
     * 自提核销码
     */
    @TableField("pick_up_verify_code")
    private String pickUpVerifyCode;

    /**
     * 售后状态
     */
    @TableField("refund_status")
    private Integer refundStatus;

    /**
     * 退款金额，单位：分
     */
    @TableField("refund_price")
    private Integer refundPrice;

    /**
     * 优惠劵 Id
     */
    @TableField("coupon_id")
    private Long couponId;

    /**
     * 优惠劵减免金额，单位：分
     */
    @TableField("coupon_price")
    private Integer couponPrice;

    /**
     * 使用的积分
     */
    @TableField("use_point")
    private Integer usePoint;

    /**
     * 积分抵扣的金额
     */
    @TableField("point_price")
    private Integer pointPrice;

    /**
     * 赠送的积分
     */
    @TableField("give_point")
    private Integer givePoint;

    /**
     * 退还的使用的积分
     */
    @TableField("refund_point")
    private Integer refundPoint;

    /**
     * VIP 减免金额，单位：分
     */
    @TableField("vip_price")
    private Integer vipPrice;

    /**
     * 秒杀活动 Id
     */
    @TableField("seckill_activity_id")
    private Long seckillActivityId;

    /**
     * 砍价活动 Id
     */
    @TableField("bargain_activity_id")
    private Long bargainActivityId;

    /**
     * 砍价记录 Id
     */
    @TableField("bargain_record_id")
    private Long bargainRecordId;

    /**
     * 拼团活动 Id
     */
    @TableField("combination_activity_id")
    private Long combinationActivityId;

    /**
     * 拼团团长 Id
     */
    @TableField("combination_head_id")
    private Long combinationHeadId;

    /**
     * 拼团记录 Id
     */
    @TableField("combination_record_id")
    private Long combinationRecordId;

    /**
     * 赠送的优惠劵
     * key：优惠劵模版 Id
     * value：对应的优惠券数量
     * 目的：用于订单支付后赠送优惠券
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<Long, Integer> giveCouponTemplateCounts;

    /**
     * 赠送的优惠劵 Id
     * 目的：用于后续取消或者售后订单时，需要扣减赠送
     */
    @TableField(typeHandler = LongListTypeHandler.class)
    private List<Long> giveCouponIds;

    /**
     * 积分商城活动 Id
     * 关联 PointActivityDO 的 id 字段
     */
    private Long pointActivityId;
}
