package com.frank.cloud.module.erp.mapper;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.erp.entity.ErpSaleOutItemsDO;
import org.apache.ibatis.annotations.Mapper;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

@Mapper
public interface ErpSaleOutItemsMapper extends BaseMapperX<ErpSaleOutItemsDO> {

    /**
     * 通过销售订单号查询每个销售订单项的出库数量之和
     *
     * @param outIds 出库订单项号数组
     * @return key：销售订单项号；value：出库数量之和
     */
    default Map<Long, BigDecimal> selectOrderItemCountSumMapByOutIds(Collection<Long> outIds) {
        if (CollUtil.isEmpty(outIds)) {
            return Collections.emptyMap();
        }
        // SQL sum 查询
        List<Map<String, Object>> result = selectMaps(new QueryWrapper<ErpSaleOutItemsDO>()
                .select("order_item_id, SUM(count) AS sumCount").groupBy("order_item_id").in("out_id", outIds));
        // 获取数量
        return convertMap(result, obj -> (Long) obj.get("order_item_id"), obj -> (BigDecimal) obj.get("sumCount"));
    }

    default List<ErpSaleOutItemsDO> selectListByOutId(Long outId) {
        return selectList(ErpSaleOutItemsDO::getOutId, outId);
    }

    default void deleteByOutId(Long outId) {
        delete(ErpSaleOutItemsDO::getOutId, outId);
    }

    default List<ErpSaleOutItemsDO> selectListByOutIds(Collection<Long> outIds) {
        return selectList(ErpSaleOutItemsDO::getOutId, outIds);
    }
}
