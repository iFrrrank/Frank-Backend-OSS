package com.frank.cloud.module.trade.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.api.dto.PayRefundCreateReqDTO;
import com.frank.cloud.module.trade.entity.AfterSaleDO;
import com.frank.cloud.module.trade.entity.AfterSaleLogDO;
import com.frank.cloud.module.trade.entity.TradeOrderDO;
import com.frank.cloud.module.trade.entity.TradeOrderItemDO;
import com.frank.cloud.module.trade.entity.vo.AfterSaleDetailRespVO;
import com.frank.cloud.module.trade.entity.vo.AfterSaleLogRespVO;
import com.frank.cloud.module.trade.entity.vo.AfterSaleRespPageItemVO;
import com.frank.cloud.module.trade.entity.vo.MemberUserRespVO;
import com.frank.cloud.module.trade.entity.vo.TradeOrderBaseVO;
import com.frank.cloud.module.trade.framework.order.config.TradeOrderProperties;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

@Mapper
public interface AfterSaleConvert {

    AfterSaleConvert INSTANCE = Mappers.getMapper(AfterSaleConvert.class);

    MemberUserRespVO convert(MemberUserRespDTO bean);

    TradeOrderBaseVO convert(TradeOrderDO bean);

    PayRefundCreateReqDTO convert(String userIp, AfterSaleDO afterSale, TradeOrderProperties orderProperties);

    default AfterSaleDetailRespVO convert(AfterSaleDO afterSale, TradeOrderDO order, TradeOrderItemDO orderItem, MemberUserRespDTO user, List<AfterSaleLogDO> logs) {
        AfterSaleDetailRespVO respVO = convert02(afterSale);
        // 处理用户信息
        respVO.setUser(convert(user));
        // 处理订单信息
        respVO.setOrder(convert(order));
        respVO.setOrderItem(convert02(orderItem));
        // 处理售后日志
        respVO.setLogs(convertList1(logs));
        return respVO;
    }

    AfterSaleDetailRespVO convert02(AfterSaleDO bean);

    AfterSaleDetailRespVO.OrderItem convert02(TradeOrderItemDO bean);

    List<AfterSaleLogRespVO> convertList1(List<AfterSaleLogDO> list);

    PageResult<AfterSaleRespPageItemVO> convertPage(PageResult<AfterSaleDO> page);

    default PageResult<AfterSaleRespPageItemVO> convertPage(PageResult<AfterSaleDO> pageResult, Map<Long, MemberUserRespDTO> memberUsers) {
        PageResult<AfterSaleRespPageItemVO> voPageResult = convertPage(pageResult);
        // 处理会员
        voPageResult.getList().forEach(afterSale -> afterSale.setUser(convert(memberUsers.get(afterSale.getUserId()))));
        return voPageResult;
    }
}
