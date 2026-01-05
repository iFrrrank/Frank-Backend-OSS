package com.frank.cloud.module.promotion.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.ArticleCategoryDO;
import com.frank.cloud.module.promotion.entity.ArticleDO;
import com.frank.cloud.module.promotion.entity.convert.ArticleConvert;
import com.frank.cloud.module.promotion.entity.vo.ArticleCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.ArticlePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.ArticleUpdateReqVO;
import com.frank.cloud.module.promotion.mapper.ArticleMapper;
import com.frank.cloud.module.promotion.service.ArticleCategoryService;
import com.frank.cloud.module.promotion.service.ArticleService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ARTICLE_CATEGORY_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ARTICLE_NOT_EXISTS;

@Service
public class ArticleServiceImpl implements ArticleService {

    @Resource
    private ArticleMapper articleMapper;

    @Resource
    private ArticleCategoryService articleCategoryService;

    /**
     * 创建文章
     *
     * @param createReqVO 创建文章请求
     * @return 文章 Id
     */
    @Override
    public Long createArticle(ArticleCreateReqVO createReqVO) {
        // 校验分类存在
        validateArticleCategoryExists(createReqVO.getCategoryId());

        // 插入
        ArticleDO article = ArticleConvert.INSTANCE.convert(createReqVO);
        article.setBrowseCount(0); // 初始浏览量
        articleMapper.insert(article);
        // 返回
        return article.getId();
    }

    /**
     * 更新文章
     *
     * @param updateReqVO 更新文章请求
     */
    @Override
    public void updateArticle(ArticleUpdateReqVO updateReqVO) {
        // 校验存在
        validateArticleExists(updateReqVO.getId());
        // 校验分类存在
        validateArticleCategoryExists(updateReqVO.getCategoryId());

        // 更新
        ArticleDO updateObj = ArticleConvert.INSTANCE.convert(updateReqVO);
        articleMapper.updateById(updateObj);
    }

    /**
     * 删除文章
     *
     * @param id 文章 Id
     */
    @Override
    public void deleteArticle(Long id) {
        // 校验存在
        validateArticleExists(id);
        // 删除
        articleMapper.deleteById(id);
    }

    /**
     * 获取文章
     *
     * @param id 文章 Id
     * @return 文章
     */
    @Override
    public ArticleDO getArticle(Long id) {
        return articleMapper.selectById(id);
    }

    /**
     * 获取文章分页列表
     *
     * @param pageVO 文章分页请求
     * @return 文章分页列表
     */
    @Override
    public PageResult<ArticleDO> getArticlePage(ArticlePageReqVO pageVO) {
        return articleMapper.selectPage(pageVO);
    }

    /**
     * 获取指定分类的文章数量
     *
     * @param id 文章分类 Id
     * @return 文章数量
     */
    @Override
    public Long getArticleCountByCategoryId(Long id) {
        return articleMapper.selectCount(ArticleDO::getCategoryId, id);
    }

    /**
     * 校验文章分类是否存在
     *
     * @param categoryId 文章分类 Id
     */
    private void validateArticleCategoryExists(Long categoryId) {
        ArticleCategoryDO articleCategory = articleCategoryService.getArticleCategory(categoryId);
        if (articleCategory == null) {
            throw exception(ARTICLE_CATEGORY_NOT_EXISTS);
        }
    }

    /**
     * 校验文章是否存在
     *
     * @param id 文章 Id
     */
    private void validateArticleExists(Long id) {
        if (articleMapper.selectById(id) == null) {
            throw exception(ARTICLE_NOT_EXISTS);
        }
    }
}
