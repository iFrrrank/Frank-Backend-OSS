package com.frank.cloud.module.promotion.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionBargainRecordDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainRecordPageReqVO;
import com.frank.cloud.module.promotion.mapper.PromotionBargainRecordMapper;
import com.frank.cloud.module.promotion.service.PromotionBargainRecordService;
import org.jetbrains.annotations.Nullable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Map;

@Service
public class PromotionBargainRecordServiceImpl implements PromotionBargainRecordService {

    @Resource
    private PromotionBargainRecordMapper bargainRecordMapper;

    /**
     * 获取砍价人数 Map
     *
     * @param activityIds 砍价活动 Id
     * @param status      砍价记录状态
     * @return 砍价人数 Map
     */
    @Override
    public Map<Long, Integer> getBargainRecordUserCountMap(Collection<Long> activityIds, @Nullable Integer status) {
        return bargainRecordMapper.selectUserCountByActivityIdsAndStatus(activityIds, status);
    }

    /**
     * 获取砍价记录分页列表
     *
     * @param pageVO 砍价记录分页请求
     * @return 砍价记录分页列表
     */
    @Override
    public PageResult<PromotionBargainRecordDO> getBargainRecordPage(PromotionBargainRecordPageReqVO pageVO) {
        return bargainRecordMapper.selectPage(pageVO);
    }
}
