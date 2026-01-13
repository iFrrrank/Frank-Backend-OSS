package com.frank.cloud.module.trade.service.impl;

import com.frank.cloud.module.trade.entity.AfterSaleLogDO;
import com.frank.cloud.module.trade.entity.bo.AfterSaleLogCreateReqBO;
import com.frank.cloud.module.trade.entity.convert.AfterSaleLogConvert;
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
     * 创建售后日志
     *
     * @param createReqBO 日志记录请求
     */
    @Override
    public void createAfterSaleLog(AfterSaleLogCreateReqBO createReqBO) {
        AfterSaleLogDO afterSaleLog = AfterSaleLogConvert.INSTANCE.convert(createReqBO);
        afterSaleLogMapper.insert(afterSaleLog);
    }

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
