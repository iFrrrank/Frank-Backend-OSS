package com.frank.cloud.module.api.dto;

import com.frank.cloud.module.enums.DeliveryTypeEnum;
import com.frank.cloud.module.enums.ProductSpuStatusEnum;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class ProductSpuRespDTO {

    /**
     * 商品 SPU Id
     */
    private Long id;

    /**
     * 商品名称
     */
    private String name;

    /**
     * 单位，对应 product_unit 数据字典
     */
    private Integer unit;

    /**
     * 商品分类 Id
     */
    private Long categoryId;

    /**
     * 商品封面图
     */
    private String picUrl;

    /**
     * 商品状态
     * 枚举 {@link ProductSpuStatusEnum}
     */
    private Integer status;

    /**
     * 规格类型，false：单规格；true：多规格
     */
    private Boolean specType;

    /**
     * 商品价格，单位使用：分
     */
    private Integer price;

    /**
     * 市场价，单位使用：分
     */
    private Integer marketPrice;

    /**
     * 成本价，单位使用：分
     */
    private Integer costPrice;

    /**
     * 库存
     */
    private Integer stock;

    /**
     * 配送方式数组
     * 枚举 {@link DeliveryTypeEnum}
     */
    private List<Integer> deliveryTypes;

    /**
     * 物流配置模板编号
     * 对应 TradeDeliveryExpressTemplateDO 的 id 编号
     */
    private Long deliveryTemplateId;

    /**
     * 赠送积分
     */
    private Integer giveIntegral;

    /**
     * 分销类型，false：默认；true：自行设置
     */
    private Boolean subCommissionType;
}
