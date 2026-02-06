package com.frank.cloud.module.erp.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.erp.entity.ErpPurchaseOrderItemsDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ErpPurchaseOrderItemsMapper extends BaseMapperX<ErpPurchaseOrderItemsDO> {

    default List<ErpPurchaseOrderItemsDO> selectListByOrderId(Long orderId) {
        return selectList(ErpPurchaseOrderItemsDO::getOrderId, orderId);
    }
}
