package com.frank.cloud.module.trade.service;

import com.frank.cloud.module.trade.entity.BrokerageUserDO;

public interface BrokerageUserService {

    /**
     * 更新用户冻结佣金（减少），更新用户佣金（增加）
     *
     * @param id          用户 Id
     * @param frozenPrice 减少冻结佣金（负数）
     */
    void updateFrozenPriceDecrAndPriceIncr(Long id, Integer frozenPrice);

    /**
     * 获取分销用户
     *
     * @param id 用户 Id
     * @return 分销用户
     */
    BrokerageUserDO getBrokerageUser(Long id);

    /**
     * 更新用户冻结佣金
     *
     * @param id          用户 Id
     * @param frozenPrice 用户冻结佣金
     */
    void updateUserFrozenPrice(Long id, Integer frozenPrice);

    /**
     * 更新用户佣金
     *
     * @param id    用户 Id
     * @param price 用户可用佣金
     * @return 更新用户佣金是否成功
     */
    boolean updateUserPrice(Long id, Integer price);

    /**
     * 获取用户的推广人
     *
     * @param userId 用户 Id
     * @return 用户的推广人
     */
    BrokerageUserDO getBindBrokerageUser(Long userId);
}
