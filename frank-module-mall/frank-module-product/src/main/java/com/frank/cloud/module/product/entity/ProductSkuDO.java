package com.frank.cloud.module.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@Builder
@TableName(value = "product_sku", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class ProductSkuDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * SPU Id
     */
    @TableField("spu_id")
    private Long spuId;

    /**
     * 属性数组，JSON 格式 [{propertId: , valueId: }, {propertId: , valueId: }]
     */
    @TableField(value = "properties", typeHandler = JacksonTypeHandler.class)
    private List<Property> properties;

    /**
     * 商品价格，单位：分
     */
    @TableField("price")
    private Integer price;

    /**
     * 市场价，单位：分
     */
    @TableField("market_price")
    private Integer marketPrice;

    /**
     * 成本价，单位： 分
     */
    @TableField("cost_price")
    private Integer costPrice;

    /**
     * SKU 的条形码
     */
    @TableField("bar_code")
    private String barCode;

    /**
     * 图片地址
     */
    @TableField("pic_url")
    private String picUrl;

    /**
     * 库存
     */
    @TableField("stock")
    private Integer stock;

    /**
     * 商品重量，单位：kg 千克
     */
    @TableField("weight")
    private Double weight;

    /**
     * 商品体积，单位：m^3 平米
     */
    @TableField("volume")
    private Double volume;

    /**
     * 一级分销的佣金，单位：分
     */
    @TableField("first_brokerage_price")
    private Integer firstBrokeragePrice;

    /**
     * 二级分销的佣金，单位：分
     */
    @TableField("second_brokerage_price")
    private Integer secondBrokeragePrice;

    /**
     * 商品销量
     */
    @TableField("sales_count")
    private Integer salesCount;

    /**
     * 商品属性
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Property {

        /**
         * 属性 Id
         * 关联 {@link ProductPropertyDO#getId()}
         */
        private Long propertyId;

        /**
         * 属性名字
         * 冗余 {@link ProductPropertyDO#getName()}
         * 注意：每次属性名字发生变化时，需要更新该冗余
         */
        private String propertyName;

        /**
         * 属性值 Id
         * 关联 {@link ProductPropertyValueDO#getId()}
         */
        private Long valueId;

        /**
         * 属性值名字
         * 冗余 {@link ProductPropertyValueDO#getName()}
         * 注意：每次属性值名字发生变化时，需要更新该冗余
         */
        private String valueName;
    }
}
