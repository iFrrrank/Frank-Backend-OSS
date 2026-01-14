package com.frank.cloud.module.trade.service;

import com.frank.cloud.module.enums.BrokerageRecordBizTypeEnum;
import com.frank.cloud.module.trade.entity.bo.BrokerageAddReqBO;

import javax.validation.Valid;
import java.util.List;

public interface BrokerageRecordService {

    /**
     * 解冻佣金：将待结算的佣金记录，状态修改为已结算
     *
     * @return 解冻佣金的数量
     */
    int unfreezeRecord();

    /**
     * 取消佣金：将佣金记录，状态修改为已失效
     *
     * @param bizType 业务类型
     * @param bizId   业务 Id
     */
    void cancelBrokerage(BrokerageRecordBizTypeEnum bizType, String bizId);

    /**
     * 增加佣金【多级分佣】
     *
     * @param userId  用户 Id
     * @param bizType 业务类型
     * @param list    增加佣金请求参数列表
     */
    void addBrokerage(Long userId, BrokerageRecordBizTypeEnum bizType, @Valid List<BrokerageAddReqBO> list);
}
