package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.dto.ProductSpuRespDTO;
import com.frank.cloud.module.api.dto.SeckillValidateJoinRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionSeckillActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionSeckillProductDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityDetailRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityUpdateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillProductBaseVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillProductRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMultiMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getMinValue;
import static com.frank.cloud.framework.common.util.collection.MapUtils.findAndThen;

@Mapper
public interface PromotionSeckillActivityConvert {

    PromotionSeckillActivityConvert INSTANCE = Mappers.getMapper(PromotionSeckillActivityConvert.class);

    PromotionSeckillActivityDO convert(PromotionSeckillActivityCreateReqVO bean);

    PromotionSeckillActivityDO convert(PromotionSeckillActivityUpdateReqVO bean);

    @Mapping(target = "stock", source = "product.stock")
    @Mapping(target = "activityId", source = "activity.id")
    @Mapping(target = "id", ignore = true)
    PromotionSeckillProductDO convert(PromotionSeckillActivityDO activity, PromotionSeckillProductBaseVO product);

    default PromotionSeckillActivityDetailRespVO convert(PromotionSeckillActivityDO activity, List<PromotionSeckillProductDO> products) {
        return convert1(activity).setProducts(convertList2(products));
    }

    SeckillValidateJoinRespDTO convert(PromotionSeckillActivityDO activity, PromotionSeckillProductDO product);

    PromotionSeckillActivityDetailRespVO convert1(PromotionSeckillActivityDO activity);

    default List<PromotionSeckillProductDO> convertList(List<? extends PromotionSeckillProductBaseVO> products, PromotionSeckillActivityDO activity) {
        return CollectionUtils.convertList(products, item -> convert(activity, item).setActivityStatus(activity.getStatus()));
    }

    default List<PromotionSeckillActivityRespVO> convertList(List<PromotionSeckillActivityDO> list, List<PromotionSeckillProductDO> productList, List<ProductSpuRespDTO> spuList) {
        List<PromotionSeckillActivityRespVO> activityList = BeanUtils.toBean(list, PromotionSeckillActivityRespVO.class);
        Map<Long, ProductSpuRespDTO> spuMap = convertMap(spuList, ProductSpuRespDTO::getId);
        Map<Long, List<PromotionSeckillProductDO>> productMap = convertMultiMap(productList, PromotionSeckillProductDO::getActivityId);
        return CollectionUtils.convertList(activityList, item -> {
            // 设置 product 信息
            item.setSeckillPrice(getMinValue(productMap.get(item.getId()), PromotionSeckillProductDO::getSeckillPrice));
            // 设置 SPU 信息
            findAndThen(spuMap, item.getSpuId(), spu -> item.setSpuName(spu.getName()).setPicUrl(spu.getPicUrl()).setMarketPrice(spu.getMarketPrice()));
            return item;
        });
    }

    List<PromotionSeckillProductRespVO> convertList2(List<PromotionSeckillProductDO> list);

    PageResult<PromotionSeckillActivityRespVO> convertPage(PageResult<PromotionSeckillActivityDO> page);

    default PageResult<PromotionSeckillActivityRespVO> convertPage(PageResult<PromotionSeckillActivityDO> page, List<PromotionSeckillProductDO> seckillProducts, List<ProductSpuRespDTO> spuList) {
        PageResult<PromotionSeckillActivityRespVO> pageResult = convertPage(page);
        // 拼接商品
        Map<Long, ProductSpuRespDTO> spuMap = convertMap(spuList, ProductSpuRespDTO::getId);
        Map<Long, List<PromotionSeckillProductDO>> productMap = convertMultiMap(seckillProducts, PromotionSeckillProductDO::getActivityId);
        pageResult.getList().forEach(activity -> {
            activity.setProducts(convertList2(productMap.get(activity.getId())));
            findAndThen(spuMap, activity.getSpuId(), spu -> activity.setSpuName(spu.getName()).setPicUrl(spu.getPicUrl()).setMarketPrice(spu.getMarketPrice()));
        });
        return pageResult;
    }
}
