package com.frank.cloud.module.promotion.mapper;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.PromotionBargainRecordDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainRecordPageReqVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Mapper
public interface PromotionBargainRecordMapper extends BaseMapperX<PromotionBargainRecordDO> {

    default Map<Long, Integer> selectUserCountByActivityIdsAndStatus(Collection<Long> activityIds, Integer status) {
        // SQL count 查询
        List<Map<String, Object>> result = selectMaps(new QueryWrapper<PromotionBargainRecordDO>()
                .select("COUNT(DISTINCT(user_id)) AS userCount, activity_id AS activityId")
                .in("activity_id", activityIds)
                .eq(status != null, "status", status)
                .groupBy("activity_id"));
        if (CollUtil.isEmpty(result)) {
            return Collections.emptyMap();
        }
        // 转换数据
        return CollectionUtils.convertMap(result, record -> MapUtil.getLong(record, "activityId"), record -> MapUtil.getInt(record, "userCount"));
    }

    default PageResult<PromotionBargainRecordDO> selectPage(PromotionBargainRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PromotionBargainRecordDO>()
                .eqIfPresent(PromotionBargainRecordDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(PromotionBargainRecordDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PromotionBargainRecordDO::getId));
    }
}
