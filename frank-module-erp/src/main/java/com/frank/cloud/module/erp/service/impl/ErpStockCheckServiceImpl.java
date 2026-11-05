package com.frank.cloud.module.erp.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.number.MoneyUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.ErpAuditStatusEnum;
import com.frank.cloud.module.enums.ErpStockRecordBizTypeEnum;
import com.frank.cloud.module.erp.entity.ErpProductDO;
import com.frank.cloud.module.erp.entity.ErpStockCheckDO;
import com.frank.cloud.module.erp.entity.ErpStockCheckItemDO;
import com.frank.cloud.module.erp.entity.bo.ErpStockRecordCreateReqBO;
import com.frank.cloud.module.erp.entity.vo.ErpStockCheckPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpStockCheckSaveReqVO;
import com.frank.cloud.module.erp.mapper.ErpStockCheckItemMapper;
import com.frank.cloud.module.erp.mapper.ErpStockCheckMapper;
import com.frank.cloud.module.erp.redis.ErpNoRedisDAO;
import com.frank.cloud.module.erp.service.ErpProductService;
import com.frank.cloud.module.erp.service.ErpStockCheckService;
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
import static com.frank.cloud.module.constants.ErrorCodeConstants.STOCK_CHECK_APPROVE_FAIL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.STOCK_CHECK_DELETE_FAIL_APPROVE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.STOCK_CHECK_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.STOCK_CHECK_NO_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.STOCK_CHECK_PROCESS_FAIL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.STOCK_CHECK_UPDATE_FAIL_APPROVE;

@Service
public class ErpStockCheckServiceImpl implements ErpStockCheckService {

    @Resource
    private ErpStockCheckMapper stockCheckMapper;

    @Resource
    private ErpStockCheckItemMapper stockCheckItemMapper;

    @Resource
    private ErpNoRedisDAO noRedisDAO;

    @Resource
    private ErpProductService productService;

    @Resource
    private ErpWarehouseService warehouseService;

    @Resource
    private ErpStockRecordService stockRecordService;

