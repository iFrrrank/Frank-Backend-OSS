package com.frank.cloud.module.trade.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.trade.entity.AfterSaleDO;
import com.frank.cloud.module.trade.entity.vo.AfterSaleDisagreeReqVO;
import com.frank.cloud.module.trade.entity.vo.AfterSalePageReqVO;

import javax.validation.Valid;

public interface AfterSaleService {

    /**
     * 获取售后订单分页列表
     *
     * @param pageVO 售后订单分页请求
     * @return 售后订单分页列表
     */
    PageResult<AfterSaleDO> getAfterSalePage(@Valid AfterSalePageReqVO pageVO);

    /**
     * 获取售后单详情
     *
     * @param id 售后单 Id
     * @return 售后单详情
     */
    AfterSaleDO getAfterSale(Long id);

    /**
     * 是否同意售后
     *
     * @param loginUserId 用户 Id
     * @param id          售后编号
     */
    void agreeAfterSale(Long loginUserId, Long id);

    /**
     * 是否拒绝售后
     *
     * @param loginUserId   用户 Id
     * @param disagreeReqVO 拒绝售后请求
     */
    void disagreeAfterSale(Long loginUserId, AfterSaleDisagreeReqVO disagreeReqVO);
}
