package com.frank.cloud.module.trade.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.BrokerageWithdrawStatusEnum;
import com.frank.cloud.module.trade.entity.BrokerageWithdrawDO;
import com.frank.cloud.module.trade.entity.bo.BrokerageWithdrawSummaryRespBO;
import com.frank.cloud.module.trade.entity.vo.BrokerageWithdrawPageReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface BrokerageWithdrawService {

    /**
     * 【管理员】审核佣金提现
     *
     * @param id          佣金 Id
     * @param status      审核状态
     * @param auditReason 驳回原因
     * @param userIp      操作 IP
     */
    void auditBrokerageWithdraw(Long id, BrokerageWithdrawStatusEnum status, String auditReason, String userIp);

    /**
     * 按照 userId 汇总每个用户的提现
     *
     * @param userIds 用户 Ids
     * @param status  提现状态
     * @return 用户提现汇总 Map
     */
    default Map<Long, BrokerageWithdrawSummaryRespBO> getWithdrawSummaryMapByUserId(Set<Long> userIds, Collection<BrokerageWithdrawStatusEnum> status) {
        return convertMap(getWithdrawSummaryListByUserId(userIds, status), BrokerageWithdrawSummaryRespBO::getUserId);
    }

    /**
     * 按照 userId 汇总每个用户的提现
     *
     * @param userIds 用户 Id
     * @param status  提现状态
     * @return 用户提现汇总 List
     */
    List<BrokerageWithdrawSummaryRespBO> getWithdrawSummaryListByUserId(Collection<Long> userIds, Collection<BrokerageWithdrawStatusEnum> status);

    /**
     * 获取佣金提现
     *
     * @param id 佣金提现 Id
     * @return 佣金提现结果
     */
    BrokerageWithdrawDO getBrokerageWithdraw(Long id);

    /**
     * 获取佣金提现分页列表
     *
     * @param pageVO 佣金提现分页请求
     * @return 佣金提现分页列表
     */
    PageResult<BrokerageWithdrawDO> getBrokerageWithdrawPage(@Valid BrokerageWithdrawPageReqVO pageVO);

    /**
     * 更新佣金提现的转账结果
     * 目前用于支付回调，标记提现转账结果
     *
     * @param id            提现 Id
     * @param payTransferId 转账订单编号
     */
    void updateBrokerageWithdrawTransferred(Long id, Long payTransferId);
}