    /**
     * 创建库存调拨单
     *
     * @param createReqVO 创建库存调拨单请求
     * @return 库存调拨单 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createStockCheck(ErpStockCheckSaveReqVO createReqVO) {
        // 1.1 校验盘点项的有效性
        List<ErpStockCheckItemDO> stockCheckItems = validateStockCheckItems(createReqVO.getItems());
        // 1.2 生成盘点单号，并校验唯一性
        String no = noRedisDAO.generate(ErpNoRedisDAO.STOCK_CHECK_NO_PREFIX);
        if (stockCheckMapper.selectByNo(no) != null) {
            throw exception(STOCK_CHECK_NO_EXISTS);
        }

        // 2.1 插入盘点单
        ErpStockCheckDO stockCheck = BeanUtils.toBean(createReqVO, ErpStockCheckDO.class, in -> in
                .setNo(no).setStatus(ErpAuditStatusEnum.PROCESS.getStatus())
                .setTotalCount(getSumValue(stockCheckItems, ErpStockCheckItemDO::getCount, BigDecimal::add))
                .setTotalPrice(getSumValue(stockCheckItems, ErpStockCheckItemDO::getTotalPrice, BigDecimal::add, BigDecimal.ZERO)));
        stockCheckMapper.insert(stockCheck);
        // 2.2 插入盘点单项
        stockCheckItems.forEach(o -> o.setCheckId(stockCheck.getId()));
        stockCheckItemMapper.insertBatch(stockCheckItems);
        return stockCheck.getId();
    }

    /**
     * 更新库存调拨单
     *
     * @param updateReqVO 更新库存调拨单请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStockCheck(ErpStockCheckSaveReqVO updateReqVO) {
        // 1.1 校验存在
        ErpStockCheckDO stockCheck = validateStockCheckExists(updateReqVO.getId());
        if (ErpAuditStatusEnum.APPROVE.getStatus().equals(stockCheck.getStatus())) {
            throw exception(STOCK_CHECK_UPDATE_FAIL_APPROVE, stockCheck.getNo());
        }
        // 1.2 校验盘点项的有效性
        List<ErpStockCheckItemDO> stockCheckItems = validateStockCheckItems(updateReqVO.getItems());

        // 2.1 更新盘点单
        ErpStockCheckDO updateObj = BeanUtils.toBean(updateReqVO, ErpStockCheckDO.class, in -> in
                .setTotalCount(getSumValue(stockCheckItems, ErpStockCheckItemDO::getCount, BigDecimal::add))
                .setTotalPrice(getSumValue(stockCheckItems, ErpStockCheckItemDO::getTotalPrice, BigDecimal::add)));
        stockCheckMapper.updateById(updateObj);
        // 2.2 更新盘点单项
        updateStockCheckItemList(updateReqVO.getId(), stockCheckItems);
    }

    /**
     * 更新库存调拨单状态
     *
     * @param id     库存调拨单 Id
     * @param status 库存调拨单状态
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStockCheckStatus(Long id, Integer status) {
        boolean approve = ErpAuditStatusEnum.APPROVE.getStatus().equals(status);
        // 1.1 校验存在
        ErpStockCheckDO stockCheck = validateStockCheckExists(id);
        // 1.2 校验状态
        if (stockCheck.getStatus().equals(status)) {
            throw exception(approve ? STOCK_CHECK_APPROVE_FAIL : STOCK_CHECK_PROCESS_FAIL);
        }

        // 2. 更新状态
        int updateCount = stockCheckMapper.updateByIdAndStatus(id, stockCheck.getStatus(), new ErpStockCheckDO().setStatus(status));
        if (updateCount == 0) {
            throw exception(approve ? STOCK_CHECK_APPROVE_FAIL : STOCK_CHECK_PROCESS_FAIL);
        }

        // 3. 变更库存
        List<ErpStockCheckItemDO> stockCheckItems = stockCheckItemMapper.selectListByCheckId(id);
        stockCheckItems.forEach(stockCheckItem -> {
            // 没有盈亏，不用出入库
            if (stockCheckItem.getCount().compareTo(BigDecimal.ZERO) == 0) {
                return;
            }
            BigDecimal count = approve ? stockCheckItem.getCount() : stockCheckItem.getCount().negate();
            Integer bizType;
            if (approve) {
                bizType = count.compareTo(BigDecimal.ZERO) > 0 ? ErpStockRecordBizTypeEnum.CHECK_MORE_IN.getType() : ErpStockRecordBizTypeEnum.CHECK_LESS_OUT.getType();
            } else {
                bizType = count.compareTo(BigDecimal.ZERO) > 0 ? ErpStockRecordBizTypeEnum.CHECK_MORE_IN_CANCEL.getType() : ErpStockRecordBizTypeEnum.CHECK_LESS_OUT_CANCEL.getType();
            }
            stockRecordService.createStockRecord(new ErpStockRecordCreateReqBO(stockCheckItem.getProductId(), stockCheckItem.getWarehouseId(),
                    count, bizType, stockCheckItem.getCheckId(), stockCheckItem.getId(), stockCheck.getNo()));
        });
    }

    /**
     * 删除库存调拨单
     *
     * @param ids 库存调拨单 Ids
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteStockCheck(List<Long> ids) {
        // 1. 校验不处于已审批
        List<ErpStockCheckDO> stockChecks = stockCheckMapper.selectByIds(ids);
        if (CollUtil.isEmpty(stockChecks)) {
            return;
        }
        stockChecks.forEach(stockCheck -> {
            if (ErpAuditStatusEnum.APPROVE.getStatus().equals(stockCheck.getStatus())) {
                throw exception(STOCK_CHECK_DELETE_FAIL_APPROVE, stockCheck.getNo());
            }
        });

        // 2. 遍历删除，并记录操作日志
        stockChecks.forEach(stockCheck -> {
            // 2.1 删除盘点单
            stockCheckMapper.deleteById(stockCheck.getId());
            // 2.2 删除盘点单项
            stockCheckItemMapper.deleteByCheckId(stockCheck.getId());
        });
    }

    /**
     * 获取库存调拨单
     *
     * @param id 库存调拨单 Id
     * @return 库存调拨单
     */
    @Override
    public ErpStockCheckDO getStockCheck(Long id) {
        return stockCheckMapper.selectById(id);
    }

