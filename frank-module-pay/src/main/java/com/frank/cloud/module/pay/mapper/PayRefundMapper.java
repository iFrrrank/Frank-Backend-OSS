package com.frank.cloud.module.pay.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.pay.entity.PayRefundDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PayRefundMapper extends BaseMapperX<PayRefundDO> {

    default Long selectCountByAppId(Long appId) {
        return selectCount(PayRefundDO::getAppId, appId);
    }

    default PayRefundDO selectByNo(String no) {
        return selectOne(PayRefundDO::getNo, no);
    }

    default Long selectCountByAppIdAndOrderId(Long appId, Long orderId, Integer status) {
        return selectCount(new LambdaQueryWrapperX<PayRefundDO>().eq(PayRefundDO::getAppId, appId).eq(PayRefundDO::getOrderId, orderId).eq(PayRefundDO::getStatus, status));
    }

    default PayRefundDO selectByAppIdAndMerchantRefundId(Long appId, String merchantRefundId) {
        return selectOne(new LambdaQueryWrapperX<PayRefundDO>().eq(PayRefundDO::getAppId, appId).eq(PayRefundDO::getMerchantRefundId, merchantRefundId));
    }

    default PayRefundDO selectByAppIdAndNo(Long appId, String no) {
        return selectOne(new LambdaQueryWrapperX<PayRefundDO>().eq(PayRefundDO::getAppId, appId).eq(PayRefundDO::getNo, no));
    }

    default int updateByIdAndStatus(Long id, Integer status, PayRefundDO update) {
        return update(update, new LambdaQueryWrapper<PayRefundDO>().eq(PayRefundDO::getId, id).eq(PayRefundDO::getStatus, status));
    }
}
