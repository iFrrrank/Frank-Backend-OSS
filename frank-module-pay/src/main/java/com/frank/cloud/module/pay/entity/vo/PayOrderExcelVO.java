package com.frank.cloud.module.pay.entity.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.frank.cloud.framework.excel.core.annotations.DictFormat;
import com.frank.cloud.framework.excel.core.convert.DictConvert;
import com.frank.cloud.framework.excel.core.convert.MoneyConvert;
import com.frank.cloud.module.constants.DictTypeConstants;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 支付订单 Excel VO
 */
@Data
public class PayOrderExcelVO {

    @ExcelProperty("订单号")
    private Long id;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty(value = "支付金额", converter = MoneyConvert.class)
    private Integer price;

    @ExcelProperty(value = "退款金额", converter = MoneyConvert.class)
    private Integer refundPrice;

    @ExcelProperty(value = "手续金额", converter = MoneyConvert.class)
    private Integer channelFeePrice;

    @ExcelProperty("商户单号")
    private String merchantOrderId;

    @ExcelProperty(value = "支付单号")
    private String no;

    @ExcelProperty("渠道单号")
    private String channelOrderNo;

    @ExcelProperty(value = "支付状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.ORDER_STATUS)
    private Integer status;

    @ExcelProperty(value = "渠道编号名称", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.CHANNEL_CODE)
    private String channelCode;

    @ExcelProperty("订单支付成功时间")
    private LocalDateTime successTime;

    @ExcelProperty("订单失效时间")
    private LocalDateTime expireTime;

    @ExcelProperty(value = "应用名称")
    private String appName;

    @ExcelProperty("商品标题")
    private String subject;

    @ExcelProperty("商品描述")
    private String body;
}
