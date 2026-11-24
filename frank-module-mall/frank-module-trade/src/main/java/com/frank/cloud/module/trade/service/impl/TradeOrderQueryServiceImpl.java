package com.frank.cloud.module.trade.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.MemberUserApi;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.enums.TradeOrderRefundStatusEnum;
import com.frank.cloud.module.trade.entity.DeliveryExpressDO;
import com.frank.cloud.module.trade.entity.TradeOrderDO;
import com.frank.cloud.module.trade.entity.TradeOrderItemDO;
import com.frank.cloud.module.trade.entity.vo.TradeOrderPageReqVO;
import com.frank.cloud.module.trade.entity.vo.TradeOrderSummaryRespVO;
import com.frank.cloud.module.trade.framework.delivery.core.client.ExpressClientFactory;
import com.frank.cloud.module.trade.framework.delivery.core.client.dto.ExpressTrackQueryReqDTO;
import com.frank.cloud.module.trade.framework.delivery.core.client.dto.ExpressTrackRespDTO;
import com.frank.cloud.module.trade.framework.redis.RedisKeyConstants;
import com.frank.cloud.module.trade.mapper.TradeOrderItemMapper;
import com.frank.cloud.module.trade.mapper.TradeOrderMapper;
import com.frank.cloud.module.trade.service.DeliveryExpressService;
import com.frank.cloud.module.trade.service.TradeOrderQueryService;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EXPRESS_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ORDER_NOT_FOUND;

@Service
public class TradeOrderQueryServiceImpl implements TradeOrderQueryService {

    @Resource
    private TradeOrderMapper tradeOrderMapper;

    @Resource
    private TradeOrderItemMapper tradeOrderItemMapper;

    @Resource
    private ExpressClientFactory expressClientFactory;

    @Resource
    private DeliveryExpressService deliveryExpressService;

    @Resource
    private MemberUserApi memberUserApi;

    /**
     * 获取交易订单
     *
     * @param orderId 交易订单编号
     * @return 交易订单
     */
    @Override
    public TradeOrderDO getOrder(Long orderId) {
        return tradeOrderMapper.selectById(orderId);
    }

    /**
     * 获取交易订单项
     *
     * @param orderItemId 交易订单项 Id
     * @return 交易订单项
     */
    @Override
    public TradeOrderItemDO getOrderItem(Long orderItemId) {
        return tradeOrderItemMapper.selectById(orderItemId);
    }

    /**
     * 获取指定用户，指定活动，指定状态的交易订单
     *
     * @param userId                用户 Id
     * @param combinationActivityId 活动 Id
     * @param status                订单状态
     * @return 交易订单
     */
    @Override
    public TradeOrderDO getOrderByUserIdAndStatusAndCombination(Long userId, Long combinationActivityId, Integer status) {
        return tradeOrderMapper.selectByUserIdAndCombinationActivityIdAndStatus(userId, combinationActivityId, status);
    }

    /**
     * 获取交易订单分页列表
     *
     * @param reqVO 交易订单分页请求
     * @return 交易订单分页列表
     */
    @Override
    public PageResult<TradeOrderDO> getOrderPage(TradeOrderPageReqVO reqVO) {
        // 根据用户查询条件构建用户 Ids
        Set<Long> userIds = buildQueryConditionUserIds(reqVO);
        // 没查询到用户，说明肯定也没他的订单
        if (userIds == null) {
            return PageResult.empty();
        }

        // 分页查询
        return tradeOrderMapper.selectPage(reqVO, userIds);
    }

    /**
     * 根据交易订单编号数组查询交易订单项
     *
     * @param orderIds 交易订单 Ids
     * @return 交易订单项数组
     */
    @Override
    public List<TradeOrderItemDO> getOrderItemListByOrderId(Collection<Long> orderIds) {
        if (CollUtil.isEmpty(orderIds)) {
            return Collections.emptyList();
        }
        return tradeOrderItemMapper.selectListByOrderId(orderIds);
    }

