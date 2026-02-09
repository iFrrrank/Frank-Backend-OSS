package com.frank.cloud.module.product.controller;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.ProductBrandDO;
import com.frank.cloud.module.product.entity.convert.ProductBrandConvert;
import com.frank.cloud.module.product.entity.vo.ProductBrandCreateReqVO;
import com.frank.cloud.module.product.entity.vo.ProductBrandListReqVO;
import com.frank.cloud.module.product.entity.vo.ProductBrandPageReqVO;
import com.frank.cloud.module.product.entity.vo.ProductBrandRespVO;
import com.frank.cloud.module.product.entity.vo.ProductBrandSimpleRespVO;
import com.frank.cloud.module.product.entity.vo.ProductBrandUpdateReqVO;
import com.frank.cloud.module.product.service.ProductBrandService;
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
import javax.validation.Valid;
import java.util.Comparator;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 商品品牌")
@RestController
@RequestMapping("/product/brand")
@Validated
public class ProductBrandController {

    @Resource
    private ProductBrandService brandService;

    /**
     * 创建品牌
     *
     * @param createReqVO 创建品牌请求
     * @return 品牌 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建品牌")
    @PreAuthorize("@ss.hasPermission('product:brand:create')")
    public CommonResult<Long> createBrand(@Valid @RequestBody ProductBrandCreateReqVO createReqVO) {
        return success(brandService.createBrand(createReqVO));
    }

    /**
     * 更新品牌
     *
     * @param updateReqVO 更新品牌请求
     * @return 更新品牌是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新品牌")
    @PreAuthorize("@ss.hasPermission('product:brand:update')")
    public CommonResult<Boolean> updateBrand(@Valid @RequestBody ProductBrandUpdateReqVO updateReqVO) {
        brandService.updateBrand(updateReqVO);
        return success(true);
    }

    /**
     * 删除品牌
     *
     * @param id 品牌 Id
     * @return 删除品牌是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除品牌")
    @Parameter(name = "id", description = "品牌 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('product:brand:delete')")
    public CommonResult<Boolean> deleteBrand(@RequestParam("id") Long id) {
        brandService.deleteBrand(id);
        return success(true);
    }

    /**
     * 获取品牌
     *
     * @param id 品牌 Id
     * @return 品牌
     */
    @GetMapping("/get")
    @Operation(summary = "获取品牌")
    @Parameter(name = "id", description = "品牌 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('product:brand:query')")
    public CommonResult<ProductBrandRespVO> getBrand(@RequestParam("id") Long id) {
        ProductBrandDO brand = brandService.getBrand(id);
        return success(ProductBrandConvert.INSTANCE.convert(brand));
    }

    /**
     * 获取品牌精简信息列表
     *
     * @return 品牌精简信息列表
     */
    @GetMapping("/list-all-simple")
    @Operation(summary = "获取品牌精简信息列表", description = "主要用于前端的下拉选项")
    public CommonResult<List<ProductBrandSimpleRespVO>> getSimpleBrandList() {
        // 获取品牌列表，只要开启状态的
        List<ProductBrandDO> list = brandService.getSimpleBrandList(CommonStatusEnum.ENABLE.getStatus());
        // 排序后，返回给前端
        return success(ProductBrandConvert.INSTANCE.convertList1(list));
    }

    /**
     * 获取品牌分页列表
     *
     * @param pageVO 品牌分页请求
     * @return 品牌分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取品牌分页列表")
    @PreAuthorize("@ss.hasPermission('product:brand:query')")
    public CommonResult<PageResult<ProductBrandRespVO>> getBrandPage(@Valid ProductBrandPageReqVO pageVO) {
        PageResult<ProductBrandDO> pageResult = brandService.getBrandPage(pageVO);
        return success(ProductBrandConvert.INSTANCE.convertPage(pageResult));
    }

    /**
     * 获取品牌列表
     *
     * @param listVO 品牌列表请求
     * @return 品牌列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取品牌列表")
    @PreAuthorize("@ss.hasPermission('product:brand:query')")
    public CommonResult<List<ProductBrandRespVO>> getBrandList(@Valid ProductBrandListReqVO listVO) {
        List<ProductBrandDO> list = brandService.getBrandList(listVO);
        list.sort(Comparator.comparing(ProductBrandDO::getSort));
        return success(ProductBrandConvert.INSTANCE.convertList(list));
    }
}
