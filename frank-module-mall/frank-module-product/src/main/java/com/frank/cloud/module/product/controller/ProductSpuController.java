package com.frank.cloud.module.product.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.enums.SpuStatusEnum;
import com.frank.cloud.module.product.entity.ProductSkuDO;
import com.frank.cloud.module.product.entity.ProductSpuDO;
import com.frank.cloud.module.product.entity.convert.ProductSpuConvert;
import com.frank.cloud.module.product.entity.vo.ProductSpuPageReqVO;
import com.frank.cloud.module.product.entity.vo.ProductSpuRespVO;
import com.frank.cloud.module.product.entity.vo.ProductSpuSaveReqVO;
import com.frank.cloud.module.product.entity.vo.ProductSpuSimpleRespVO;
import com.frank.cloud.module.product.entity.vo.ProductSpuUpdateStatusReqVO;
import com.frank.cloud.module.product.service.ProductSkuService;
import com.frank.cloud.module.product.service.ProductSpuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.pojo.PageParam.PAGE_SIZE_NONE;

@Tag(name = "管理后台 - 商品 SPU")
@RestController
@RequestMapping("/product/spu")
@Validated
public class ProductSpuController {

    @Resource
    private ProductSpuService spuService;

    @Resource
    private ProductSkuService skuService;

    /**
     * 创建商品 SPU
     *
     * @param createReqVO 创建商品 SPU 请求
     * @return SPU Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建商品 SPU")
    @PreAuthorize("@ss.hasPermission('product:spu:create')")
    public CommonResult<Long> createProductSpu(@Valid @RequestBody ProductSpuSaveReqVO createReqVO) {
        return success(spuService.createSpu(createReqVO));
    }

    /**
     * 更新商品 SPU
     *
     * @param updateReqVO 更新商品 SPU 请求
     * @return 更新商品 SPU 是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新商品 SPU")
    @PreAuthorize("@ss.hasPermission('product:spu:update')")
    public CommonResult<Boolean> updateSpu(@Valid @RequestBody ProductSpuSaveReqVO updateReqVO) {
        spuService.updateSpu(updateReqVO);
        return success(true);
    }

    /**
     * 更新商品 SPU Status
     *
     * @param updateReqVO 更新商品 SPU Status 请求
     * @return 更新商品 SPU Status 是否成功
     */
    @PutMapping("/update-status")
    @Operation(summary = "更新商品 SPU Status")
    @PreAuthorize("@ss.hasPermission('product:spu:update')")
    public CommonResult<Boolean> updateStatus(@Valid @RequestBody ProductSpuUpdateStatusReqVO updateReqVO) {
        spuService.updateSpuStatus(updateReqVO);
        return success(true);
    }

    /**
     * 删除商品 SPU
     *
     * @param id 商品 SPU Id
     * @return 删除商品 SPU 是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除商品 SPU")
    @Parameter(name = "id", description = "商品 SPU Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('product:spu:delete')")
    public CommonResult<Boolean> deleteSpu(@RequestParam("id") Long id) {
        spuService.deleteSpu(id);
        return success(true);
    }

    /**
     * 获取商品 SPU 详情
     *
     * @param id 商品 SPU Id
     * @return 商品 SPU 详情
     */
    @GetMapping("/get-detail")
    @Operation(summary = "获取商品 SPU 详情")
    @Parameter(name = "id", description = "商品 SPU Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('product:spu:query')")
    public CommonResult<ProductSpuRespVO> getSpuDetail(@RequestParam("id") Long id) {
        // 获取商品 SPU
        ProductSpuDO spu = spuService.getSpu(id);
        if (spu == null) {
            return success(null);
        }
        // 查询商品 SKU
        List<ProductSkuDO> skus = skuService.getSkuListBySpuId(spu.getId());
        return success(ProductSpuConvert.INSTANCE.convert(spu, skus));
    }

    /**
     * 获取商品 SPU 精简列表
     *
     * @return 商品 SPU 精简列表
     */
    @GetMapping("/list-all-simple")
    @Operation(summary = "获取商品 SPU 精简列表")
    @PreAuthorize("@ss.hasPermission('product:spu:query')")
    public CommonResult<List<ProductSpuSimpleRespVO>> getSpuSimpleList() {
        List<ProductSpuDO> list = spuService.getSpuListByStatus(SpuStatusEnum.ENABLE.getStatus());
        // 降序排序后，返回给前端
        list.sort(Comparator.comparing(ProductSpuDO::getSort).reversed());
        return success(BeanUtils.toBean(list, ProductSpuSimpleRespVO.class));
    }

    /**
     * 获取商品 SPU 详情列表
     *
     * @param spuIds 商品 SPU Ids
     * @return 商品 SPU 详情列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取商品 SPU 详情列表")
    @Parameter(name = "spuIds", description = "商品 SPU Ids", required = true, example = "[1,2,3]")
    @PreAuthorize("@ss.hasPermission('product:spu:query')")
    public CommonResult<List<ProductSpuRespVO>> getSpuList(@RequestParam("spuIds") Collection<Long> spuIds) {
        return success(ProductSpuConvert.INSTANCE.convertForSpuDetailRespListVO(spuService.getSpuList(spuIds), skuService.getSkuListBySpuId(spuIds)));
    }

    /**
     * 获取商品 SPU 分页列表
     *
     * @param pageVO 商品 SPU 分页请求
     * @return 商品 SPU 分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取商品 SPU 分页列表")
    @PreAuthorize("@ss.hasPermission('product:spu:query')")
    public CommonResult<PageResult<ProductSpuRespVO>> getSpuPage(@Valid ProductSpuPageReqVO pageVO) {
        PageResult<ProductSpuDO> pageResult = spuService.getSpuPage(pageVO);
        return success(BeanUtils.toBean(pageResult, ProductSpuRespVO.class));
    }

    /**
     * 获取商品 SPU 分页 tab count
     *
     * @return 商品 SPU 分页 tab count
     */
    @GetMapping("/get-count")
    @Operation(summary = "获取商品 SPU 分页 tab count")
    @PreAuthorize("@ss.hasPermission('product:spu:query')")
    public CommonResult<Map<Integer, Long>> getSpuCount() {
        return success(spuService.getTabsCount());
    }

    /**
     * 导出商品 SPU 列表
     *
     * @param reqVO    导出商品 SPU 列表请求
     * @param response HttpServletResponse
     * @throws IOException 导出商品 SPU 列表异常 IOException
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出商品 SPU 列表")
    @PreAuthorize("@ss.hasPermission('product:spu:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSpuList(@Validated ProductSpuPageReqVO reqVO, HttpServletResponse response) throws IOException {
        reqVO.setPageSize(PAGE_SIZE_NONE);
        List<ProductSpuDO> list = spuService.getSpuPage(reqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "商品列表.xls", "数据", ProductSpuRespVO.class, BeanUtils.toBean(list, ProductSpuRespVO.class));
    }
}
