package com.frank.cloud.module.promotion.entity.convert;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.dto.CombinationRecordCreateReqDTO;
import com.frank.cloud.module.api.dto.CombinationRecordCreateRespDTO;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.api.dto.ProductSkuRespDTO;
import com.frank.cloud.module.api.dto.ProductSpuRespDTO;
import com.frank.cloud.module.enums.CombinationRecordStatusEnum;
import com.frank.cloud.module.promotion.entity.PromotionCombinationActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionCombinationProductDO;
import com.frank.cloud.module.promotion.entity.PromotionCombinationRecordDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityPageItemRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityUpdateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationProductBaseVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationProductRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationRecordPageItemRespVO;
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
public interface PromotionCombinationActivityConvert {

    PromotionCombinationActivityConvert INSTANCE = Mappers.getMapper(PromotionCombinationActivityConvert.class);

    PromotionCombinationActivityDO convert(PromotionCombinationActivityCreateReqVO bean);

    PromotionCombinationActivityDO convert(PromotionCombinationActivityUpdateReqVO bean);

    @Mapping(target = "spuId", source = "product.spuId")
    @Mapping(target = "activityId", source = "activity.id")
    @Mapping(target = "id", ignore = true)
    PromotionCombinationProductDO convert(PromotionCombinationActivityDO activity, PromotionCombinationProductBaseVO product);

    PromotionCombinationActivityRespVO convert(PromotionCombinationActivityDO bean);

    PageResult<PromotionCombinationRecordPageItemRespVO> convert(PageResult<PromotionCombinationRecordDO> result);

    default PromotionCombinationActivityRespVO convert(PromotionCombinationActivityDO activity, List<PromotionCombinationProductDO> products) {
        return convert(activity).setProducts(convertList(products));
    }

    default PageResult<PromotionCombinationRecordPageItemRespVO> convert(PageResult<PromotionCombinationRecordDO> recordPage,
            List<PromotionCombinationActivityDO> activities, List<PromotionCombinationProductDO> products) {
        PageResult<PromotionCombinationRecordPageItemRespVO> result = convert(recordPage);
        // 拼接关联属性
        Map<Long, PromotionCombinationActivityDO> activityMap = convertMap(activities, PromotionCombinationActivityDO::getId);
        Map<Long, List<PromotionCombinationProductDO>> productsMap = convertMultiMap(products, PromotionCombinationProductDO::getActivityId);
        result.setList(CollectionUtils.convertList(result.getList(), item -> {
            findAndThen(activityMap, item.getActivityId(), activity -> {
                item.setActivity(convert(activity).setProducts(convertList(productsMap.get(item.getActivityId()))));
            });
            return item;
        }));
        return result;
    }

    PromotionCombinationRecordDO convert(CombinationRecordCreateReqDTO reqDTO);

    default PromotionCombinationRecordDO convert(CombinationRecordCreateReqDTO reqDTO, PromotionCombinationActivityDO activity, MemberUserRespDTO user, ProductSpuRespDTO spu, ProductSkuRespDTO sku) {
        return convert(reqDTO).setVirtualGroup(false)
                .setStatus(CombinationRecordStatusEnum.IN_PROGRESS.getStatus()) // 创建后默认状态为进行中
                .setUserSize(activity.getUserSize()).setUserCount(1) // 默认就是 1 插入后会接着更新一次所有的拼团记录
                .setNickname(user.getNickname()).setAvatar(user.getAvatar()) // 用户信息
                .setSpuName(spu.getName()).setPicUrl(ObjectUtil.defaultIfBlank(sku.getPicUrl(), spu.getPicUrl())); // 商品信息
    }

    default CombinationRecordCreateRespDTO convert(PromotionCombinationRecordDO combinationRecord) {
        return new CombinationRecordCreateRespDTO().setCombinationActivityId(combinationRecord.getActivityId())
                .setCombinationRecordId(combinationRecord.getId()).setCombinationHeadId(combinationRecord.getHeadId());
    }

    List<PromotionCombinationProductRespVO> convertList(List<PromotionCombinationProductDO> productDOs);

    default List<PromotionCombinationProductDO> convertList(List<? extends PromotionCombinationProductBaseVO> products, PromotionCombinationActivityDO activity) {
        return CollectionUtils.convertList(products, item -> convert(activity, item).setActivityStatus(activity.getStatus()));
    }

    default List<PromotionCombinationActivityRespVO> convertList(List<PromotionCombinationActivityDO> list, List<PromotionCombinationProductDO> productList, List<ProductSpuRespDTO> spuList) {
        List<PromotionCombinationActivityRespVO> activityList = BeanUtils.toBean(list, PromotionCombinationActivityRespVO.class);
        Map<Long, ProductSpuRespDTO> spuMap = convertMap(spuList, ProductSpuRespDTO::getId);
        Map<Long, List<PromotionCombinationProductDO>> productMap = convertMultiMap(productList, PromotionCombinationProductDO::getActivityId);
        return CollectionUtils.convertList(activityList, item -> {
            // 设置 product 信息
            item.setCombinationPrice(getMinValue(productMap.get(item.getId()), PromotionCombinationProductDO::getCombinationPrice));
            // 设置 SPU 信息
            findAndThen(spuMap, item.getSpuId(), spu -> item.setSpuName(spu.getName()).setPicUrl(spu.getPicUrl()).setMarketPrice(spu.getMarketPrice()));
            return item;
        });
    }

    PageResult<PromotionCombinationActivityPageItemRespVO> convertPage(PageResult<PromotionCombinationActivityDO> page);

    default PageResult<PromotionCombinationActivityPageItemRespVO> convertPage(PageResult<PromotionCombinationActivityDO> page, List<PromotionCombinationProductDO> productList,
            Map<Long, Integer> groupCountMap, Map<Long, Integer> groupSuccessCountMap,
            Map<Long, Integer> recordCountMap, List<ProductSpuRespDTO> spuList) {
        PageResult<PromotionCombinationActivityPageItemRespVO> pageResult = convertPage(page);
        Map<Long, ProductSpuRespDTO> spuMap = convertMap(spuList, ProductSpuRespDTO::getId);
        Map<Long, List<PromotionCombinationProductDO>> productMap = convertMultiMap(productList, PromotionCombinationProductDO::getActivityId);
        pageResult.getList().forEach(item -> {
            MapUtils.findAndThen(spuMap, item.getSpuId(), spu -> item.setSpuName(spu.getName()).setPicUrl(spu.getPicUrl()).setMarketPrice(spu.getMarketPrice()));
            item.setProducts(convertList(productMap.get(item.getId())));
            // 设置统计字段
            item.setGroupCount(groupCountMap.getOrDefault(item.getId(), 0)).setGroupSuccessCount(groupSuccessCountMap.getOrDefault(item.getId(), 0))
                    .setRecordCount(recordCountMap.getOrDefault(item.getId(), 0));
        });
        return pageResult;
    }
}
