package com.frank.cloud.module.erp.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpStockDO;
import com.frank.cloud.module.erp.entity.vo.ErpStockPageReqVO;
import com.frank.cloud.module.erp.mapper.ErpStockMapper;
import com.frank.cloud.module.erp.service.ErpProductService;
import com.frank.cloud.module.erp.service.ErpStockService;
import com.frank.cloud.module.erp.service.ErpWarehouseService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.STOCK_COUNT_NEGATIVE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.STOCK_COUNT_NEGATIVE2;

@Service
public class ErpStockServiceImpl implements ErpStockService {

    /**
     * 允许库存为负数
     */
    private static final Boolean NEGATIVE_STOCK_COUNT_ENABLE = false;

    @Resource
    private ErpProductService productService;

    @Resource
    private ErpWarehouseService warehouseService;

    @Resource
    private ErpStockMapper stockMapper;

    /**
     * 增量更新产品库存数量
     *
     * @param productId   产品 Id
     * @param warehouseId 仓库 Id
     * @param count       增量数量：正数，表示增加；负数，表示减少
     * @return 更新后的库存
     */
    @Override
    public BigDecimal updateStockCountIncrement(Long productId, Long warehouseId, BigDecimal count) {
        // 1.1 查询当前库存
        ErpStockDO stock = stockMapper.selectByProductIdAndWarehouseId(productId, warehouseId);
        if (stock == null) {
            stock = new ErpStockDO().setProductId(productId).setWarehouseId(warehouseId).setCount(BigDecimal.ZERO);
            stockMapper.insert(stock);
        }
        // 1.2 校验库存是否充足
        if (!NEGATIVE_STOCK_COUNT_ENABLE && stock.getCount().add(count).compareTo(BigDecimal.ZERO) < 0) {
            throw exception(STOCK_COUNT_NEGATIVE, productService.getProduct(productId).getName(), warehouseService.getWarehouse(warehouseId).getName(), stock.getCount(), count);
        }

        // 2. 库存变更
        int updateCount = stockMapper.updateCountIncrement(stock.getId(), count, NEGATIVE_STOCK_COUNT_ENABLE);
        if (updateCount == 0) {
            // 此时不好去查询最新库存，所以直接抛出该提示，不提供具体库存数字
            throw exception(STOCK_COUNT_NEGATIVE2, productService.getProduct(productId).getName(), warehouseService.getWarehouse(warehouseId).getName());
        }

        // 3. 返回最新库存
        return stock.getCount().add(count);
    }

    /**
     * 通过产品和仓库获取产品库存
     *
     * @param productId   产品 Id
     * @param warehouseId 仓库 Id
     * @return 产品库存
     */
    @Override
    public ErpStockDO getStock(Long productId, Long warehouseId) {
        return stockMapper.selectByProductIdAndWarehouseId(productId, warehouseId);
    }

    /**
     * 获取产品库存
     *
     * @param id 产品库存 Id
     * @return 产品库存
     */
    @Override
    public ErpStockDO getStock(Long id) {
        return stockMapper.selectById(id);
    }

    /**
     * 获取产品库存分页列表
     *
     * @param pageReqVO 产品库存分页请求
     * @return 产品库存分页列表
     */
    @Override
    public PageResult<ErpStockDO> getStockPage(ErpStockPageReqVO pageReqVO) {
        return stockMapper.selectPage(pageReqVO);
    }

    /**
     * 获取产品库存数量
     * 如果不存在库存记录，则返回 0
     *
     * @param productId 产品 Id
     * @return 产品库存数量
     */
    @Override
    public BigDecimal getStockCount(Long productId) {
        BigDecimal count = stockMapper.selectSumByProductId(productId);
        return count != null ? count : BigDecimal.ZERO;
    }
}
