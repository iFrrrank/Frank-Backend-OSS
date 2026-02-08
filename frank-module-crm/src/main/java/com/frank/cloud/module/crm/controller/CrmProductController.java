package com.frank.cloud.module.crm.controller;

import com.fhs.core.trans.anno.TransMethodResult;
import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.framework.translate.core.TranslateUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.crm.entity.CrmProductDO;
import com.frank.cloud.module.crm.entity.vo.CrmProductPageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmProductRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmProductSaveReqVO;
import com.frank.cloud.module.crm.service.CrmProductService;
import com.frank.cloud.module.enums.CrmProductStatusEnum;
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
import java.util.List;

import static com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Tag(name = "管理后台 - CRM 产品")
@RestController
@RequestMapping("/crm/product")
@Validated
public class CrmProductController {

    @Resource
    private CrmProductService productService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 创建产品
     *
     * @param createReqVO 创建产品请求
     * @return 产品 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建产品")
    @PreAuthorize("@ss.hasPermission('crm:product:create')")
    public CommonResult<Long> createProduct(@Valid @RequestBody CrmProductSaveReqVO createReqVO) {
        return success(productService.createProduct(createReqVO));
    }

    /**
     * 更新产品
     *
     * @param updateReqVO 更新产品请求
     * @return 更新产品是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新产品")
    @PreAuthorize("@ss.hasPermission('crm:product:update')")
    public CommonResult<Boolean> updateProduct(@Valid @RequestBody CrmProductSaveReqVO updateReqVO) {
        productService.updateProduct(updateReqVO);
        return success(true);
    }

    /**
     * 删除产品
     *
     * @param id 产品 Id
     * @return 删除产品是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除产品")
    @Parameter(name = "id", description = "产品 Id", required = true)
    @PreAuthorize("@ss.hasPermission('crm:product:delete')")
    public CommonResult<Boolean> deleteProduct(@RequestParam("id") Long id) {
        productService.deleteProduct(id);
        return success(true);
    }

    /**
     * 获取产品
     *
     * @param id 产品 Id
     * @return 产品
     */
    @GetMapping("/get")
    @Operation(summary = "获取产品")
    @Parameter(name = "id", description = "产品 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('crm:product:query')")
    @TransMethodResult
    public CommonResult<CrmProductRespVO> getProduct(@RequestParam("id") Long id) {
        CrmProductDO product = productService.getProduct(id);
        return success(BeanUtils.toBean(product, CrmProductRespVO.class));
    }

    /**
     * 获取产品精简列表
     *
     * @return 产品精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取产品精简列表", description = "只包含被开启的产品，主要用于前端的下拉选项")
    public CommonResult<List<CrmProductRespVO>> getProductSimpleList() {
        List<CrmProductDO> list = productService.getProductListByStatus(CrmProductStatusEnum.ENABLE.getStatus());
        return success(convertList(list, product -> new CrmProductRespVO().setId(product.getId()).setName(product.getName())
                .setUnit(product.getUnit()).setNo(product.getNo()).setPrice(product.getPrice())));
    }

    /**
     * 获取产品分页列表
     *
     * @param pageVO 产品分页请求
     * @return 产品分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取产品分页列表")
    @PreAuthorize("@ss.hasPermission('crm:product:query')")
    @TransMethodResult
    public CommonResult<PageResult<CrmProductRespVO>> getProductPage(@Valid CrmProductPageReqVO pageVO) {
        PageResult<CrmProductDO> pageResult = productService.getProductPage(pageVO);
        return success(BeanUtils.toBean(pageResult, CrmProductRespVO.class));
    }

    /**
     * 导出产品 Excel
     *
     * @param exportReqVO 导出产品请求
     * @param response    导出产品响应
     * @throws IOException 导出产品响应
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出产品 Excel")
    @PreAuthorize("@ss.hasPermission('crm:product:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductExcel(@Valid CrmProductPageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CrmProductDO> list = productService.getProductPage(exportReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "产品.xls", "数据", CrmProductRespVO.class, TranslateUtils.translate(BeanUtils.toBean(list, CrmProductRespVO.class)));
    }
}
