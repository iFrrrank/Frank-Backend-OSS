package com.frank.cloud.module.erp.entity.bo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * 库存明细的创建 Request BO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErpStockRecordCreateReqBO {

    /**
     * 产品 Id
     */
    @NotNull(message = "产品 Id 不能为空")
    private Long productId;

    /**
     * 仓库 Id
     */
    @NotNull(message = "仓库 Id 不能为空")
    private Long warehouseId;

    /**
     * 出入库数量
     * 正数，表示入库；负数，表示出库
     */
    @NotNull(message = "出入库数量不能为空")
    private BigDecimal count;

    /**
     * 业务类型
     */
    @NotNull(message = "业务类型不能为空")
    private Integer bizType;

    /**
     * 业务 Id
     */
    @NotNull(message = "业务 Id 不能为空")
    private Long bizId;

    /**
     * 业务项 Id
     */
    @NotNull(message = "业务项 Id 不能为空")
    private Long bizItemId;

    /**
     * 业务单号
     */
    @NotNull(message = "业务单号不能为空")
    private String bizNo;
}
