package com.frank.cloud.module.erp.mapper;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.erp.entity.ErpPurchaseReturnItemsDO;
import org.apache.ibatis.annotations.Mapper;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

@Mapper
public interface ErpPurchaseReturnItemsMapper extends BaseMapperX<ErpPurchaseReturnItemsDO> {

    /**
     * 通过采购订单编号查询每个采购订单项的退货数量之和
     *
     * @param returnIds 入库订单项 Ids
     * @return key：采购订单项编号；value：退货数量之和
     */
    default Map<Long, BigDecimal> selectOrderItemCountSumMapByReturnIds(Collection<Long> returnIds) {
        if (CollUtil.isEmpty(returnIds)) {
            return Collections.emptyMap();
        }
        // SQL sum 查询
        List<Map<String, Object>> result = selectMaps(new QueryWrapper<ErpPurchaseReturnItemsDO>()
                .select("order_item_id, SUM(count) AS sumCount")
                .groupBy("order_item_id")
                .in("return_id", returnIds));
        // 获取数量
        return convertMap(result, obj -> (Long) obj.get("order_item_id"), obj -> (BigDecimal) obj.get("sumCount"));
    }

    default List<ErpPurchaseReturnItemsDO> selectListByReturnId(Long returnId) {
        return selectList(ErpPurchaseReturnItemsDO::getReturnId, returnId);
    }

    default void deleteByReturnId(Long returnId) {
        delete(ErpPurchaseReturnItemsDO::getReturnId, returnId);
    }

    default List<ErpPurchaseReturnItemsDO> selectListByReturnIds(Collection<Long> returnIds) {
        return selectList(ErpPurchaseReturnItemsDO::getReturnId, returnIds);
    }
}
