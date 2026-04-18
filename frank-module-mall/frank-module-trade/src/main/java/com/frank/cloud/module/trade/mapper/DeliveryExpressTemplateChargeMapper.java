package com.frank.cloud.module.trade.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.trade.entity.DeliveryExpressTemplateChargeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DeliveryExpressTemplateChargeMapper extends BaseMapperX<DeliveryExpressTemplateChargeDO> {

    default List<DeliveryExpressTemplateChargeDO> selectListByTemplateId(Long templateId) {
        return selectList(new LambdaQueryWrapper<DeliveryExpressTemplateChargeDO>().eq(DeliveryExpressTemplateChargeDO::getTemplateId, templateId));
    }

    default void deleteByTemplateId(Long templateId) {
        delete(new LambdaQueryWrapper<DeliveryExpressTemplateChargeDO>().eq(DeliveryExpressTemplateChargeDO::getTemplateId, templateId));
    }
}