    /**
     * 获取库存盘点单项列表
     *
     * @param id 盘点 Id
     * @return 库存盘点单项列表
     */
    @Override
    public List<ErpStockCheckItemDO> getStockCheckItemListByCheckId(Long id) {
        return stockCheckItemMapper.selectListByCheckId(id);
    }

    /**
     * 获取库存调拨单分页列表
     *
     * @param pageReqVO 库存调拨单分页请求
     * @return 库存调拨单分页列表
     */
    @Override
    public PageResult<ErpStockCheckDO> getStockCheckPage(ErpStockCheckPageReqVO pageReqVO) {
        return stockCheckMapper.selectPage(pageReqVO);
    }

    /**
     * 获取库存盘点单项 List
     *
     * @param checkIds 盘点 Ids
     * @return 库存盘点单项 List
     */
    @Override
    public List<ErpStockCheckItemDO> getStockCheckItemListByCheckIds(Collection<Long> checkIds) {
        if (CollUtil.isEmpty(checkIds)) {
            return Collections.emptyList();
        }
        return stockCheckItemMapper.selectListByCheckIds(checkIds);
    }

    /**
     * 校验盘点项的有效性
     *
     * @param list 盘点项列表
     * @return 有效的盘点项列表
     */
    private List<ErpStockCheckItemDO> validateStockCheckItems(List<ErpStockCheckSaveReqVO.Item> list) {
        // 1.1 校验产品存在
        List<ErpProductDO> productList = productService.validProductList(convertSet(list, ErpStockCheckSaveReqVO.Item::getProductId));
        Map<Long, ErpProductDO> productMap = convertMap(productList, ErpProductDO::getId);
        // 1.2 校验仓库存在
        warehouseService.validWarehouseList(convertSet(list, ErpStockCheckSaveReqVO.Item::getWarehouseId));
        // 2. 转化为 ErpStockCheckItemsDO 列表
        return convertList(list, o -> BeanUtils.toBean(o, ErpStockCheckItemDO.class, item -> item
                .setProductUnitId(productMap.get(item.getProductId()).getUnitId())
                .setTotalPrice(MoneyUtils.priceMultiply(item.getProductPrice(), item.getCount()))));
    }

    /**
     * 校验库存盘点单是否存在
     *
     * @param id 库存盘点单 Id
     * @return 库存盘点单
     */
    private ErpStockCheckDO validateStockCheckExists(Long id) {
        ErpStockCheckDO stockCheck = stockCheckMapper.selectById(id);
        if (stockCheck == null) {
            throw exception(STOCK_CHECK_NOT_EXISTS);
        }
        return stockCheck;
    }

    /**
     * 更新盘点单项
     *
     * @param id      盘点单 Id
     * @param newList 盘点单项列表
     */
    private void updateStockCheckItemList(Long id, List<ErpStockCheckItemDO> newList) {
        // 第一步，对比新老数据，获取添加、修改、删除的列表
        List<ErpStockCheckItemDO> oldList = stockCheckItemMapper.selectListByCheckId(id);
        // id 不同，就认为是不同的记录
        List<List<ErpStockCheckItemDO>> diffList = diffList(oldList, newList, (oldVal, newVal) -> oldVal.getId().equals(newVal.getId()));

        // 第二步，批量添加、修改、删除
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            diffList.get(0).forEach(o -> o.setCheckId(id));
            stockCheckItemMapper.insertBatch(diffList.get(0));
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            stockCheckItemMapper.updateBatch(diffList.get(1));
        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            stockCheckItemMapper.deleteByIds(convertList(diffList.get(2), ErpStockCheckItemDO::getId));
        }
    }
}
