package com.frank.cloud.module.crm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@ToString
@Accessors(chain = true)
@TableName("crm_contract_product")
@EqualsAndHashCode(callSuper = true)
public class CrmContractProductDO extends BaseDO {

    /**
     * CRM 合同产品关联表 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 合同 Id
     */
    @TableField("contract_id")
    private Long contractId;

    /**
     * 产品 Id
     */
    @TableField("product_id")
    private Long productId;

    /**
     * 产品单价
     */
    @TableField("product_price")
    private BigDecimal productPrice;

    /**
     * 合同价格
     */
    @TableField("contract_price")
    private BigDecimal contractPrice;

    /**
     * 数量
     */
    @TableField("count")
    private BigDecimal count;

    /**
     * 总计价格
     */
    @TableField("total_price")
    private BigDecimal totalPrice;
}
