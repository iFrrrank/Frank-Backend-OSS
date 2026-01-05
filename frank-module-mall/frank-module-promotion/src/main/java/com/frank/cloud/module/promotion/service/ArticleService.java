package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.ArticleDO;
import com.frank.cloud.module.promotion.entity.vo.ArticleCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.ArticlePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.ArticleUpdateReqVO;

import javax.validation.Valid;

public interface ArticleService {

    /**
     * 创建文章
     *
     * @param createReqVO 创建文章请求
     * @return 文章 Id
     */
    Long createArticle(@Valid ArticleCreateReqVO createReqVO);

    /**
     * 更新文章
     *
     * @param updateReqVO 更新文章请求
     */
    void updateArticle(@Valid ArticleUpdateReqVO updateReqVO);

    /**
     * 删除文章
     *
     * @param id 文章 Id
     */
    void deleteArticle(Long id);

    /**
     * 获取文章
     *
     * @param id 文章 Id
     * @return 文章
     */
    ArticleDO getArticle(Long id);

    /**
     * 获取文章分页列表
     *
     * @param pageVO 文章分页请求
     * @return 文章分页列表
     */
    PageResult<ArticleDO> getArticlePage(@Valid ArticlePageReqVO pageVO);

    /**
     * 获取指定分类的文章数量
     *
     * @param id 文章分类 Id
     * @return 文章数量
     */
    Long getArticleCountByCategoryId(Long id);
}
