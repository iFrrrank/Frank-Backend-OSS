package com.frank.cloud.module.product.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.CommentDO;
import com.frank.cloud.module.product.entity.SkuDO;
import com.frank.cloud.module.product.entity.SpuDO;
import com.frank.cloud.module.product.entity.convert.CommentConvert;
import com.frank.cloud.module.product.entity.vo.CommentCreateReqVO;
import com.frank.cloud.module.product.entity.vo.CommentPageReqVO;
import com.frank.cloud.module.product.entity.vo.CommentReplyReqVO;
import com.frank.cloud.module.product.entity.vo.CommentUpdateVisibleReqVO;
import com.frank.cloud.module.product.mapper.CommentMapper;
import com.frank.cloud.module.product.service.CommentService;
import com.frank.cloud.module.product.service.SkuService;
import com.frank.cloud.module.product.service.SpuService;
import org.hibernate.validator.internal.util.stereotypes.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMMENT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SKU_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SPU_NOT_EXISTS;

@Service
public class CommentServiceImpl implements CommentService {

    @Resource
    private CommentMapper commentMapper;

    @Resource
    private SpuService spuService;

    @Resource
    @Lazy
    private SkuService skuService;

    /**
     * 创建商品评论
     *
     * @param createReqVO 创建商品评论请求
     */
    @Override
    public void createComment(CommentCreateReqVO createReqVO) {
        // 校验 SKU
        SkuDO sku = validateSku(createReqVO.getSkuId());
        // 校验 SPU
        SpuDO spu = validateSpu(sku.getSpuId());

        // 创建评论
        CommentDO comment = CommentConvert.INSTANCE.convert(createReqVO, spu, sku);
        commentMapper.insert(comment);
    }

    /**
     * 获取商品评价分页列表
     *
     * @param pageVO 商品评价分页请求
     * @return 商品评价分页列表
     */
    @Override
    public PageResult<CommentDO> getCommentPage(CommentPageReqVO pageVO) {
        return commentMapper.selectPage(pageVO);
    }

    /**
     * 显示 / 隐藏评论
     *
     * @param updateReqVO 更新商品评价可见性请求
     */
    @Override
    public void updateCommentVisible(CommentUpdateVisibleReqVO updateReqVO) {
        // 校验评论是否存在
        validateCommentExists(updateReqVO.getId());

        // 更新可见状态
        commentMapper.updateById(new CommentDO().setId(updateReqVO.getId()).setVisible(updateReqVO.getVisible()));
    }

    /**
     * 商家回复评论
     *
     * @param replyVO 评论回复请求
     * @param userId  登录商家 Id
     */
    @Override
    public void replyComment(CommentReplyReqVO replyVO, Long userId) {
        // 校验评论是否存在
        validateCommentExists(replyVO.getId());
        // 回复评论
        commentMapper.updateById(new CommentDO().setId(replyVO.getId())
                .setReplyTime(LocalDateTime.now()).setReplyUserId(userId)
                .setReplyStatus(Boolean.TRUE).setReplyContent(replyVO.getReplyContent()));
    }

    /**
     * 校验 SKU
     *
     * @param skuId SKU Id
     * @return SKU
     */
    private SkuDO validateSku(Long skuId) {
        SkuDO sku = skuService.getSku(skuId, true);
        if (sku == null) {
            throw exception(SKU_NOT_EXISTS);
        }
        return sku;
    }

    /**
     * 校验 SPU
     *
     * @param spuId SPU Id
     * @return SPU
     */
    private SpuDO validateSpu(Long spuId) {
        SpuDO spu = spuService.getSpu(spuId, true);
        if (null == spu) {
            throw exception(SPU_NOT_EXISTS);
        }
        return spu;
    }

    /**
     * 校验评论是否存在
     *
     * @param id 评论 Id
     * @return 商品评论
     */
    private CommentDO validateCommentExists(Long id) {
        CommentDO productComment = commentMapper.selectById(id);
        if (productComment == null) {
            throw exception(COMMENT_NOT_EXISTS);
        }
        return productComment;
    }
}
