package com.frank.cloud.module.promotion.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionArticleCategoryDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionArticleCategoryConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleCategoryCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleCategoryPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionArticleCategoryUpdateReqVO;
import com.frank.cloud.module.promotion.mapper.PromotionArticleCategoryMapper;
import com.frank.cloud.module.promotion.service.PromotionArticleCategoryService;
import com.frank.cloud.module.promotion.service.PromotionArticleService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ARTICLE_CATEGORY_DELETE_FAIL_HAVE_ARTICLES;
import static com.frank.cloud.module.constants.ErrorCodeConstants.ARTICLE_CATEGORY_NOT_EXISTS;

@Service
public class PromotionArticleCategoryServiceImpl implements PromotionArticleCategoryService {

    @Resource
    private PromotionArticleCategoryMapper articleCategoryMapper;

    @Resource
    @Lazy
    private PromotionArticleService articleService;

    /**
     * 创建文章分类
     *
     * @param createReqVO 创建文章分类请求
     * @return 文章分类 Id
     */
    @Override
    public Long createArticleCategory(PromotionArticleCategoryCreateReqVO createReqVO) {
        // 插入
        PromotionArticleCategoryDO category = PromotionArticleCategoryConvert.INSTANCE.convert(createReqVO);
        articleCategoryMapper.insert(category);
        // 返回
        return category.getId();
    }

    /**
     * 更新文章分类
     *
     * @param updateReqVO 更新文章分类请求
     */
    @Override
    public void updateArticleCategory(PromotionArticleCategoryUpdateReqVO updateReqVO) {
        // 校验存在
        validateArticleCategoryExists(updateReqVO.getId());
        // 更新
        PromotionArticleCategoryDO updateObj = PromotionArticleCategoryConvert.INSTANCE.convert(updateReqVO);
        articleCategoryMapper.updateById(updateObj);
    }

    /**
     * 删除文章分类
     *
     * @param id 文章分类 Id
     */
    @Override
    public void deleteArticleCategory(Long id) {
        // 校验存在
        validateArticleCategoryExists(id);
        // 校验是不是存在关联文章
        Long count = articleService.getArticleCountByCategoryId(id);
        if (count > 0) {
            throw exception(ARTICLE_CATEGORY_DELETE_FAIL_HAVE_ARTICLES);
        }

        // 删除
        articleCategoryMapper.deleteById(id);
    }

    /**
     * 获取文章分类
     *
     * @param id 文章分类 Id
     * @return 文章分类
     */
    @Override
    public PromotionArticleCategoryDO getArticleCategory(Long id) {
        return articleCategoryMapper.selectById(id);
    }

    /**
     * 获取指定状态的文章分类列表
     *
     * @param status 文章状态
     * @return 文章分类列表
     */
    @Override
    public List<PromotionArticleCategoryDO> getArticleCategoryListByStatus(Integer status) {
        return articleCategoryMapper.selectListByStatus(status);
    }

    /**
     * 获取文章分类分页列表
     *
     * @param pageVO 文章分类分页请求
     * @return 文章分类分页列表
     */
    @Override
    public PageResult<PromotionArticleCategoryDO> getArticleCategoryPage(PromotionArticleCategoryPageReqVO pageVO) {
        return articleCategoryMapper.selectPage(pageVO);
    }

    /**
     * 校验文章分类是否存在
     *
     * @param id 文章分类 Id
     */
    private void validateArticleCategoryExists(Long id) {
        if (articleCategoryMapper.selectById(id) == null) {
            throw exception(ARTICLE_CATEGORY_NOT_EXISTS);
        }
    }
}
