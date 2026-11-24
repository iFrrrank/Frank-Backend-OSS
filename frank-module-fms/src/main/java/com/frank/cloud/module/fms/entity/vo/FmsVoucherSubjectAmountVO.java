package com.frank.cloud.module.fms.entity.vo;

import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@Accessors(chain = true)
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
