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
@TableName("trade_cart")
@EqualsAndHashCode(callSuper = true)
public class CartDO extends BaseDO {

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
     * 商品 SPU Id
     */
    @TableField("spu_id")
    private Long spuId;

    /**
     * 商品 SKU Id
     */
    @TableField("sku_id")
    private Long skuId;

    /**
     * 商品购买数量
     */
    @TableField("count")
    private Integer count;

    /**
     * 是否选中
     */
    @TableField("selected")
    private Boolean selected;
}
