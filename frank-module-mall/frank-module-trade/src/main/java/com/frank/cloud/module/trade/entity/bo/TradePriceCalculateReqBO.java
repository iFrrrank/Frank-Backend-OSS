package com.frank.cloud.module.trade.entity.bo;

import com.frank.cloud.module.enums.DeliveryTypeEnum;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 价格计算 Request BO
 */
@Data
public class TradePriceCalculateReqBO {

    /**
     * 用户 Id
     * 对应 MemberUserDO 的 Id
     */
    private Long userId;

    /**
     * 优惠劵 Id
     * 对应 CouponDO 的 Id
     */
    private Long couponId;

    /**
     * 是否使用积分
     */
    @NotNull(message = "是否使用积分不能为空")
    private Boolean pointStatus;

    /**
     * 配送方式
     * 枚举 {@link DeliveryTypeEnum}
     */
    private Integer deliveryType;

    /**
     * 收货地址 Id
     * 对应 MemberAddressDO 的 Id
     */
    private Long addressId;

    /**
     * 自提门店 Id
     * 对应 PickUpStoreDO 的 Id
     */
    private Long pickUpStoreId;

    /**
     * 商品 SKU 数组
     */
    @NotNull(message = "商品数组不能为空")
    private List<Item> items;

    /**
     * 秒杀活动 Id
     */
    private Long seckillActivityId;

    /**
     * 拼团活动 Id
     */
    private Long combinationActivityId;

    /**
     * 拼团团长 Id
     */
    private Long combinationHeadId;

    /**
     * 砍价记录 Id
     */
    private Long bargainRecordId;

    /**
     * 积分商城活动 Id
     */
    private Long pointActivityId;

    /**
     * 商品 SKU
     */
    @Data
    @Valid
    public static class Item {

        /**
         * SKU Id
         */
        @NotNull(message = "商品 SKU Id 不能为空")
        private Long skuId;

        /**
         * SKU 数量
         */
        @NotNull(message = "商品 SKU 数量不能为空")
        @Min(value = 0L, message = "商品 SKU 数量必须大于等于 0")
        private Integer count;

        /**
         * 购物车项的 Id
         */
        private Long cartId;

        /**
         * 是否选中
         */
        @NotNull(message = "是否选中不能为空")
        private Boolean selected;
    }
}
