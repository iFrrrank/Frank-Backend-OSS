package com.frank.cloud.module.trade.service;

public interface BrokerageRecordService {

    /**
     * 解冻佣金：将待结算的佣金记录，状态修改为已结算
     *
     * @return 解冻佣金的数量
     */
    int unfreezeRecord();
}
