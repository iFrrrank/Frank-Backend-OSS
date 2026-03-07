package com.frank.cloud.module.pay.api.impl;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.PayRefundApi;
import com.frank.cloud.module.api.dto.PayRefundCreateReqDTO;
import com.frank.cloud.module.api.dto.PayRefundRespDTO;
import com.frank.cloud.module.pay.entity.PayRefundDO;
import com.frank.cloud.module.pay.service.PayRefundService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@Validated
public class PayRefundApiImpl implements PayRefundApi {

    @Resource
    private PayRefundService payRefundService;

    @Override
    public CommonResult<Long> createRefund(PayRefundCreateReqDTO reqDTO) {
        return success(payRefundService.createRefund(reqDTO));
    }

    @Override
    public CommonResult<PayRefundRespDTO> getRefund(Long id) {
        PayRefundDO refund = payRefundService.getRefund(id);
        return success(BeanUtils.toBean(refund, PayRefundRespDTO.class));
    }
}
