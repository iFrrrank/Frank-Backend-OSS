package com.frank.cloud.module.product.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.product.entity.CategoryDO;
import com.frank.cloud.module.product.entity.vo.CategoryListReqVO;
import com.frank.cloud.module.product.entity.vo.CategoryRespVO;
import com.frank.cloud.module.product.entity.vo.CategorySaveReqVO;
import com.frank.cloud.module.product.service.CategoryService;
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

@Tag(name = "管理后台 - 商品分类")
@RestController
@RequestMapping("/product/category")
@Validated
public class CategoryController {

    @Resource
    private CategoryService categoryService;

    /**
     * 创建商品分类
     *
     * @param createReqVO 创建商品分类请求
     * @return 商品分类 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建商品分类")
    @PreAuthorize("@ss.hasPermission('product:category:create')")
    public CommonResult<Long> createCategory(@Valid @RequestBody CategorySaveReqVO createReqVO) {
        return success(categoryService.createCategory(createReqVO));
    }

    /**
     * 更新商品分类
     *
     * @param updateReqVO 更新商品分类请求
     * @return 更新商品分类是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新商品分类")
    @PreAuthorize("@ss.hasPermission('product:category:update')")
    public CommonResult<Boolean> updateCategory(@Valid @RequestBody CategorySaveReqVO updateReqVO) {
        categoryService.updateCategory(updateReqVO);
        return success(true);
    }

    /**
     * 删除商品分类
     *
     * @param id 商品分类 Id
     * @return 删除商品分类是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除商品分类")
    @Parameter(name = "id", description = "商品分类 Id", required = true)
    @PreAuthorize("@ss.hasPermission('product:category:delete')")
    public CommonResult<Boolean> deleteCategory(@RequestParam("id") Long id) {
        categoryService.deleteCategory(id);
        return success(true);
    }

    /**
     * 获取商品分类
     *
     * @param id 商品分类 Id
     * @return 商品分类
     */
    @GetMapping("/get")
    @Operation(summary = "获取商品分类")
    @Parameter(name = "id", description = "商品分类 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('product:category:query')")
    public CommonResult<CategoryRespVO> getCategory(@RequestParam("id") Long id) {
        CategoryDO category = categoryService.getCategory(id);
        return success(BeanUtils.toBean(category, CategoryRespVO.class));
    }

    /**
     * 获取商品分类列表
     *
     * @param listReqVO 商品分类列表请求
     * @return 商品分类列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取商品分类列表")
    @PreAuthorize("@ss.hasPermission('product:category:query')")
    public CommonResult<List<CategoryRespVO>> getCategoryList(@Valid CategoryListReqVO listReqVO) {
        List<CategoryDO> list = categoryService.getCategoryList(listReqVO);
        list.sort(Comparator.comparing(CategoryDO::getSort));
        return success(BeanUtils.toBean(list, CategoryRespVO.class));
    }
}
