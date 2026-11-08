package com.frank.cloud.module.fms.entity.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class FmsVoucherSubjectAmountVO {

    /**
     * 科目 Id
     */
    private Long subjectId;

    /**
     * 借方发生额
     */
    private BigDecimal debitAmount;

    /**
     * 贷方发生额
     */
    private BigDecimal creditAmount;
}
