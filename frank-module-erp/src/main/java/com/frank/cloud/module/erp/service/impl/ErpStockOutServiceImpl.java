package com.frank.cloud.module.erp.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.number.MoneyUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.ErpAuditStatusEnum;
import com.frank.cloud.module.enums.ErpStockRecordBizTypeEnum;
import com.frank.cloud.module.erp.entity.ErpProductDO;
import com.frank.cloud.module.erp.entity.ErpStockOutDO;
import com.frank.cloud.module.erp.entity.ErpStockOutItemDO;
import com.frank.cloud.module.erp.entity.bo.ErpStockRecordCreateReqBO;
import com.frank.cloud.module.erp.entity.vo.ErpStockOutPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpStockOutSaveReqVO;
import com.frank.cloud.module.erp.mapper.ErpStockOutItemMapper;
import com.frank.cloud.module.erp.mapper.ErpStockOutMapper;
import com.frank.cloud.module.erp.redis.ErpNoRedisDAO;
import com.frank.cloud.module.erp.service.ErpCustomerService;
import com.frank.cloud.module.erp.service.ErpProductService;
import com.frank.cloud.module.erp.service.ErpStockOutService;
import com.frank.cloud.module.erp.service.ErpStockRecordService;
import com.frank.cloud.module.erp.service.ErpWarehouseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.diffList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getSumValue;
import static com.frank.cloud.module.constants.ErrorCodeConstants.STOCK_OUT_APPROVE_FAIL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.STOCK_OUT_DELETE_FAIL_APPROVE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.STOCK_OUT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.STOCK_OUT_NO_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.STOCK_OUT_PROCESS_FAIL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.STOCK_OUT_UPDATE_FAIL_APPROVE;

@Service
public class ErpStockOutServiceImpl implements ErpStockOutService {

    @Resource
    private ErpStockOutMapper stockOutMapper;

    @Resource
    private ErpStockOutItemMapper stockOutItemMapper;

    @Resource
    private ErpNoRedisDAO noRedisDAO;

    @Resource
    private ErpProductService productService;

    @Resource
    private ErpWarehouseService warehouseService;

    @Resource
    private ErpCustomerService customerService;

    @Resource
    private ErpStockRecordService stockRecordService;

    /**
     * 创建其它出库单
     *
     * @param createReqVO 创建其它出库单请求
     * @return 出库单 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createStockOut(ErpStockOutSaveReqVO createReqVO) {
        // 1.1 校验出库项的有效性
        List<ErpStockOutItemDO> stockOutItems = validateStockOutItems(createReqVO.getItems());
        // 1.2 校验客户
        customerService.validateCustomer(createReqVO.getCustomerId());
        // 1.3 生成出库单号，并校验唯一性
        String no = noRedisDAO.generate(ErpNoRedisDAO.STOCK_OUT_NO_PREFIX);
        if (stockOutMapper.selectByNo(no) != null) {
            throw exception(STOCK_OUT_NO_EXISTS);
        }

        // 2.1 插入出库单
        ErpStockOutDO stockOut = BeanUtils.toBean(createReqVO, ErpStockOutDO.class, in -> in
                .setNo(no).setStatus(ErpAuditStatusEnum.PROCESS.getStatus())
                .setTotalCount(getSumValue(stockOutItems, ErpStockOutItemDO::getCount, BigDecimal::add))
                .setTotalPrice(getSumValue(stockOutItems, ErpStockOutItemDO::getTotalPrice, BigDecimal::add, BigDecimal.ZERO)));
        stockOutMapper.insert(stockOut);
        // 2.2 插入出库单项
        stockOutItems.forEach(o -> o.setOutId(stockOut.getId()));
        stockOutItemMapper.insertBatch(stockOutItems);
        return stockOut.getId();
    }

    /**
     * 更新其它出库单
     *
     * @param updateReqVO 更新其它出库单请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStockOut(ErpStockOutSaveReqVO updateReqVO) {
        // 1.1 校验存在
        ErpStockOutDO stockOut = validateStockOutExists(updateReqVO.getId());
        if (ErpAuditStatusEnum.APPROVE.getStatus().equals(stockOut.getStatus())) {
            throw exception(STOCK_OUT_UPDATE_FAIL_APPROVE, stockOut.getNo());
        }
        // 1.2 校验客户
        customerService.validateCustomer(updateReqVO.getCustomerId());
        // 1.3 校验出库项的有效性
        List<ErpStockOutItemDO> stockOutItems = validateStockOutItems(updateReqVO.getItems());

        // 2.1 更新出库单
        ErpStockOutDO updateObj = BeanUtils.toBean(updateReqVO, ErpStockOutDO.class, in -> in
                .setTotalCount(getSumValue(stockOutItems, ErpStockOutItemDO::getCount, BigDecimal::add))
                .setTotalPrice(getSumValue(stockOutItems, ErpStockOutItemDO::getTotalPrice, BigDecimal::add)));
        stockOutMapper.updateById(updateObj);
        // 2.2 更新出库单项
        updateStockOutItemList(updateReqVO.getId(), stockOutItems);
    }

    /**
     * 更新其它出库单状态
     *
     * @param id     出库单 Id
     * @param status 出库单状态
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStockOutStatus(Long id, Integer status) {
        boolean approve = ErpAuditStatusEnum.APPROVE.getStatus().equals(status);
        // 1.1 校验存在
        ErpStockOutDO stockOut = validateStockOutExists(id);
        // 1.2 校验状态
        if (stockOut.getStatus().equals(status)) {
            throw exception(approve ? STOCK_OUT_APPROVE_FAIL : STOCK_OUT_PROCESS_FAIL);
        }

        // 2. 更新状态
        int updateCount = stockOutMapper.updateByIdAndStatus(id, stockOut.getStatus(), new ErpStockOutDO().setStatus(status));
        if (updateCount == 0) {
            throw exception(approve ? STOCK_OUT_APPROVE_FAIL : STOCK_OUT_PROCESS_FAIL);
        }

        // 3. 变更库存
        List<ErpStockOutItemDO> stockOutItems = stockOutItemMapper.selectListByOutId(id);
        Integer bizType = approve ? ErpStockRecordBizTypeEnum.OTHER_OUT.getType() : ErpStockRecordBizTypeEnum.OTHER_OUT_CANCEL.getType();
        stockOutItems.forEach(stockOutItem -> {
            BigDecimal count = approve ? stockOutItem.getCount().negate() : stockOutItem.getCount();
            stockRecordService.createStockRecord(new ErpStockRecordCreateReqBO(stockOutItem.getProductId(), stockOutItem.getWarehouseId(),
                    count, bizType, stockOutItem.getOutId(), stockOutItem.getId(), stockOut.getNo()));
        });
    }

    /**
     * 删除其它出库单
     *
     * @param ids 其它出库单 Ids
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteStockOut(List<Long> ids) {
        // 1. 校验不处于已审批
        List<ErpStockOutDO> stockOuts = stockOutMapper.selectByIds(ids);
        if (CollUtil.isEmpty(stockOuts)) {
            return;
        }
        stockOuts.forEach(stockOut -> {
            if (ErpAuditStatusEnum.APPROVE.getStatus().equals(stockOut.getStatus())) {
                throw exception(STOCK_OUT_DELETE_FAIL_APPROVE, stockOut.getNo());
            }
        });

        // 2. 遍历删除，并记录操作日志
        stockOuts.forEach(stockOut -> {
            // 2.1 删除出库单
            stockOutMapper.deleteById(stockOut.getId());
            // 2.2 删除出库单项
            stockOutItemMapper.deleteByOutId(stockOut.getId());
        });
    }

    /**
     * 获取其它出库单
     *
     * @param id 出库单 Id
     * @return 出库单
     */
    @Override
    public ErpStockOutDO getStockOut(Long id) {
        return stockOutMapper.selectById(id);
    }

