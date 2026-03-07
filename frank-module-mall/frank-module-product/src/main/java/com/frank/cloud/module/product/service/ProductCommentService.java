package com.frank.cloud.module.product.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.ProductCommentCreateReqDTO;
import com.frank.cloud.module.product.entity.ProductCommentDO;
import com.frank.cloud.module.product.entity.vo.ProductCommentCreateReqVO;
import com.frank.cloud.module.product.entity.vo.ProductCommentPageReqVO;
import com.frank.cloud.module.product.entity.vo.ProductCommentReplyReqVO;
import com.frank.cloud.module.product.entity.vo.ProductCommentUpdateVisibleReqVO;

import javax.validation.Valid;

public interface ProductCommentService {

    /**
     * 创建商品评论
     *
     * @param createReqVO 创建商品评论请求
     */
    void createComment(@Valid ProductCommentCreateReqVO createReqVO);

    /**
     * 【APP 端】创建商品评论
     *
     * @param createReqDTO 创建商品评论请求
     * @return 商品评论 Id
     */
    Long createComment(ProductCommentCreateReqDTO createReqDTO);

    /**
     * 获取商品评价分页列表
     *
     * @param pageVO 商品评价分页请求
     * @return 商品评价分页列表
     */
    PageResult<ProductCommentDO> getCommentPage(@Valid ProductCommentPageReqVO pageVO);

    /**
     * 显示 / 隐藏评论
     *
     * @param updateReqVO 更新商品评价可见性请求
     */
    void updateCommentVisible(@Valid ProductCommentUpdateVisibleReqVO updateReqVO);

    /**
     * 商家回复评论
     *
     * @param replyVO 评论回复请求
     * @param userId  登录商家 Id
     */
    void replyComment(@Valid ProductCommentReplyReqVO replyVO, Long userId);
}
