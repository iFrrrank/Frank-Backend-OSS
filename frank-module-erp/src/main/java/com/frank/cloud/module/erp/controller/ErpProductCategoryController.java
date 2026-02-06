package com.frank.cloud.module.erp.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.erp.entity.ErpProductCategoryDO;
import com.frank.cloud.module.erp.entity.vo.ErpProductCategoryListReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpProductCategoryRespVO;
import com.frank.cloud.module.erp.entity.vo.ErpProductCategorySaveReqVO;
import com.frank.cloud.module.erp.service.ErpProductCategoryService;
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

@Tag(name = "管理后台 - ERP 产品分类")
@RestController
@RequestMapping("/erp/product-category")
@Validated
public class ErpProductCategoryController {

    @Resource
    private ErpProductCategoryService productCategoryService;

    /**
     * 创建产品分类
     *
     * @param createReqVO 创建产品分类请求
     * @return 产品分类 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建产品分类")
    @PreAuthorize("@ss.hasPermission('erp:product-category:create')")
    public CommonResult<Long> createProductCategory(@Valid @RequestBody ErpProductCategorySaveReqVO createReqVO) {
        return success(productCategoryService.createProductCategory(createReqVO));
    }

    /**
     * 更新产品分类
     *
     * @param updateReqVO 更新产品分类请求
     * @return 更新产品分类是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新产品分类")
    @PreAuthorize("@ss.hasPermission('erp:product-category:update')")
    public CommonResult<Boolean> updateProductCategory(@Valid @RequestBody ErpProductCategorySaveReqVO updateReqVO) {
        productCategoryService.updateProductCategory(updateReqVO);
        return success(true);
    }

    /**
     * 删除产品分类
     *
     * @param id 产品分类 Id
     * @return 删除产品分类是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除产品分类")
    @Parameter(name = "id", description = "产品分类 Id", required = true)
    @PreAuthorize("@ss.hasPermission('erp:product-category:delete')")
    public CommonResult<Boolean> deleteProductCategory(@RequestParam("id") Long id) {
        productCategoryService.deleteProductCategory(id);
        return success(true);
    }

    /**
     * 获取产品分类
     *
     * @param id 产品分类 Id
     * @return 产品分类
     */
    @GetMapping("/get")
    @Operation(summary = "获取产品分类")
    @Parameter(name = "id", description = "产品分类 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:product-category:query')")
    public CommonResult<ErpProductCategoryRespVO> getProductCategory(@RequestParam("id") Long id) {
        ErpProductCategoryDO category = productCategoryService.getProductCategory(id);
        return success(BeanUtils.toBean(category, ErpProductCategoryRespVO.class));
    }

    /**
     * 获取产品分类列表
     *
     * @param listReqVO 产品分类列表请求
     * @return 产品分类列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取产品分类列表")
    @PreAuthorize("@ss.hasPermission('erp:product-category:query')")
    public CommonResult<List<ErpProductCategoryRespVO>> getProductCategoryList(@Valid ErpProductCategoryListReqVO listReqVO) {
        List<ErpProductCategoryDO> list = productCategoryService.getProductCategoryList(listReqVO);
        return success(BeanUtils.toBean(list, ErpProductCategoryRespVO.class));
    }

    /**
     * 获取产品分类精简列表
     *
     * @return 产品分类精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取产品分类精简列表", description = "只包含被开启的分类，主要用于前端的下拉选项")
    public CommonResult<List<ErpProductCategoryRespVO>> getProductCategorySimpleList() {
        ErpProductCategoryListReqVO erpProductCategoryListReqVO = new ErpProductCategoryListReqVO();
        erpProductCategoryListReqVO.setStatus(CommonStatusEnum.ENABLE.getStatus());
        List<ErpProductCategoryDO> list = productCategoryService.getProductCategoryList(erpProductCategoryListReqVO);
        return success(convertList(list, category -> new ErpProductCategoryRespVO()
                .setId(category.getId()).setName(category.getName()).setParentId(category.getParentId())));
    }

    /**
     * 导出产品分类 Excel
     *
     * @param listReqVO 产品分类列表请求
     * @param response  导出产品分类响应
     * @throws IOException 导出产品分类异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出产品分类 Excel")
    @PreAuthorize("@ss.hasPermission('erp:product-category:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductCategoryExcel(@Valid ErpProductCategoryListReqVO listReqVO, HttpServletResponse response) throws IOException {
        List<ErpProductCategoryDO> list = productCategoryService.getProductCategoryList(listReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "产品分类.xls", "数据", ErpProductCategoryRespVO.class,
                BeanUtils.toBean(list, ErpProductCategoryRespVO.class));
    }
}
