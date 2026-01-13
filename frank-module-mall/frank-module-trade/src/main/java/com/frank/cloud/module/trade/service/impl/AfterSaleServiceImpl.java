package com.frank.cloud.module.trade.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.trade.entity.AfterSaleDO;
import com.frank.cloud.module.trade.entity.vo.AfterSalePageReqVO;
import com.frank.cloud.module.trade.mapper.AfterSaleMapper;
import com.frank.cloud.module.trade.service.AfterSaleService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class AfterSaleServiceImpl implements AfterSaleService {

    @Resource
    private AfterSaleMapper tradeAfterSaleMapper;

    /**
     * 获取售后订单分页列表
     *
     * @param pageVO 售后订单分页请求
     * @return 售后订单分页列表
     */
    @Override
    public PageResult<AfterSaleDO> getAfterSalePage(AfterSalePageReqVO pageVO) {
        return tradeAfterSaleMapper.selectPage(pageVO);
    }

    /**
     * 获取售后单详情
     *
     * @param id 售后单 Id
     * @return 售后单详情
     */
    @Override
    public AfterSaleDO getAfterSale(Long id) {
        return tradeAfterSaleMapper.selectById(id);
    }
}
