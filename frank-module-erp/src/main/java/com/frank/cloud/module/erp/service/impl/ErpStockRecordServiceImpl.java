package com.frank.cloud.module.erp.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.erp.entity.ErpStockRecordDO;
import com.frank.cloud.module.erp.entity.bo.ErpStockRecordCreateReqBO;
import com.frank.cloud.module.erp.entity.vo.ErpStockRecordPageReqVO;
import com.frank.cloud.module.erp.mapper.ErpStockRecordMapper;
import com.frank.cloud.module.erp.service.ErpStockRecordService;
import com.frank.cloud.module.erp.service.ErpStockService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;

@Service
public class ErpStockRecordServiceImpl implements ErpStockRecordService {

    @Resource
    private ErpStockRecordMapper stockRecordMapper;

    @Resource
    private ErpStockService stockService;

    /**
     * 创建库存明细
     *
     * @param createReqBO 创建库存明细请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createStockRecord(ErpStockRecordCreateReqBO createReqBO) {
        // 1. 更新库存
        BigDecimal totalCount = stockService.updateStockCountIncrement(createReqBO.getProductId(), createReqBO.getWarehouseId(), createReqBO.getCount());
        // 2. 创建库存明细
        ErpStockRecordDO stockRecord = BeanUtils.toBean(createReqBO, ErpStockRecordDO.class).setTotalCount(totalCount);
        stockRecordMapper.insert(stockRecord);
    }

    /**
     * 获取产品库存明细
     *
     * @param id 产品库存明细 Id
     * @return 产品库存明细
     */
    @Override
    public ErpStockRecordDO getStockRecord(Long id) {
        return stockRecordMapper.selectById(id);
    }

    /**
     * 获取产品库存明细分页列表
     *
     * @param pageReqVO 产品库存明细分页请求
     * @return 产品库存明细分页列表
     */
    @Override
    public PageResult<ErpStockRecordDO> getStockRecordPage(ErpStockRecordPageReqVO pageReqVO) {
        return stockRecordMapper.selectPage(pageReqVO);
    }
}
