package com.frank.cloud.module.promotion.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionCombinationRecordDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationRecordReqPageVO;
import com.frank.cloud.module.promotion.mapper.PromotionCombinationRecordMapper;
import com.frank.cloud.module.promotion.service.PromotionCombinationRecordService;
import org.jetbrains.annotations.Nullable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Map;

@Service
public class PromotionCombinationRecordServiceImpl implements PromotionCombinationRecordService {

    @Resource
    private PromotionCombinationRecordMapper combinationRecordMapper;

    /**
     * 【拼团活动】获取拼团记录数量 Map
     *
     * @param activityIds 活动记录 Ids
     * @param status      拼团状态，允许空
     * @param headId      团长 Id，允许空。目的 headId 设置为 {@link PromotionCombinationRecordDO#HEAD_ID_GROUP} 时，可以设置为空
     * @return 拼团记录数量 Map
     */
    @Override
    public Map<Long, Integer> getCombinationRecordCountMapByActivity(Collection<Long> activityIds, @Nullable Integer status, @Nullable Long headId) {
        return combinationRecordMapper.selectCombinationRecordCountMapByActivityIdAndStatusAndHeadId(activityIds, status, headId);
    }

    /**
     * 获取拼团记录分页列表
     *
     * @param pageVO 拼团记录分页请求
     * @return 拼团记录分页列表
     */
    @Override
    public PageResult<PromotionCombinationRecordDO> getCombinationRecordPage(PromotionCombinationRecordReqPageVO pageVO) {
        return combinationRecordMapper.selectPage(pageVO);
    }

    /**
     * 查询用户拼团记录（去重），即查询会员表中的用户有多少人参与过拼团活动，每个人只统计一次
     *
     * @return 参加过拼团的用户人数
     */
    @Override
    public Long getCombinationUserCount() {
        return combinationRecordMapper.selectUserCount();
    }

    /**
     * 获取拼团记录数量
     *
     * @param status       拼团状态，允许为空
     * @param virtualGroup 是否虚拟成团，允许为空
     * @param headId       团长 Id，允许空。目的 headId 设置为 {@link PromotionCombinationRecordDO#HEAD_ID_GROUP} 时，可以设置为空
     * @return 拼团记录数量
     */
    @Override
    public Long getCombinationRecordCount(@Nullable Integer status, @Nullable Boolean virtualGroup, Long headId) {
        return combinationRecordMapper.selectCountByHeadAndStatusAndVirtualGroup(status, virtualGroup, headId);
    }
}
