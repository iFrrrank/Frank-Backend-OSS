package com.frank.cloud.module.promotion.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.ArticleDO;
import com.frank.cloud.module.promotion.entity.convert.ArticleConvert;
import com.frank.cloud.module.promotion.entity.vo.ArticleCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.ArticlePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.ArticleRespVO;
import com.frank.cloud.module.promotion.entity.vo.ArticleUpdateReqVO;
import com.frank.cloud.module.promotion.service.ArticleService;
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

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 文章")
@RestController
@RequestMapping("/promotion/article")
@Validated
public class ArticleController {

    @Resource
    private ArticleService articleService;

    /**
     * 创建文章
     *
     * @param createReqVO 创建文章请求
     * @return 文章 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建文章")
    @PreAuthorize("@ss.hasPermission('promotion:article:create')")
    public CommonResult<Long> createArticle(@Valid @RequestBody ArticleCreateReqVO createReqVO) {
        return success(articleService.createArticle(createReqVO));
    }

    /**
     * 更新文章
     *
     * @param updateReqVO 更新文章请求
     * @return 更新文章是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新文章")
    @PreAuthorize("@ss.hasPermission('promotion:article:update')")
    public CommonResult<Boolean> updateArticle(@Valid @RequestBody ArticleUpdateReqVO updateReqVO) {
        articleService.updateArticle(updateReqVO);
        return success(true);
    }

    /**
     * 删除文章
     *
     * @param id 文章 Id
     * @return 删除文章是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除文章")
    @Parameter(name = "id", description = "文章 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:article:delete')")
    public CommonResult<Boolean> deleteArticle(@RequestParam("id") Long id) {
        articleService.deleteArticle(id);
        return success(true);
    }

    /**
     * 获取文章
     *
     * @param id 文章 Id
     * @return 文章
     */
    @GetMapping("/get")
    @Operation(summary = "获取文章")
    @Parameter(name = "id", description = "文章 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('promotion:article:query')")
    public CommonResult<ArticleRespVO> getArticle(@RequestParam("id") Long id) {
        ArticleDO article = articleService.getArticle(id);
        return success(ArticleConvert.INSTANCE.convert(article));
    }

    /**
     * 获取文章分页列表
     *
     * @param pageVO 文章分页请求
     * @return 文章分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取文章分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:article:query')")
    public CommonResult<PageResult<ArticleRespVO>> getArticlePage(@Valid ArticlePageReqVO pageVO) {
        PageResult<ArticleDO> pageResult = articleService.getArticlePage(pageVO);
        return success(ArticleConvert.INSTANCE.convertPage(pageResult));
    }
}
