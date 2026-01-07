package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.DiscountActivityDO;
import com.frank.cloud.module.promotion.entity.DiscountProductDO;
import com.frank.cloud.module.promotion.entity.vo.DiscountActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiscountActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiscountActivityUpdateReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface DiscountActivityService {

    /**
     * 创建限时折扣活动
     *
     * @param createReqVO 创建限时折扣活动请求
     * @return 限时折扣活动 Id
     */
    Long createDiscountActivity(@Valid DiscountActivityCreateReqVO createReqVO);

    /**
     * 更新限时折扣活动
     *
     * @param updateReqVO 更新限时折扣活动请求
     */
    void updateDiscountActivity(@Valid DiscountActivityUpdateReqVO updateReqVO);

    /**
     * 关闭限时折扣活动
     *
     * @param id 限时折扣活动 Id
     */
    void closeDiscountActivity(Long id);

    /**
     * 删除限时折扣活动
     *
     * @param id 限时折扣活动 Id
     */
    void deleteDiscountActivity(Long id);

    /**
     * 获取限时折扣活动
     *
     * @param id 限时折扣活动 Id
     * @return 限时折扣活动
     */
    DiscountActivityDO getDiscountActivity(Long id);

    /**
     * 通过限时折扣活动 Id 获取限时折扣商品列表
     *
     * @param id 限时折扣活动 Id
     * @return 限时折扣商品列表
     */
    List<DiscountProductDO> getDiscountProductsByActivityId(Long id);

    /**
     * 通过限时折扣活动 Ids 获取限时折扣商品列表
     *
     * @param activityIds 限时折扣活动 Ids
     * @return 限时折扣商品列表
     */
    List<DiscountProductDO> getDiscountProductsByActivityId(Collection<Long> activityIds);

    /**
     * 获取限时折扣活动分页列表
     *
     * @param pageVO 限时折扣活动分页请求
     * @return 限时折扣活动分页列表
     */
    PageResult<DiscountActivityDO> getDiscountActivityPage(@Valid DiscountActivityPageReqVO pageVO);
}
