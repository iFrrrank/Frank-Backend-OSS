package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.CombinationRecordDO;
import com.frank.cloud.module.promotion.entity.vo.CombinationRecordReqPageVO;

import javax.annotation.Nullable;
import javax.validation.Valid;
import java.util.Collection;
import java.util.Map;

public interface CombinationRecordService {

    /**
     * 【拼团活动】获取拼团记录数量 Map
     *
     * @param activityIds 活动记录 Ids
     * @param status      拼团状态，允许空
     * @param headId      团长 Id，允许空。目的 headId 设置为 {@link CombinationRecordDO#HEAD_ID_GROUP} 时，可以设置为空
     * @return 拼团记录数量 Map
     */
    Map<Long, Integer> getCombinationRecordCountMapByActivity(Collection<Long> activityIds, @Nullable Integer status, @Nullable Long headId);

    /**
     * 获取拼团记录分页列表
     *
     * @param pageVO 拼团记录分页请求
     * @return 拼团记录分页列表
     */
    PageResult<CombinationRecordDO> getCombinationRecordPage(@Valid CombinationRecordReqPageVO pageVO);
}
