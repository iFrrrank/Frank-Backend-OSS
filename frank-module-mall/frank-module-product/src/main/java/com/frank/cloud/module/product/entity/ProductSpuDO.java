package com.frank.cloud.module.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.framework.mybatis.core.type.IntegerListTypeHandler;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "product_spu", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class ProductSpuDO extends BaseDO {

    /**
     * 商品 SPU Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商品名称
     */
    @TableField("name")
    private String name;

    /**
     * 关键字
     */
    @TableField("keyword")
    private String keyword;

    /**
     * 商品简介
     */
    @TableField("introduction")
    private String introduction;

    /**
     * 商品详情
     */
    @TableField("description")
    private String description;

    /**
     * 商品分类 Id
     */
    @TableField("category_id")
    private Long categoryId;

    /**
     * 商品品牌 Id
     */
    @TableField("brand_id")
    private Integer brandId;

    /**
     * 商品封面图
     */
    @TableField("pic_url")
    private String picUrl;

    /**
     * 商品轮播图地址
     * 数组，以逗号分隔
     * 最多上传 15 张
     */
    @TableField(value = "slider_pic_urls", typeHandler = JacksonTypeHandler.class)
    private List<String> sliderPicUrls;

    /**
     * 排序字段
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 商品状态: 0：上架（开启）；1：下架（禁用）；-1：回收
     */
    @TableField("status")
    private Integer status;

    /**
     * 规格类型，0：单规格；1：多规格
     */
    @TableField("spec_type")
    private Boolean specType;

    /**
     * 商品价格，单位使用：分
     */
    @TableField("price")
    private Integer price;

    /**
     * 市场价，单位使用：分
     */
    @TableField("market_price")
    private Integer marketPrice;

    /**
     * 成本价，单位：分
     */
    @TableField("cost_price")
    private Integer costPrice;

    /**
     * 库存
     */
    @TableField("stock")
    private Integer stock;

    /**
     * 配送方式数组
     */
    @TableField(value = "delivery_types", typeHandler = IntegerListTypeHandler.class)
    private List<Integer> deliveryTypes;

    /**
     * 物流配置模板 Id
     */
    @TableField("delivery_template_id")
    private Long deliveryTemplateId;

    /**
     * 赠送积分
     */
    @TableField("give_integral")
    private Integer giveIntegral;

    /**
     * 分销类型
     */
    @TableField("sub_commission_type")
    private Boolean subCommissionType;

    /**
     * 商品销量
     */
    @TableField("sales_count")
    private Integer salesCount;

    /**
     * 虚拟销量
     */
    @TableField("virtual_sales_count")
    private Integer virtualSalesCount;

    /**
     * 商品点击量
     */
    @TableField("browse_count")
    private Integer browseCount;
}
