package com.frank.cloud.module.trade.entity.bo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 佣金提现合计 BO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BrokerageWithdrawSummaryRespBO {

    /**
     * 用户 Id
     */
    private Long userId;

    /**
     * 提现次数
     */
    private Integer count;

    /**
     * 提现金额
     */
    private Integer price;
}
