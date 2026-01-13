package com.frank.cloud.module.trade.service.impl;

import com.frank.cloud.module.trade.entity.AfterSaleLogDO;
import com.frank.cloud.module.trade.mapper.AfterSaleLogMapper;
import com.frank.cloud.module.trade.service.AfterSaleLogService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class AfterSaleLogServiceImpl implements AfterSaleLogService {

    @Resource
    private AfterSaleLogMapper afterSaleLogMapper;

    /**
     * 获取售后日志
     *
     * @param afterSaleId 售后日志 Id
     * @return 售后日志
     */
    @Override
    public List<AfterSaleLogDO> getAfterSaleLogList(Long afterSaleId) {
        return afterSaleLogMapper.selectListByAfterSaleId(afterSaleId);
    }
}
