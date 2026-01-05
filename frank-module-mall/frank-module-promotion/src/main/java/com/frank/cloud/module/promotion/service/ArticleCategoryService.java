package com.frank.cloud.module.promotion.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.ArticleCategoryDO;
import com.frank.cloud.module.promotion.entity.vo.ArticleCategoryCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.ArticleCategoryPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.ArticleCategoryUpdateReqVO;

import javax.validation.Valid;
import java.util.List;

public interface ArticleCategoryService {

    /**
     * 创建文章分类
     *
     * @param createReqVO 创建文章分类请求
     * @return 文章分类 Id
     */
    Long createArticleCategory(@Valid ArticleCategoryCreateReqVO createReqVO);

    /**
     * 更新文章分类
     *
     * @param updateReqVO 更新文章分类请求
     */
    void updateArticleCategory(@Valid ArticleCategoryUpdateReqVO updateReqVO);

    /**
     * 删除文章分类
     *
     * @param id 文章分类 Id
     */
    void deleteArticleCategory(Long id);

    /**
     * 获取文章分类
     *
     * @param id 文章分类 Id
     * @return 文章分类
     */
    ArticleCategoryDO getArticleCategory(Long id);

    /**
     * 获取指定状态的文章分类列表
     *
     * @param status 文章状态
     * @return 文章分类列表
     */
    List<ArticleCategoryDO> getArticleCategoryListByStatus(Integer status);

    /**
     * 获取文章分类分页列表
     *
     * @param pageVO 文章分类分页请求
     * @return 文章分类分页列表
     */
    PageResult<ArticleCategoryDO> getArticleCategoryPage(@Valid ArticleCategoryPageReqVO pageVO);
}
