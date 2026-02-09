package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionBargainRecordDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainRecordPageReqVO;

import javax.annotation.Nullable;
import javax.validation.Valid;
import java.util.Collection;
import java.util.Map;

public interface PromotionBargainRecordService {

    /**
     * 获取砍价人数 Map
     *
     * @param activityIds 砍价活动 Id
     * @param status      砍价记录状态
     * @return 砍价人数 Map
     */
    Map<Long, Integer> getBargainRecordUserCountMap(Collection<Long> activityIds, @Nullable Integer status);

    /**
     * 获取砍价记录分页列表
     *
     * @param pageVO 砍价记录分页请求
     * @return 砍价记录分页列表
     */
    PageResult<PromotionBargainRecordDO> getBargainRecordPage(@Valid PromotionBargainRecordPageReqVO pageVO);
}
