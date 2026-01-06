package com.frank.cloud.module.promotion.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.CombinationRecordDO;
import com.frank.cloud.module.promotion.entity.vo.CombinationRecordReqPageVO;
import com.frank.cloud.module.promotion.mapper.CombinationRecordMapper;
import com.frank.cloud.module.promotion.service.CombinationRecordService;
import org.jetbrains.annotations.Nullable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Map;

@Service
public class CombinationRecordServiceImpl implements CombinationRecordService {

    @Resource
    private CombinationRecordMapper combinationRecordMapper;

    /**
     * 【拼团活动】获取拼团记录数量 Map
     *
     * @param activityIds 活动记录 Ids
     * @param status      拼团状态，允许空
     * @param headId      团长 Id，允许空。目的 headId 设置为 {@link CombinationRecordDO#HEAD_ID_GROUP} 时，可以设置为空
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
    public PageResult<CombinationRecordDO> getCombinationRecordPage(CombinationRecordReqPageVO pageVO) {
        return combinationRecordMapper.selectPage(pageVO);
    }
}
