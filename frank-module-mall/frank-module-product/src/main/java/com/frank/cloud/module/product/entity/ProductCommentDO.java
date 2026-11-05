package com.frank.cloud.module.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "product_comment", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class ProductCommentDO extends BaseDO {

    /**
     * 商品评论 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 评价人的用户 Id，关联 ProductMemberUserDO 的 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 评价人名称
     */
    @TableField("user_nickname")
    private String userNickname;

    /**
     * 评价人头像
     */
    @TableField("user_avatar")
    private String userAvatar;

    /**
     * 是否匿名
     */
    @TableField("anonymous")
    private Boolean anonymous;

    /**
     * 交易订单 Id，关联 ProductTradeOrderDO 的 Id
     */
    @TableField("order_id")
    private Long orderId;

    /**
     * 交易订单项 Id，关联 ProductTradeOrderItemDO 的 Id
     */
    @TableField("order_item_id")
    private Long orderItemId;

    /**
     * 商品 SPU Id，关联 ProductProductSpuDO 的 id
     */
    @TableField("spu_id")
    private Long spuId;

    /**
     * 商品 SPU 名称
     */
    @TableField("spu_name")
    private String spuName;

    /**
     * 商品 SKU Id，关联 ProductProductSkuDO 的 Id
     */
    @TableField("sku_id")
    private Long skuId;

    /**
     * 图片地址
     */
    @TableField("sku_pic_url")
    private String skuPicUrl;

    /**
     * 属性数组，JSON 格式 [{propertId: , valueId: }, {propertId: , valueId: }]
     */
    @TableField(value = "sku_properties", typeHandler = JacksonTypeHandler.class)
    private List<ProductSkuDO.Property> skuProperties;

    /**
     * 是否可见，true：显示；false：隐藏
     */
    @TableField("visible")
    private Boolean visible;

    /**
     * 评分星级 1-5 分
     */
    @TableField("scores")
    private Integer scores;

    /**
     * 描述星级 1-5 星
     */
    @TableField("description_scores")
    private Integer descriptionScores;

    /**
     * 服务星级 1-5 星
     */
    @TableField("benefit_scores")
    private Integer benefitScores;

    /**
     * 评论内容
     */
    @TableField("content")
    private String content;

    /**
     * 评论图片地址数组
     */
    @TableField("pic_urls")
    private String picUrls;

    /**
     * 商家是否回复
     */
    @TableField("reply_status")
    private Boolean replyStatus;

    /**
     * 回复管理员 Id，关联 ProductAdminUserDO 的 Id
     */
    @TableField("reply_user_id")
    private Long replyUserId;

    /**
     * 商家回复内容
     */
    @TableField("reply_content")
    private String replyContent;

    /**
     * 商家回复时间
     */
    @TableField("reply_time")
    private LocalDateTime replyTime;
}
