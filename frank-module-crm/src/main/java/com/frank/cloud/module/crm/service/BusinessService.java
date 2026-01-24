package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.BusinessDO;
import com.frank.cloud.module.crm.entity.vo.BusinessSaveReqVO;

import javax.validation.Valid;

public interface BusinessService {

    /**
     * 创建商机
     *
     * @param createReqVO 创建商机请求
     * @param userId      用户 Id
     * @return 商机 Id
     */
    Long createBusiness(@Valid BusinessSaveReqVO createReqVO, Long userId);

    /**
     * 更新商机
     *
     * @param updateReqVO 更新商机请求
     */
    void updateBusiness(@Valid BusinessSaveReqVO updateReqVO);

    /**
     * 获取商机详情
     *
     * @param id 商机 Id
     * @return 商机详情
     */
    BusinessDO getBusiness(Long id);
}
