package com.frank.cloud.module.promotion.entity;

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
@TableName("promotion_combination_record")
@EqualsAndHashCode(callSuper = true)
public class PromotionCombinationRecordDO extends BaseDO {

    /**
     * 拼团团长 Id
     */
    public static final Long HEAD_ID_GROUP = 0L;

    /**
     * 拼团记录 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 拼团活动 Id
     */
    @TableField("activity_id")
    private Long activityId;

    /**
     * 商品 SPU Id
     */
    @TableField("spu_id")
    private Long spuId;

    /**
     * 商品图片
     */
    @TableField("pic_url")
    private String picUrl;

    /**
     * 商品名称
     */
    @TableField("spu_name")
    private String spuName;

    /**
     * 商品 SKU Id
     */
    @TableField("sku_id")
    private Long skuId;

    /**
     * 购买的商品数量
     */
    @TableField("count")
    private Integer count;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 用户昵称
     */
    @TableField("nickname")
    private String nickname;

    /**
     * 用户头像
     */
    @TableField("avatar")
    private String avatar;

    /**
     * 团长 Id
     */
    @TableField("head_id")
    private Long headId;

    /**
     * 订单 Id
     */
    @TableField("order_id")
    private Long orderId;

    /**
     * 可参团人数
     */
    @TableField("user_size")
    private Integer userSize;

    /**
     * 已参团人数
     */
    @TableField("user_count")
    private Integer userCount;

    /**
     * 是否虚拟拼团
     */
    @TableField("virtual_group")
    private Boolean virtualGroup;

    /**
     * 参与状态，1：进行中；2：已完成；3：未完成
     */
    @TableField("status")
    private Integer status;

    /**
     * 拼团商品单价，单位分
     */
    @TableField("combination_price")
    private Integer combinationPrice;

    /**
     * 过期时间
     */
    @TableField("expire_time")
    private LocalDateTime expireTime;

    /**
     * 开始时间 (订单付款后开始的时间)
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 结束时间(成团时间/失败时间)
     */
    @TableField("end_time")
    private LocalDateTime endTime;
}
