package com.frank.cloud.module.trade.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.MemberUserApi;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.enums.BrokerageEnabledConditionEnum;
import com.frank.cloud.module.trade.entity.BrokerageUserDO;
import com.frank.cloud.module.trade.entity.vo.BrokerageUserCreateReqVO;
import com.frank.cloud.module.trade.entity.vo.BrokerageUserPageReqVO;
import com.frank.cloud.module.trade.mapper.BrokerageUserMapper;
import com.frank.cloud.module.trade.service.BrokerageUserService;
import com.frank.cloud.module.trade.service.TradeConfigService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BROKERAGE_BIND_LOOP;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BROKERAGE_BIND_SELF;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BROKERAGE_BIND_USER_NOT_ENABLED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BROKERAGE_CREATE_USER_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BROKERAGE_USER_FROZEN_PRICE_NOT_ENOUGH;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BROKERAGE_USER_LEVEL_NOT_SUPPORT;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BROKERAGE_USER_NOT_EXISTS;

@Service
public class BrokerageUserServiceImpl implements BrokerageUserService {

    @Resource
    private BrokerageUserMapper brokerageUserMapper;

    @Resource
    private MemberUserApi memberUserApi;

    @Resource
    private TradeConfigService tradeConfigService;

    /**
     * 创建分销用户
     *
     * @param createReqVO 创建分销用户请求
     * @return 分销用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createBrokerageUser(BrokerageUserCreateReqVO createReqVO) {
        // 1.1 校验分销用户是否已存在
        BrokerageUserDO brokerageUser = brokerageUserMapper.selectById(createReqVO.getUserId());
        if (brokerageUser != null) {
            throw exception(BROKERAGE_CREATE_USER_EXISTS);
        }
        // 1.2 校验是否能绑定用户
        brokerageUser = BeanUtils.toBean(createReqVO, BrokerageUserDO.class).setId(createReqVO.getUserId()).setBrokerageTime(LocalDateTime.now());
        validateCanBindUser(brokerageUser, createReqVO.getBindUserId());

        // 2. 创建分销人
        brokerageUserMapper.insert(brokerageUser);
        return brokerageUser.getId();
    }

    @Override
    public void updateFrozenPriceDecrAndPriceIncr(Long id, Integer frozenPrice) {
        Assert.isTrue(frozenPrice < 0);
        int updateRows = brokerageUserMapper.updateFrozenPriceDecrAndPriceIncr(id, frozenPrice);
        if (updateRows == 0) {
            throw exception(BROKERAGE_USER_FROZEN_PRICE_NOT_ENOUGH);
        }
    }

    /**
     * 获取分销用户
     *
     * @param id 用户 Id
     * @return 分销用户
     */
    @Override
    public BrokerageUserDO getBrokerageUser(Long id) {
        return brokerageUserMapper.selectById(id);
    }

    /**
     * 更新用户冻结佣金
     *
     * @param id          用户 Id
     * @param frozenPrice 用户冻结佣金
     */
    @Override
    public void updateUserFrozenPrice(Long id, Integer frozenPrice) {
        if (frozenPrice > 0) {
            brokerageUserMapper.updateFrozenPriceIncr(id, frozenPrice);
        } else if (frozenPrice < 0) {
            brokerageUserMapper.updateFrozenPriceDecr(id, frozenPrice);
        }
    }

    /**
     * 更新用户佣金
     *
     * @param id    用户 Id
     * @param price 用户可用佣金
     * @return 更新用户佣金是否成功
     */
    @Override
    public boolean updateUserPrice(Long id, Integer price) {
        if (price > 0) {
            brokerageUserMapper.updatePriceIncr(id, price);
        } else if (price < 0) {
            return brokerageUserMapper.updatePriceDecr(id, price) > 0;
        }
        return true;
    }

    /**
     * 获取用户的推广人
     *
     * @param userId 用户 Id
     * @return 用户的推广人
     */
    @Override
    public BrokerageUserDO getBindBrokerageUser(Long userId) {
        return Optional.ofNullable(userId)
                .map(this::getBrokerageUser)
                .map(BrokerageUserDO::getBindUserId)
                .map(this::getBrokerageUser)
                .orElse(null);
    }

    /**
     * 获取推广用户数量
     *
     * @param bindUserId 绑定的推广员 Id
     * @param level      推广用户等级
     * @return 推广用户数量
     */
    @Override
    public Long getBrokerageUserCountByBindUserId(Long bindUserId, Integer level) {
        List<Long> childIds = getChildUserIdsByLevel(bindUserId, level);
        return (long) CollUtil.size(childIds);
    }

    /**
     * 获取或创建分销用户
     *
     * @param id 用户 Id
     * @return 分销用户
     */
    @Override
    public BrokerageUserDO getOrCreateBrokerageUser(Long id) {
        BrokerageUserDO brokerageUser = brokerageUserMapper.selectById(id);
        // 特殊：人人分销的情况下，如果分销人为空则创建分销人
        if (brokerageUser == null && ObjUtil.equal(BrokerageEnabledConditionEnum.ALL.getCondition(),
                tradeConfigService.getTradeConfig().getBrokerageEnabledCondition())) {
            brokerageUser = new BrokerageUserDO().setId(id).setBrokerageEnabled(true).setBrokeragePrice(0)
                    .setBrokerageTime(LocalDateTime.now()).setFrozenPrice(0);
            brokerageUserMapper.insert(brokerageUser);
        }
        return brokerageUser;
    }

