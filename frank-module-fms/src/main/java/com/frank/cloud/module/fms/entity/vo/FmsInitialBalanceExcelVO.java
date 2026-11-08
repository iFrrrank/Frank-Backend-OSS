package com.frank.cloud.module.fms.entity.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * FMS 初始余额 Excel VO
 */
@Data
@Accessors(chain = true)
@ExcelIgnoreUnannotated
public class FmsInitialBalanceExcelVO {

    private Integer rowNumber;

    @ExcelProperty("科目编码")
    private String subjectCode;

    @ExcelProperty("科目名称")
    private String subjectName;

    @ExcelProperty("方向")
    private String directionName;

    @ExcelProperty("辅助核算项目")
    private String auxiliaryItems;

    @ExcelProperty("科目类型")
    private Integer subjectType;

    @ExcelProperty("是否启用数量核算")
    private Boolean quantityAccounting;

    @ExcelProperty("是否启用辅助核算")
    private Boolean auxiliaryAccounting;

    private BigDecimal openingQuantity;

    @ExcelProperty("期初金额")
    private BigDecimal openingAmount;

    @ExcelProperty("本年累计借方数量")
    private BigDecimal yearDebitQuantity;

    @ExcelProperty("本年累计借方金额")
    private BigDecimal yearDebitAmount;

    @ExcelProperty("本年累计贷方数量")
    private BigDecimal yearCreditQuantity;

    @ExcelProperty("本年累计贷方金额")
    private BigDecimal yearCreditAmount;

    @ExcelProperty("年初数量")
    private BigDecimal yearOpeningQuantity;

    @ExcelProperty("年初金额")
    private BigDecimal yearOpeningAmount;

    @ExcelProperty("实际损益发生数量")
    private BigDecimal profitLossQuantity;

    @ExcelProperty("实际损益发生金额")
    private BigDecimal profitLossAmount;
}
