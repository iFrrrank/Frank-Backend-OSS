package com.frank.cloud.module.trade.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.BrokerageRecordBizTypeEnum;
import com.frank.cloud.module.trade.entity.BrokerageRecordDO;
import com.frank.cloud.module.trade.entity.bo.BrokerageAddReqBO;
import com.frank.cloud.module.trade.entity.bo.UserBrokerageSummaryRespBO;
import com.frank.cloud.module.trade.entity.vo.BrokerageRecordPageReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface BrokerageRecordService {

    /**
     * 获取佣金记录
     *
     * @param id 佣金记录 Id
     * @return 佣金记录
     */
    BrokerageRecordDO getBrokerageRecord(Long id);

    /**
     * 获取佣金记录分页列表
     *
     * @param pageReqVO 佣金记录分页请求
     * @return 佣金记录分页列表
     */
    PageResult<BrokerageRecordDO> getBrokerageRecordPage(BrokerageRecordPageReqVO pageReqVO);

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

    /**
     * 增加佣金【只针对自己】
     *
     * @param userId         会员 Id
     * @param bizType        业务类型
     * @param bizId          业务 Id
     * @param brokeragePrice 佣金
     * @param title          标题
     */
    void addBrokerage(Long userId, BrokerageRecordBizTypeEnum bizType, String bizId, Integer brokeragePrice, String title);

    /**
     * 按照 userId 汇总每个用户的佣金
     *
     * @param userIds 用户 Id
     * @param bizType 业务类型
     * @param status  佣金状态
     * @return 用户佣金汇总 Map
     */
    default Map<Long, UserBrokerageSummaryRespBO> getUserBrokerageSummaryMapByUserId(Collection<Long> userIds, Integer bizType, Integer status) {
        return convertMap(getUserBrokerageSummaryListByUserId(userIds, bizType, status), UserBrokerageSummaryRespBO::getUserId);
    }

    /**
     * 按照 userId 汇总每个用户的佣金
     *
     * @param userIds 用户 Id
     * @param bizType 业务类型
     * @param status  佣金状态
     * @return 用户佣金汇总 List
     */
    List<UserBrokerageSummaryRespBO> getUserBrokerageSummaryListByUserId(Collection<Long> userIds, Integer bizType, Integer status);
}
