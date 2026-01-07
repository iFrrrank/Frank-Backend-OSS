package com.frank.cloud.module.promotion.service;

import com.frank.cloud.module.promotion.entity.vo.DiscountActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiscountActivityUpdateReqVO;

import javax.validation.Valid;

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
}
