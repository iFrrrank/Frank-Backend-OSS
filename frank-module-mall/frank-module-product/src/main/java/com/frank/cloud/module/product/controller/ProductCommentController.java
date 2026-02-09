package com.frank.cloud.module.product.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.product.entity.ProductCommentDO;
import com.frank.cloud.module.product.entity.vo.ProductCommentCreateReqVO;
import com.frank.cloud.module.product.entity.vo.ProductCommentPageReqVO;
import com.frank.cloud.module.product.entity.vo.ProductCommentReplyReqVO;
import com.frank.cloud.module.product.entity.vo.ProductCommentRespVO;
import com.frank.cloud.module.product.entity.vo.ProductCommentUpdateVisibleReqVO;
import com.frank.cloud.module.product.service.ProductCommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - 商品评价")
@RestController
@RequestMapping("/product/comment")
@Validated
public class ProductCommentController {

    @Resource
    private ProductCommentService commentService;

    /**
     * 创建商品评论
     *
     * @param createReqVO 创建商品评论请求
     * @return 评论 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建商品评论")
    @PreAuthorize("@ss.hasPermission('product:comment:update')")
    public CommonResult<Boolean> createComment(@Valid @RequestBody ProductCommentCreateReqVO createReqVO) {
        commentService.createComment(createReqVO);
        return success(true);
    }

    /**
     * 获取商品评价分页列表
     *
     * @param pageVO 商品评价分页请求
     * @return 商品评价分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取商品评价分页")
    @PreAuthorize("@ss.hasPermission('product:comment:query')")
    public CommonResult<PageResult<ProductCommentRespVO>> getCommentPage(@Valid ProductCommentPageReqVO pageVO) {
        PageResult<ProductCommentDO> pageResult = commentService.getCommentPage(pageVO);
        return success(BeanUtils.toBean(pageResult, ProductCommentRespVO.class));
    }

    /**
     * 显示 / 隐藏评论
     *
     * @param updateReqVO 更新商品评价可见性请求
     * @return 显示 / 隐藏评论是否成功
     */
    @PutMapping("/update-visible")
    @Operation(summary = "显示 / 隐藏评论")
    @PreAuthorize("@ss.hasPermission('product:comment:update')")
    public CommonResult<Boolean> updateCommentVisible(@Valid @RequestBody ProductCommentUpdateVisibleReqVO updateReqVO) {
        commentService.updateCommentVisible(updateReqVO);
        return success(true);
    }

    /**
     * 商家回复评论
     *
     * @param replyVO 评论回复请求
     * @return 商家回复评论是否成功
     */
    @PutMapping("/reply")
    @Operation(summary = "商家回复评论")
    @PreAuthorize("@ss.hasPermission('product:comment:update')")
    public CommonResult<Boolean> commentReply(@Valid @RequestBody ProductCommentReplyReqVO replyVO) {
        commentService.replyComment(replyVO, getLoginUserId());
        return success(true);
    }
}
