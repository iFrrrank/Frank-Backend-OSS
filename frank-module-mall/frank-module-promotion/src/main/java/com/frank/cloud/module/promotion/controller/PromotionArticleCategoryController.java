package com.frank.cloud.module.promotion.controller;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionArticleCategoryDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionArticleCategoryConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleCategoryCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleCategoryPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleCategoryRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleCategorySimpleRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleCategoryUpdateReqVO;
import com.frank.cloud.module.promotion.service.PromotionArticleCategoryService;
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

@Tag(name = "管理后台 - 文章分类")
@RestController
@RequestMapping("/promotion/article-category")
@Validated
public class PromotionArticleCategoryController {

    @Resource
    private PromotionArticleCategoryService articleCategoryService;

    /**
     * 创建文章分类
     *
     * @param createReqVO 创建文章分类请求
     * @return 文章分类 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建文章分类")
    @PreAuthorize("@ss.hasPermission('promotion:article-category:create')")
    public CommonResult<Long> createArticleCategory(@Valid @RequestBody PromotionArticleCategoryCreateReqVO createReqVO) {
        return success(articleCategoryService.createArticleCategory(createReqVO));
    }

    /**
     * 更新文章分类
     *
     * @param updateReqVO 更新文章分类请求
     * @return 更新文章分类是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新文章分类")
    @PreAuthorize("@ss.hasPermission('promotion:article-category:update')")
    public CommonResult<Boolean> updateArticleCategory(@Valid @RequestBody PromotionArticleCategoryUpdateReqVO updateReqVO) {
        articleCategoryService.updateArticleCategory(updateReqVO);
        return success(true);
    }

    /**
     * 删除文章分类
     *
     * @param id 文章分类 Id
     * @return 删除文章分类是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除文章分类")
    @Parameter(name = "id", description = "文章分类 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:article-category:delete')")
    public CommonResult<Boolean> deleteArticleCategory(@RequestParam("id") Long id) {
        articleCategoryService.deleteArticleCategory(id);
        return success(true);
    }

    /**
     * 获取文章分类
     *
     * @param id 文章分类 Id
     * @return 文章分类
     */
    @GetMapping("/get")
    @Operation(summary = "获取文章分类")
    @Parameter(name = "id", description = "文章分类 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('promotion:article-category:query')")
    public CommonResult<PromotionArticleCategoryRespVO> getArticleCategory(@RequestParam("id") Long id) {
        PromotionArticleCategoryDO category = articleCategoryService.getArticleCategory(id);
        return success(PromotionArticleCategoryConvert.INSTANCE.convert(category));
    }

    /**
     * 获取文章分类精简列表
     *
     * @return 文章分类精简列表
     */
    @GetMapping("/list-all-simple")
    @Operation(summary = "获取文章分类精简列表", description = "只包含被开启的文章分类，主要用于前端的下拉选项")
    public CommonResult<List<PromotionArticleCategorySimpleRespVO>> getSimpleDeptList() {
        // 获得分类列表，只要开启状态的
        List<PromotionArticleCategoryDO> list = articleCategoryService.getArticleCategoryListByStatus(CommonStatusEnum.ENABLE.getStatus());
        // 降序排序后，返回给前端
        list.sort(Comparator.comparing(PromotionArticleCategoryDO::getSort).reversed());
        return success(PromotionArticleCategoryConvert.INSTANCE.convertList(list));
    }

    /**
     * 获取文章分类分页列表
     *
     * @param pageVO 文章分类分页请求
     * @return 文章分类分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取文章分类分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:article-category:query')")
    public CommonResult<PageResult<PromotionArticleCategoryRespVO>> getArticleCategoryPage(@Valid PromotionArticleCategoryPageReqVO pageVO) {
        PageResult<PromotionArticleCategoryDO> pageResult = articleCategoryService.getArticleCategoryPage(pageVO);
        return success(PromotionArticleCategoryConvert.INSTANCE.convertPage(pageResult));
    }
}