    /**
     * 获取交易订单统计
     *
     * @param reqVO 交易订单分页请求
     * @return 交易订单统计
     */
    @Override
    public TradeOrderSummaryRespVO getOrderSummary(TradeOrderPageReqVO reqVO) {
        // 根据用户查询条件构建用户 Id列表
        Set<Long> userIds = buildQueryConditionUserIds(reqVO);
        // 没查询到用户，说明肯定也没他的订单
        if (userIds == null) {
            return new TradeOrderSummaryRespVO();
        }
        // 查询每个售后状态对应的数量、金额
        List<Map<String, Object>> list = tradeOrderMapper.selectOrderSummaryGroupByRefundStatus(reqVO, userIds);

        TradeOrderSummaryRespVO vo = new TradeOrderSummaryRespVO().setAfterSaleCount(0L).setAfterSalePrice(0L);
        for (Map<String, Object> map : list) {
            Long count = MapUtil.getLong(map, "count", 0L);
            Long price = MapUtil.getLong(map, "price", 0L);
            // 未退款的计入订单，部分退款、全部退款计入售后
            if (TradeOrderRefundStatusEnum.NONE.getStatus().equals(MapUtil.getInt(map, "refundStatus"))) {
                vo.setOrderCount(count).setOrderPayPrice(price);
            } else {
                vo.setAfterSaleCount(vo.getAfterSaleCount() + count).setAfterSalePrice(vo.getAfterSalePrice() + price);
            }
        }
        return vo;
    }

    /**
     * 获取订单的物流轨迹
     *
     * @param id 订单编号
     * @return 物流轨迹数组
     */
    @Override
    public List<ExpressTrackRespDTO> getExpressTrackList(Long id) {
        // 查询订单
        TradeOrderDO order = tradeOrderMapper.selectById(id);
        if (order == null) {
            throw exception(ORDER_NOT_FOUND);
        }
        // 查询物流
        return getExpressTrackList(order);
    }

    /**
     * 获取订单的物流轨迹
     *
     * @param order 订单
     * @return 物流轨迹
     */
    private List<ExpressTrackRespDTO> getExpressTrackList(TradeOrderDO order) {
        if (order.getLogisticsId() == null) {
            return Collections.emptyList();
        }
        // 查询物流公司
        DeliveryExpressDO express = deliveryExpressService.getDeliveryExpress(order.getLogisticsId());
        if (express == null) {
            throw exception(EXPRESS_NOT_EXISTS);
        }
        // 查询物流轨迹
        return getSelf().getExpressTrackList(express.getCode(), order.getLogisticsNo(), order.getReceiverMobile());
    }

    /**
     * 查询物流轨迹
     * 缓存的目的：考虑及时性要求不高，但是每次调用需要钱
     *
     * @param code           快递公司编码
     * @param logisticsNo    发货快递单号
     * @param receiverMobile 收、寄件人的电话号码
     * @return 物流轨迹
     */
    @Cacheable(cacheNames = RedisKeyConstants.EXPRESS_TRACK, key = "#code + '-' + #logisticsNo + '-' + #receiverMobile", unless = "#result == null")
    public List<ExpressTrackRespDTO> getExpressTrackList(String code, String logisticsNo, String receiverMobile) {
        return expressClientFactory.getDefaultExpressClient().getExpressTrackList(new ExpressTrackQueryReqDTO().setExpressCode(code).setLogisticsNo(logisticsNo).setPhone(receiverMobile));
    }

    /**
     * 根据用户查询条件构建用户 Ids
     *
     * @param reqVO 交易订单分页请求
     * @return 用户 Ids
     */
    private Set<Long> buildQueryConditionUserIds(TradeOrderPageReqVO reqVO) {
        // 获取 userId 相关的查询
        Set<Long> userIds = new HashSet<>();
        if (StrUtil.isNotEmpty(reqVO.getUserMobile())) {
            MemberUserRespDTO user = memberUserApi.getUserByMobile(reqVO.getUserMobile()).getCheckedData();
            // 没查询到用户，说明肯定也没他的订单
            if (user == null) {
                return null;
            }
            userIds.add(user.getId());
        }
        if (StrUtil.isNotEmpty(reqVO.getUserNickname())) {
            List<MemberUserRespDTO> users = memberUserApi.getUserListByNickname(reqVO.getUserNickname()).getCheckedData();
            // 没查询到用户，说明肯定也没他的订单
            if (CollUtil.isEmpty(users)) {
                return null;
            }
            userIds.addAll(convertSet(users, MemberUserRespDTO::getId));
        }
        return userIds;
    }

    /**
     * 获取自身的代理对象，解决 AOP 生效问题
     *
     * @return 自己
     */
    private TradeOrderQueryServiceImpl getSelf() {
        return SpringUtil.getBean(getClass());
    }
}
