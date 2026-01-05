package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.BargainHelpDO;
import com.frank.cloud.module.promotion.entity.vo.BargainHelpPageReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public interface BargainHelpService {

    /**
     * 砍价活动的助力人数 Map
     *
     * @param activityIds 砍价活动 Id
     * @return 助力人数 Map
     */
    Map<Long, Integer> getBargainHelpUserCountMapByActivity(Collection<Long> activityIds);

    /**
     * 获取砍价助力分页列表
     *
     * @param pageVO 砍价助力分页请求
     * @return 砍价助力分页列表
     */
    PageResult<BargainHelpDO> getBargainHelpPage(@Valid BargainHelpPageReqVO pageVO);

    /**
     * 获得砍价记录助力人数 Map
     *
     * @param recordIds 砍价记录 Ids
     * @return 助力人数 Map
     */
    Map<Long, Integer> getBargainHelpUserCountMapByRecord(Set<Long> recordIds);
}
