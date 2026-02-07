package com.frank.cloud.module.erp.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.erp.entity.ErpStockDO;
import com.frank.cloud.module.erp.entity.ErpWarehouseDO;
import com.frank.cloud.module.erp.entity.vo.ErpProductRespVO;
import com.frank.cloud.module.erp.entity.vo.ErpStockPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpStockRespVO;
import com.frank.cloud.module.erp.service.ErpProductService;
import com.frank.cloud.module.erp.service.ErpStockService;
import com.frank.cloud.module.erp.service.ErpWarehouseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - ERP 产品库存")
@RestController
@RequestMapping("/erp/stock")
@Validated
public class ErpStockController {

    @Resource
    private ErpStockService stockService;

    @Resource
    private ErpProductService productService;

    @Resource
    private ErpWarehouseService warehouseService;

    /**
     * 获取产品库存
     * 方案一：传递 id
     * 方案二：传递 productId + warehouseId
     *
     * @param id          产品库存 Id
     * @param productId   产品 Id
     * @param warehouseId 仓库 Id
     * @return 产品库存
     */
    @GetMapping("/get")
    @Operation(summary = "获取产品库存")
    @Parameters({
            @Parameter(name = "id", description = "产品库存 Id", example = "1"),
            @Parameter(name = "productId", description = "产品 Id", example = "10"),
            @Parameter(name = "warehouseId", description = "仓库 Id", example = "2")
    })
    @PreAuthorize("@ss.hasPermission('erp:stock:query')")
    public CommonResult<ErpStockRespVO> getStock(@RequestParam(value = "id", required = false) Long id,
                                                 @RequestParam(value = "productId", required = false) Long productId,
                                                 @RequestParam(value = "warehouseId", required = false) Long warehouseId) {
        ErpStockDO stock = id != null ? stockService.getStock(id) : stockService.getStock(productId, warehouseId);
        return success(BeanUtils.toBean(stock, ErpStockRespVO.class));
    }

    /**
     * 获取产品库存数量
     *
     * @param productId 产品 Id
     * @return 产品库存数量
     */
    @GetMapping("/get-count")
    @Operation(summary = "获取产品库存数量")
    @Parameter(name = "productId", description = "产品 Id", example = "10")
    public CommonResult<BigDecimal> getStockCount(@RequestParam("productId") Long productId) {
        return success(stockService.getStockCount(productId));
    }

    /**
     * 获取产品库存分页列表
     *
     * @param pageReqVO 产品库存分页请求
     * @return 产品库存分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取产品库存分页列表")
    @PreAuthorize("@ss.hasPermission('erp:stock:query')")
    public CommonResult<PageResult<ErpStockRespVO>> getStockPage(@Valid ErpStockPageReqVO pageReqVO) {
        PageResult<ErpStockDO> pageResult = stockService.getStockPage(pageReqVO);
        return success(buildStockVOPageResult(pageResult));
    }

    /**
     * 导出产品库存 Excel
     *
     * @param pageReqVO 产品库存分页请求
     * @param response  导出产品库存响应
     * @throws IOException 导出产品库存异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出产品库存 Excel")
    @PreAuthorize("@ss.hasPermission('erp:stock:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStockExcel(@Valid ErpStockPageReqVO pageReqVO, HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpStockRespVO> list = buildStockVOPageResult(stockService.getStockPage(pageReqVO)).getList();
        // 导出 Excel
        ExcelUtils.write(response, "产品库存.xls", "数据", ErpStockRespVO.class, list);
    }

    /**
     * 构建产品库存分页列表
     *
     * @param pageResult 产品库存分页请求
     * @return 产品库存分页列表
     */
    private PageResult<ErpStockRespVO> buildStockVOPageResult(PageResult<ErpStockDO> pageResult) {
        if (CollUtil.isEmpty(pageResult.getList())) {
            return PageResult.empty(pageResult.getTotal());
        }
        Map<Long, ErpProductRespVO> productMap = productService.getProductVOMap(convertSet(pageResult.getList(), ErpStockDO::getProductId));
        Map<Long, ErpWarehouseDO> warehouseMap = warehouseService.getWarehouseMap(convertSet(pageResult.getList(), ErpStockDO::getWarehouseId));
        return BeanUtils.toBean(pageResult, ErpStockRespVO.class, stock -> {
            MapUtils.findAndThen(productMap, stock.getProductId(), product -> stock.setProductName(product.getName()).setCategoryName(product.getCategoryName()).setUnitName(product.getUnitName()));
            MapUtils.findAndThen(warehouseMap, stock.getWarehouseId(), warehouse -> stock.setWarehouseName(warehouse.getName()));
        });
    }
}
