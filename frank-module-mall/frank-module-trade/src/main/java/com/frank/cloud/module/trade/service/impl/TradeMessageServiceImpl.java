package com.frank.cloud.module.trade.service.impl;

import com.frank.cloud.module.api.NotifyMessageSendApi;
import com.frank.cloud.module.api.dto.NotifySendSingleToUserReqDTO;
import com.frank.cloud.module.constants.MessageTemplateConstants;
import com.frank.cloud.module.trade.entity.bo.TradeOrderMessageWhenDeliveryOrderReqBO;
import com.frank.cloud.module.trade.service.TradeMessageService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

/**
 * Trade 消息 service 实现类
 */
@Service
@Validated
public class TradeMessageServiceImpl implements TradeMessageService {

    @Resource
    private NotifyMessageSendApi notifyMessageSendApi;

    @Override
    public void sendMessageWhenDeliveryOrder(TradeOrderMessageWhenDeliveryOrderReqBO reqBO) {
        if (true) {
            return;
        }
        // 1、构造消息
        Map<String, Object> msgMap = new HashMap<>(2);
        msgMap.put("orderId", reqBO.getOrderId());
        msgMap.put("deliveryMessage", reqBO.getMessage());

        // 2、发送站内信
        notifyMessageSendApi.sendSingleMessageToMember(new NotifySendSingleToUserReqDTO()
                .setUserId(reqBO.getUserId())
                .setTemplateCode(MessageTemplateConstants.SMS_ORDER_DELIVERY)
                .setTemplateParams(msgMap)).checkError();
    }
}
