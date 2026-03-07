package com.frank.cloud.module.promotion.mapper;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.promotion.entity.PromotionCombinationRecordDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationRecordReqPageVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Mapper
public interface PromotionCombinationRecordMapper extends BaseMapperX<PromotionCombinationRecordDO> {

    default PromotionCombinationRecordDO selectByUserIdAndOrderId(Long userId, Long orderId) {
        return selectOne(PromotionCombinationRecordDO::getUserId, userId, PromotionCombinationRecordDO::getOrderId, orderId);
    }

    default Map<Long, Integer> selectCombinationRecordCountMapByActivityIdAndStatusAndHeadId(Collection<Long> activityIds, Integer status, Long headId) {
        // SQL count 查询
        List<Map<String, Object>> result = selectMaps(new QueryWrapper<PromotionCombinationRecordDO>()
                .select("COUNT(DISTINCT(user_id)) AS recordCount, activity_id AS activityId")
                .in("activity_id", activityIds)
                .eq(status != null, "status", status)
                .eq(headId != null, "head_id", headId)
                .groupBy("activity_id"));
        if (CollUtil.isEmpty(result)) {
            return Collections.emptyMap();
        }
        // 转换数据
        return CollectionUtils.convertMap(result, record -> MapUtil.getLong(record, "activityId"), record -> MapUtil.getInt(record, "recordCount"));
    }

    default PageResult<PromotionCombinationRecordDO> selectPage(PromotionCombinationRecordReqPageVO pageVO) {
        LambdaQueryWrapperX<PromotionCombinationRecordDO> queryWrapper = new LambdaQueryWrapperX<PromotionCombinationRecordDO>()
                .eqIfPresent(PromotionCombinationRecordDO::getStatus, pageVO.getStatus())
                .betweenIfPresent(PromotionCombinationRecordDO::getCreateTime, pageVO.getCreateTime());
        // 如果 headId 非空，说明查询指定团的团长 + 团员的拼团记录
        if (pageVO.getHeadId() != null) {
            queryWrapper.eq(PromotionCombinationRecordDO::getId, pageVO.getHeadId()).or().eq(PromotionCombinationRecordDO::getHeadId, pageVO.getHeadId());
        }
        return selectPage(pageVO, queryWrapper);
    }

    /**
     * 查询用户拼团记录（去重），即查询会员表中的用户有多少人参与过拼团活动，每个人只统计一次
     *
     * @return 参加过拼团的用户人数
     */
    default Long selectUserCount() {
        return selectCount(new QueryWrapper<PromotionCombinationRecordDO>().select("DISTINCT (user_id)"));
    }

    /**
     * 获取拼团记录数量
     *
     * @param status       拼团状态，允许为空
     * @param virtualGroup 是否虚拟成团，允许为空
     * @param headId       团长 Id，允许空。目的 headId 设置为 {@link PromotionCombinationRecordDO#HEAD_ID_GROUP} 时，可以设置为空
     * @return 拼团记录数量
     */
    default Long selectCountByHeadAndStatusAndVirtualGroup(Integer status, Boolean virtualGroup, Long headId) {
        return selectCount(new LambdaQueryWrapperX<PromotionCombinationRecordDO>()
                .eqIfPresent(PromotionCombinationRecordDO::getStatus, status)
                .eqIfPresent(PromotionCombinationRecordDO::getVirtualGroup, virtualGroup)
                .eqIfPresent(PromotionCombinationRecordDO::getHeadId, headId));
    }

    /**
     * 查询拼团记录
     *
     * @param headId 团长 Id
     * @return 拼团记录
     */
    default PromotionCombinationRecordDO selectByHeadId(Long headId, Integer status) {
        return selectOne(new LambdaQueryWrapperX<PromotionCombinationRecordDO>()
                .eq(PromotionCombinationRecordDO::getId, headId)
                .eq(PromotionCombinationRecordDO::getStatus, status));
    }

    /**
     * 查询拼团记录
     *
     * @param userId     用户 Id
     * @param activityId 活动 Id
     * @return 拼团记录
     */
    default List<PromotionCombinationRecordDO> selectListByUserIdAndActivityId(Long userId, Long activityId) {
        return selectList(new LambdaQueryWrapperX<PromotionCombinationRecordDO>()
                .eq(PromotionCombinationRecordDO::getUserId, userId)
                .eq(PromotionCombinationRecordDO::getActivityId, activityId));
    }
}
