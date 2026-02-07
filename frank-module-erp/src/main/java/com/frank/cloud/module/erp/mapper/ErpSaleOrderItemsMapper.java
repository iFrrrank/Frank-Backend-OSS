package com.frank.cloud.module.erp.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.erp.entity.ErpSaleOrderItemsDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface ErpSaleOrderItemsMapper extends BaseMapperX<ErpSaleOrderItemsDO> {

    default List<ErpSaleOrderItemsDO> selectListByOrderId(Long orderId) {
        return selectList(ErpSaleOrderItemsDO::getOrderId, orderId);
    }

    default void deleteByOrderId(Long orderId) {
        delete(ErpSaleOrderItemsDO::getOrderId, orderId);
    }

    default List<ErpSaleOrderItemsDO> selectListByOrderIds(Collection<Long> orderIds) {
        return selectList(ErpSaleOrderItemsDO::getOrderId, orderIds);
    }
}
