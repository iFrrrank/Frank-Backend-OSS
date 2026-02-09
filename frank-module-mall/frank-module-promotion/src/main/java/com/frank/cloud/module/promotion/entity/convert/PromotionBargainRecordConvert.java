package com.frank.cloud.module.promotion.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionBargainActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionBargainRecordDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainRecordPageItemRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

@Mapper
public interface PromotionBargainRecordConvert {

    PromotionBargainRecordConvert INSTANCE = Mappers.getMapper(PromotionBargainRecordConvert.class);

    PageResult<PromotionBargainRecordPageItemRespVO> convertPage(PageResult<PromotionBargainRecordDO> page);

    default PageResult<PromotionBargainRecordPageItemRespVO> convertPage(PageResult<PromotionBargainRecordDO> page, Map<Long, Integer> helpCountMap,
                                                                         List<PromotionBargainActivityDO> activityList, Map<Long, MemberUserRespDTO> userMap) {
        PageResult<PromotionBargainRecordPageItemRespVO> pageResult = convertPage(page);
        // 拼接数据
        Map<Long, PromotionBargainActivityDO> activityMap = convertMap(activityList, PromotionBargainActivityDO::getId);
        pageResult.getList().forEach(record -> {
            MapUtils.findAndThen(userMap, record.getUserId(), user -> record.setNickname(user.getNickname()).setAvatar(user.getAvatar()));
            record.setActivity(PromotionBargainActivityConvert.INSTANCE.convert(activityMap.get(record.getActivityId()))).setHelpCount(helpCountMap.getOrDefault(record.getId(), 0));
        });
        return pageResult;
    }
}
