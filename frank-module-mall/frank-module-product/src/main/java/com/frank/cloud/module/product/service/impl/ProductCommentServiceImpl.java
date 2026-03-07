package com.frank.cloud.module.product.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.MemberUserApi;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.api.dto.ProductCommentCreateReqDTO;
import com.frank.cloud.module.product.entity.ProductCommentDO;
import com.frank.cloud.module.product.entity.ProductSkuDO;
import com.frank.cloud.module.product.entity.ProductSpuDO;
import com.frank.cloud.module.product.entity.convert.ProductCommentConvert;
import com.frank.cloud.module.product.entity.vo.ProductCommentCreateReqVO;
import com.frank.cloud.module.product.entity.vo.ProductCommentPageReqVO;
import com.frank.cloud.module.product.entity.vo.ProductCommentReplyReqVO;
import com.frank.cloud.module.product.entity.vo.ProductCommentUpdateVisibleReqVO;
import com.frank.cloud.module.product.mapper.ProductCommentMapper;
import com.frank.cloud.module.product.service.ProductCommentService;
import com.frank.cloud.module.product.service.ProductSkuService;
import com.frank.cloud.module.product.service.ProductSpuService;
import org.hibernate.validator.internal.util.stereotypes.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMMENT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.COMMENT_ORDER_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SKU_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.SPU_NOT_EXISTS;

@Service
public class ProductCommentServiceImpl implements ProductCommentService {

    @Resource
    private ProductCommentMapper commentMapper;

    @Resource
    private ProductSpuService spuService;

    @Resource
    @Lazy
    private ProductSkuService skuService;

    @Resource
    private MemberUserApi memberUserApi;

    /**
     * 创建商品评论
     *
     * @param createReqVO 创建商品评论请求
     */
    @Override
    public void createComment(ProductCommentCreateReqVO createReqVO) {
        // 校验 SKU
        ProductSkuDO sku = validateSku(createReqVO.getSkuId());
        // 校验 SPU
        ProductSpuDO spu = validateSpu(sku.getSpuId());

        // 创建评论
        ProductCommentDO comment = ProductCommentConvert.INSTANCE.convert(createReqVO, spu, sku);
        commentMapper.insert(comment);
    }

    /**
     * 【APP 端】创建商品评论
     *
     * @param createReqDTO 创建商品评论请求
     * @return 商品评论 Id
     */
    @Override
    public Long createComment(ProductCommentCreateReqDTO createReqDTO) {
        // 校验 SKU
        ProductSkuDO sku = validateSku(createReqDTO.getSkuId());
        // 校验 SPU
        ProductSpuDO spu = validateSpu(sku.getSpuId());
        // 校验评论
        validateCommentExists(createReqDTO.getUserId(), createReqDTO.getOrderItemId());
        // 获取用户详细信息
        MemberUserRespDTO user = memberUserApi.getUser(createReqDTO.getUserId()).getCheckedData();

        // 创建评论
        ProductCommentDO comment = ProductCommentConvert.INSTANCE.convert(createReqDTO, spu, sku, user);
        commentMapper.insert(comment);
        return comment.getId();
    }

    /**
     * 获取商品评价分页列表
     *
     * @param pageVO 商品评价分页请求
     * @return 商品评价分页列表
     */
    @Override
    public PageResult<ProductCommentDO> getCommentPage(ProductCommentPageReqVO pageVO) {
        return commentMapper.selectPage(pageVO);
    }

    /**
     * 显示 / 隐藏评论
     *
     * @param updateReqVO 更新商品评价可见性请求
     */
    @Override
    public void updateCommentVisible(ProductCommentUpdateVisibleReqVO updateReqVO) {
        // 校验评论是否存在
        validateCommentExists(updateReqVO.getId());

        // 更新可见状态
        commentMapper.updateById(new ProductCommentDO().setId(updateReqVO.getId()).setVisible(updateReqVO.getVisible()));
    }

    /**
     * 商家回复评论
     *
     * @param replyVO 评论回复请求
     * @param userId  登录商家 Id
     */
    @Override
    public void replyComment(ProductCommentReplyReqVO replyVO, Long userId) {
        // 校验评论是否存在
        validateCommentExists(replyVO.getId());
        // 回复评论
        commentMapper.updateById(new ProductCommentDO().setId(replyVO.getId())
                .setReplyTime(LocalDateTime.now()).setReplyUserId(userId)
                .setReplyStatus(Boolean.TRUE).setReplyContent(replyVO.getReplyContent()));
    }

    /**
     * 校验 SKU
     *
     * @param skuId SKU Id
     * @return SKU
     */
    private ProductSkuDO validateSku(Long skuId) {
        ProductSkuDO sku = skuService.getSku(skuId, true);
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
    private ProductSpuDO validateSpu(Long spuId) {
        ProductSpuDO spu = spuService.getSpu(spuId, true);
        if (null == spu) {
            throw exception(SPU_NOT_EXISTS);
        }
        return spu;
    }

    /**
     * 校验评论是否存在
     *
     * @param id 评论 Id
     */
    private void validateCommentExists(Long id) {
        ProductCommentDO productComment = commentMapper.selectById(id);
        if (productComment == null) {
            throw exception(COMMENT_NOT_EXISTS);
        }
    }

    /**
     * 校验当前订单的指定商品用户是否评价过
     *
     * @param userId      用户 Id
     * @param orderItemId 订单项编号
     */
    private void validateCommentExists(Long userId, Long orderItemId) {
        ProductCommentDO exist = commentMapper.selectByUserIdAndOrderItemId(userId, orderItemId);
        if (exist != null) {
            throw exception(COMMENT_ORDER_EXISTS);
        }
    }
}
