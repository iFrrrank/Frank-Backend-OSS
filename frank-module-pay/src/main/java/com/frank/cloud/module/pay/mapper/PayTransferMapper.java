package com.frank.cloud.module.pay.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.pay.entity.PayTransferDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PayTransferMapper extends BaseMapperX<PayTransferDO> {

    default PayTransferDO selectByNo(String no) {
        return selectOne(PayTransferDO::getNo, no);
    }
}