    /**
     * 修改推广员
     *
     * @param id         用户 Id
     * @param bindUserId 推广员 Id
     */
    @Override
    public void updateBrokerageUserId(Long id, Long bindUserId) {
        // 校验存在
        BrokerageUserDO brokerageUser = validateBrokerageUserExists(id);
        // 绑定关系未发生变化
        if (Objects.equals(brokerageUser.getBindUserId(), bindUserId)) {
            return;
        }

        // 情况一：清除推广员
        if (bindUserId == null) {
            // 清除推广员
            brokerageUserMapper.updateBindUserIdAndBindUserTimeToNull(id);
            return;
        }

        // 情况二：修改推广员
        validateCanBindUser(brokerageUser, bindUserId);
        brokerageUserMapper.updateById(fillBindUserData(bindUserId, new BrokerageUserDO().setId(id)));
    }

    /**
     * 修改推广资格
     *
     * @param id      用户 Id
     * @param enabled 推广资格
     */
    @Override
    public void updateBrokerageUserEnabled(Long id, Boolean enabled) {
        // 校验存在
        validateBrokerageUserExists(id);
        if (BooleanUtil.isTrue(enabled)) {
            // 开通推广资格
            brokerageUserMapper.updateById(new BrokerageUserDO().setId(id)
                    .setBrokerageEnabled(true).setBrokerageTime(LocalDateTime.now()));
        } else {
            // 取消推广资格
            brokerageUserMapper.updateEnabledFalseAndBrokerageTimeToNull(id);
        }
    }

    /**
     * 获取分销用户分页列表
     *
     * @param pageReqVO 分销用户分页请求
     * @return 分销用户分页列表
     */
    @Override
    public PageResult<BrokerageUserDO> getBrokerageUserPage(BrokerageUserPageReqVO pageReqVO) {
        List<Long> childIds = getChildUserIdsByLevel(pageReqVO.getBindUserId(), pageReqVO.getLevel());
        // 有"绑定用户 Id"查询条件时，没有查到下级会员，直接返回空
        if (pageReqVO.getBindUserId() != null && CollUtil.isEmpty(childIds)) {
            return PageResult.empty();
        }
        return brokerageUserMapper.selectPage(pageReqVO, childIds);
    }

    /**
     * 校验是否能绑定用户
     *
     * @param user       分销用户
     * @param bindUserId 绑定用户 Id
     */
    private void validateCanBindUser(BrokerageUserDO user, Long bindUserId) {
        // 1.1 校验推广人是否存在
        MemberUserRespDTO bindUserInfo = memberUserApi.getUser(bindUserId).getCheckedData();
        if (bindUserInfo == null) {
            throw exception(BROKERAGE_USER_NOT_EXISTS);
        }
        // 1.2 校验要绑定的用户有无推广资格
        BrokerageUserDO bindUser = getOrCreateBrokerageUser(bindUserId);
        if (bindUser == null || BooleanUtil.isFalse(bindUser.getBrokerageEnabled())) {
            throw exception(BROKERAGE_BIND_USER_NOT_ENABLED);
        }

        // 2. 校验绑定自己
        if (Objects.equals(user.getId(), bindUserId)) {
            throw exception(BROKERAGE_BIND_SELF);
        }

        // 3. 下级不能绑定自己的上级
        for (int i = 0; i <= Short.MAX_VALUE; i++) {
            if (Objects.equals(bindUser.getBindUserId(), user.getId())) {
                throw exception(BROKERAGE_BIND_LOOP);
            }
            bindUser = getBrokerageUser(bindUser.getBindUserId());
            // 找到根节点，结束循环
            if (bindUser == null || bindUser.getBindUserId() == null) {
                break;
            }
        }
    }

    /**
     * 校验分销用户是否存在
     *
     * @param id 用户 Id
     * @return 分销用户
     */
    private BrokerageUserDO validateBrokerageUserExists(Long id) {
        BrokerageUserDO brokerageUserDO = brokerageUserMapper.selectById(id);
        if (brokerageUserDO == null) {
            throw exception(BROKERAGE_USER_NOT_EXISTS);
        }
        return brokerageUserDO;
    }

    /**
     * 补全绑定用户的字段
     *
     * @param bindUserId    绑定的用户 Id
     * @param brokerageUser update 对象
     * @return 补全后的 update 对象
     */
    private BrokerageUserDO fillBindUserData(Long bindUserId, BrokerageUserDO brokerageUser) {
        return brokerageUser.setBindUserId(bindUserId).setBindUserTime(LocalDateTime.now());
    }

    /**
     * 根据绑定用户 Id，获取下级用户 Id 列表
     *
     * @param bindUserId 绑定用户 Id
     * @param level      下级用户的层级
     *                   如果 level 为空，则查询 1+2 两个层级
     * @return 下级用户 Id 列表
     */
    private List<Long> getChildUserIdsByLevel(Long bindUserId, Integer level) {
        if (bindUserId == null) {
            return Collections.emptyList();
        }
        // 先查第 1 级
        List<Long> bindUserIds = brokerageUserMapper.selectIdListByBindUserIdIn(Collections.singleton(bindUserId));
        if (CollUtil.isEmpty(bindUserIds)) {
            return Collections.emptyList();
        }

        // 情况一：level 为空，查询所有级别
        if (level == null) {
            // 再查第 2 级，并合并结果
            bindUserIds.addAll(brokerageUserMapper.selectIdListByBindUserIdIn(bindUserIds));
            return bindUserIds;
        }
        // 情况二：level 为 1，只查询第 1 级
        if (level == 1) {
            return bindUserIds;
        }
        // 情况三：level 为 1，只查询第 2 级
        if (level == 2) {
            return brokerageUserMapper.selectIdListByBindUserIdIn(bindUserIds);
        }
        throw exception(BROKERAGE_USER_LEVEL_NOT_SUPPORT);
    }
}
