package com.frank.cloud.module.promotion.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

@Data
@ToString
@Accessors(chain = true)
@TableName("promotion_point_product")
@EqualsAndHashCode(callSuper = true)
public class PromotionPointActivityDO extends BaseDO {

    /**
     * 积分商城活动 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 积分商城活动商品 SPU Id
     */
    @TableField("spu_id")
    private Long spuId;

    /**
     * 活动状态
     * 参见 {@link CommonStatusEnum} 枚举类
     */
    @TableField("status")
    private Integer status;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 排序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 积分商城活动库存（剩余库存积分兑换时扣减）
     */
    @TableField("stock")
    private Integer stock;

    /**
     * 积分商城活动总库存
     */
    @TableField("total_stock")
    private Integer totalStock;
}
