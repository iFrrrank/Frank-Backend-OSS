package com.frank.cloud.module.trade.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.trade.entity.DeliveryExpressTemplateFreeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DeliveryExpressTemplateFreeMapper extends BaseMapperX<DeliveryExpressTemplateFreeDO> {

    default List<DeliveryExpressTemplateFreeDO> selectListByTemplateId(Long templateId) {
        return selectList(new LambdaQueryWrapper<DeliveryExpressTemplateFreeDO>().eq(DeliveryExpressTemplateFreeDO::getTemplateId, templateId));
    }

    default void deleteByTemplateId(Long templateId) {
        delete(new LambdaQueryWrapper<DeliveryExpressTemplateFreeDO>().eq(DeliveryExpressTemplateFreeDO::getTemplateId, templateId));
    }
}
