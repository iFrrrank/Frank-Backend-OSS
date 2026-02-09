package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.ProductSpuRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionBargainActivityDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainActivityBaseVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainActivityPageItemRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainActivityRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.collection.MapUtils.findAndThen;

@Mapper
public interface PromotionBargainActivityConvert {

    PromotionBargainActivityConvert INSTANCE = Mappers.getMapper(PromotionBargainActivityConvert.class);

    PromotionBargainActivityDO convert(PromotionBargainActivityBaseVO bean);

    PromotionBargainActivityRespVO convert(PromotionBargainActivityDO bean);

    PageResult<PromotionBargainActivityPageItemRespVO> convertPage(PageResult<PromotionBargainActivityDO> page);

    default PageResult<PromotionBargainActivityPageItemRespVO> convertPage(PageResult<PromotionBargainActivityDO> page, List<ProductSpuRespDTO> spuList,
                                                                           Map<Long, Integer> recordUserCountMap, Map<Long, Integer> recordSuccessUserCountMap,
                                                                           Map<Long, Integer> helpUserCountMap) {
        PageResult<PromotionBargainActivityPageItemRespVO> result = convertPage(page);
        // 拼接关联属性
        Map<Long, ProductSpuRespDTO> spuMap = convertMap(spuList, ProductSpuRespDTO::getId);
        result.getList().forEach(item -> {
            findAndThen(spuMap, item.getSpuId(), spu -> {
                item.setPicUrl(spu.getPicUrl()).setSpuName(spu.getName());
            });
            // 设置统计字段
            item.setRecordUserCount(recordUserCountMap.getOrDefault(item.getId(), 0))
                    .setRecordSuccessUserCount(recordSuccessUserCountMap.getOrDefault(item.getId(), 0))
                    .setHelpUserCount(helpUserCountMap.getOrDefault(item.getId(), 0));
        });
        return result;
    }
}
