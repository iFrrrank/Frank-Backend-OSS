package com.frank.cloud.module.product.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.CommentDO;
import com.frank.cloud.module.product.entity.vo.CommentCreateReqVO;
import com.frank.cloud.module.product.entity.vo.CommentPageReqVO;
import com.frank.cloud.module.product.entity.vo.CommentReplyReqVO;
import com.frank.cloud.module.product.entity.vo.CommentUpdateVisibleReqVO;

import javax.validation.Valid;

public interface CommentService {

    /**
     * 创建商品评论
     *
     * @param createReqVO 创建商品评论请求
     */
    void createComment(@Valid CommentCreateReqVO createReqVO);

    /**
     * 获取商品评价分页列表
     *
     * @param pageVO 商品评价分页请求
     * @return 商品评价分页列表
     */
    PageResult<CommentDO> getCommentPage(@Valid CommentPageReqVO pageVO);

    /**
     * 显示 / 隐藏评论
     *
     * @param updateReqVO 更新商品评价可见性请求
     */
    void updateCommentVisible(@Valid CommentUpdateVisibleReqVO updateReqVO);

    /**
     * 商家回复评论
     *
     * @param replyVO 评论回复请求
     * @param userId  登录商家 Id
     */
    void replyComment(@Valid CommentReplyReqVO replyVO, Long userId);
}
