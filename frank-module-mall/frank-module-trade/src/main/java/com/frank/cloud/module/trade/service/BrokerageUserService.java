package com.frank.cloud.module.trade.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.trade.entity.BrokerageUserDO;
import com.frank.cloud.module.trade.entity.vo.BrokerageUserCreateReqVO;
import com.frank.cloud.module.trade.entity.vo.BrokerageUserPageReqVO;

import javax.validation.Valid;

public interface BrokerageUserService {

    /**
     * 创建分销用户
     *
     * @param createReqVO 创建分销用户请求
     * @return 分销用户 Id
     */
    Long createBrokerageUser(@Valid BrokerageUserCreateReqVO createReqVO);

    /**
     * 获取或创建分销用户
     *
     * @param id 用户 Id
     * @return 分销用户
     */
    BrokerageUserDO getOrCreateBrokerageUser(Long id);

    /**
     * 修改推广员
     *
     * @param id         用户 Id
     * @param bindUserId 推广员 Id
     */
    void updateBrokerageUserId(Long id, Long bindUserId);

    /**
     * 修改推广资格
     *
     * @param id      用户 Id
     * @param enabled 推广资格
     */
    void updateBrokerageUserEnabled(Long id, Boolean enabled);

    /**
     * 获取分销用户分页列表
     *
     * @param pageReqVO 分销用户分页请求
     * @return 分销用户分页列表
     */
    PageResult<BrokerageUserDO> getBrokerageUserPage(BrokerageUserPageReqVO pageReqVO);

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

    /**
     * 获取推广用户数量
     *
     * @param bindUserId 绑定的推广员 Id
     * @param level      推广用户等级
     * @return 推广用户数量
     */
    Long getBrokerageUserCountByBindUserId(Long bindUserId, Integer level);
}
