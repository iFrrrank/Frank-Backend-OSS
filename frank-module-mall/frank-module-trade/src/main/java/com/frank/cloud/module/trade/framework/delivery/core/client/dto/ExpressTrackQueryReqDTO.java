package com.frank.cloud.module.trade.framework.delivery.core.client.dto;

import com.frank.cloud.module.trade.entity.DeliveryExpressDO;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 快递轨迹的查询 Req DTO
 */
@Data
@Accessors(chain = true)
public class ExpressTrackQueryReqDTO {

    /**
     * 快递公司编码
     * 对应 {@link DeliveryExpressDO#getCode()}
     */
    private String expressCode;

    /**
     * 发货快递单号
     */
    private String logisticsNo;

    /**
     * 收、寄件人的电话号码
     */
    private String phone;

    /**
     * 自定义名称（顺丰专用）
     */
    private String customerName;
}
