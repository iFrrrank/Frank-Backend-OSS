package com.frank.cloud.module.erp.mapper;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.erp.entity.ErpPurchaseInItemsDO;
import org.apache.ibatis.annotations.Mapper;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

@Mapper
public interface ErpPurchaseInItemsMapper extends BaseMapperX<ErpPurchaseInItemsDO> {

    /**
     * 通过采购订单编号查询每个采购订单项的入库数量之和
     *
     * @param inIds 入库订单项 Ids
     * @return key：采购订单项编号；value：入库数量之和
     */
    default Map<Long, BigDecimal> selectOrderItemCountSumMapByInIds(Collection<Long> inIds) {
        if (CollUtil.isEmpty(inIds)) {
            return Collections.emptyMap();
        }
        // SQL sum 查询
        List<Map<String, Object>> result = selectMaps(new QueryWrapper<ErpPurchaseInItemsDO>()
                .select("order_item_id, SUM(count) AS sumCount")
                .groupBy("order_item_id")
                .in("in_id", inIds));
        // 获取数量
        return convertMap(result,
                obj -> {
                    Object idObj = obj.get("order_item_id");
                    return idObj == null ? null : ((Number) idObj).longValue();
                },
                obj -> {
                    Object countObj = obj.get("sumCount");
                    return countObj == null ? BigDecimal.ZERO : new BigDecimal(countObj.toString());
                }
        );
    }

    default List<ErpPurchaseInItemsDO> selectListByInId(Long inId) {
        return selectList(ErpPurchaseInItemsDO::getInId, inId);
    }

    default void deleteByInId(Long inId) {
        delete(ErpPurchaseInItemsDO::getInId, inId);
    }

    default List<ErpPurchaseInItemsDO> selectListByInIds(Collection<Long> inIds) {
        return selectList(ErpPurchaseInItemsDO::getInId, inIds);
    }
}
