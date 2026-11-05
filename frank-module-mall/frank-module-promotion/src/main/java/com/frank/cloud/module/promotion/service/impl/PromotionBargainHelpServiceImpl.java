package com.frank.cloud.module.promotion.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionBargainHelpDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainHelpPageReqVO;
import com.frank.cloud.module.promotion.mapper.PromotionBargainHelpMapper;
import com.frank.cloud.module.promotion.service.PromotionBargainHelpService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

@Service
public class PromotionBargainHelpServiceImpl implements PromotionBargainHelpService {

    @Resource
    private PromotionBargainHelpMapper bargainHelpMapper;

    /**
     * 砍价活动的助力人数 Map
     *
     * @param activityIds 砍价活动 Id
     * @return 助力人数 Map
     */
    @Override
    public Map<Long, Integer> getBargainHelpUserCountMapByActivity(Collection<Long> activityIds) {
        return bargainHelpMapper.selectUserCountMapByActivityId(activityIds);
    }

    /**
     * 获取砍价助力分页列表
     *
     * @param pageVO 砍价助力分页请求
     * @return 砍价助力分页列表
     */
    @Override
    public PageResult<PromotionBargainHelpDO> getBargainHelpPage(PromotionBargainHelpPageReqVO pageVO) {
        return bargainHelpMapper.selectPage(pageVO);
    }

    /**
     * 获取砍价记录助力人数 Map
     *
     * @param recordIds 砍价记录 Ids
     * @return 助力人数 Map
     */
    @Override
    public Map<Long, Integer> getBargainHelpUserCountMapByRecord(Set<Long> recordIds) {
        return bargainHelpMapper.selectUserCountMapByRecordId(recordIds);
    }
}