    /**
     * 获取其它出库单项列表
     *
     * @param id 出库单 Id
     * @return 其它出库单项列表
     */
    @Override
    public List<ErpStockOutItemDO> getStockOutItemListByOutId(Long id) {
        return stockOutItemMapper.selectListByOutId(id);
    }

    /**
     * 获取其它出库单分页列表
     *
     * @param pageReqVO 出库单分页请求
     * @return 出库单分页列表
     */
    @Override
    public PageResult<ErpStockOutDO> getStockOutPage(ErpStockOutPageReqVO pageReqVO) {
        return stockOutMapper.selectPage(pageReqVO);
    }

    /**
     * 获取其它出库单项 List
     *
     * @param outIds 出库单 Ids
     * @return 其它出库单项 List
     */
    @Override
    public List<ErpStockOutItemDO> getStockOutItemListByOutIds(Collection<Long> outIds) {
        if (CollUtil.isEmpty(outIds)) {
            return Collections.emptyList();
        }
        return stockOutItemMapper.selectListByOutIds(outIds);
    }

    /**
     * 校验出库项的有效性
     *
     * @param list 出库项列表
     * @return 有效的出库项列表
     */
    private List<ErpStockOutItemDO> validateStockOutItems(List<ErpStockOutSaveReqVO.Item> list) {
        // 1.1 校验产品存在
        List<ErpProductDO> productList = productService.validProductList(convertSet(list, ErpStockOutSaveReqVO.Item::getProductId));
        Map<Long, ErpProductDO> productMap = convertMap(productList, ErpProductDO::getId);
        // 1.2 校验仓库存在
        warehouseService.validWarehouseList(convertSet(list, ErpStockOutSaveReqVO.Item::getWarehouseId));
        // 2. 转化为 ErpStockOutItemDO 列表
        return convertList(list, o -> BeanUtils.toBean(o, ErpStockOutItemDO.class, item -> item
                .setProductUnitId(productMap.get(item.getProductId()).getUnitId())
                .setTotalPrice(MoneyUtils.priceMultiply(item.getProductPrice(), item.getCount()))));
    }

    /**
     * 校验出库单是否存在
     *
     * @param id 出库单 Id
     * @return 出库单
     */
    private ErpStockOutDO validateStockOutExists(Long id) {
        ErpStockOutDO stockOut = stockOutMapper.selectById(id);
        if (stockOut == null) {
            throw exception(STOCK_OUT_NOT_EXISTS);
        }
        return stockOut;
    }

    /**
     * 更新出库单项
     *
     * @param id      出库单 Id
     * @param newList 出库单项列表
     */
    private void updateStockOutItemList(Long id, List<ErpStockOutItemDO> newList) {
        // 第一步，对比新老数据，获得添加、修改、删除的列表
        List<ErpStockOutItemDO> oldList = stockOutItemMapper.selectListByOutId(id);
        // id 不同，就认为是不同的记录
        List<List<ErpStockOutItemDO>> diffList = diffList(oldList, newList, (oldVal, newVal) -> oldVal.getId().equals(newVal.getId()));

        // 第二步，批量添加、修改、删除
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            diffList.get(0).forEach(o -> o.setOutId(id));
            stockOutItemMapper.insertBatch(diffList.get(0));
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            stockOutItemMapper.updateBatch(diffList.get(1));
        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            stockOutItemMapper.deleteByIds(convertList(diffList.get(2), ErpStockOutItemDO::getId));
        }
    }
}
