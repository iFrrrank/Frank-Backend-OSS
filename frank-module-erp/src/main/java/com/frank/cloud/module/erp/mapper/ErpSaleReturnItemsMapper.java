package com.frank.cloud.module.erp.mapper;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.erp.entity.ErpSaleReturnItemsDO;
import org.apache.ibatis.annotations.Mapper;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

@Mapper
public interface ErpSaleReturnItemsMapper extends BaseMapperX<ErpSaleReturnItemsDO> {

    /**
     * 通过销售订单号查询每个销售订单项的退货数量之和
     *
     * @param returnIds 出库订单项 Ids
     * @return key：销售订单项 Id；value：退货数量之和
     */
    default Map<Long, BigDecimal> selectOrderItemCountSumMapByReturnIds(Collection<Long> returnIds) {
        if (CollUtil.isEmpty(returnIds)) {
            return Collections.emptyMap();
        }
        // SQL sum 查询
        List<Map<String, Object>> result = selectMaps(new QueryWrapper<ErpSaleReturnItemsDO>()
                .select("order_item_id, SUM(count) AS sumCount").groupBy("order_item_id").in("return_id", returnIds));
        // 获得数量
        return convertMap(result, obj -> (Long) obj.get("order_item_id"), obj -> (BigDecimal) obj.get("sumCount"));
    }

    default List<ErpSaleReturnItemsDO> selectListByReturnId(Long returnId) {
        return selectList(ErpSaleReturnItemsDO::getReturnId, returnId);
    }

    default void deleteByReturnId(Long returnId) {
        delete(ErpSaleReturnItemsDO::getReturnId, returnId);
    }

    default List<ErpSaleReturnItemsDO> selectListByReturnIds(Collection<Long> returnIds) {
        return selectList(ErpSaleReturnItemsDO::getReturnId, returnIds);
    }
}
