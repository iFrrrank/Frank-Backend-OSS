package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.CombinationActivityDO;
import com.frank.cloud.module.promotion.entity.CombinationProductDO;
import com.frank.cloud.module.promotion.entity.vo.CombinationActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.CombinationActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.CombinationActivityUpdateReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface CombinationActivityService {

    /**
     * 创建拼团活动
     *
     * @param createReqVO 创建拼团活动请求
     * @return 拼团活动 Id
     */
    Long createCombinationActivity(@Valid CombinationActivityCreateReqVO createReqVO);

    /**
     * 更新拼团活动
     *
     * @param updateReqVO 更新拼团活动请求
     */
    void updateCombinationActivity(@Valid CombinationActivityUpdateReqVO updateReqVO);

    /**
     * 校验拼团活动是否存在
     *
     * @param id 拼团活动 Id
     * @return 拼团活动
     */
    CombinationActivityDO validateCombinationActivityExists(Long id);

    /**
     * 关闭拼团活动
     *
     * @param id 拼团活动 Id
     */
    void closeCombinationActivityById(Long id);

    /**
     * 删除拼团活动
     *
     * @param id 拼团活动 Id
     */
    void deleteCombinationActivity(Long id);

    /**
     * 获取拼团活动
     *
     * @param id 拼团活动 Id
     * @return 拼团活动
     */
    CombinationActivityDO getCombinationActivity(Long id);

    /**
     * 获取拼团活动商品列表
     *
     * @param activityIds 拼团活动 Ids
     * @return 拼团活动商品列表
     */
    List<CombinationProductDO> getCombinationProductListByActivityIds(Collection<Long> activityIds);

    /**
     * 获取拼团活动列表
     *
     * @param ids 拼团活动 Ids
     * @return 拼团活动列表
     */
    List<CombinationActivityDO> getCombinationActivityListByIds(Collection<Long> ids);

    /**
     * 获得拼团活动分页列表
     *
     * @param pageVO 拼团活动分页请求
     * @return 拼团活动分页列表
     */
    PageResult<CombinationActivityDO> getCombinationActivityPage(@Valid CombinationActivityPageReqVO pageVO);
}
