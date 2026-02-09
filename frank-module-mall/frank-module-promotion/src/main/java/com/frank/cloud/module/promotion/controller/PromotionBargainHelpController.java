package com.frank.cloud.module.promotion.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.MemberUserApi;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionBargainHelpDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionBargainHelpConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainHelpPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainHelpRespVO;
import com.frank.cloud.module.promotion.service.PromotionBargainHelpService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - 砍价助力")
@RestController
@RequestMapping("/promotion/bargain-help")
@Validated
public class PromotionBargainHelpController {

    @Resource
    private PromotionBargainHelpService bargainHelpService;

    @Resource
    private MemberUserApi memberUserApi;

    /**
     * 获取砍价助力分页列表
     *
     * @param pageVO 砍价助力分页请求
     * @return 砍价助力分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取砍价助力分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:bargain-help:query')")
    public CommonResult<PageResult<PromotionBargainHelpRespVO>> getBargainHelpPage(@Valid PromotionBargainHelpPageReqVO pageVO) {
        PageResult<PromotionBargainHelpDO> pageResult = bargainHelpService.getBargainHelpPage(pageVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty(pageResult.getTotal()));
        }

        // 拼接数据
        Map<Long, MemberUserRespDTO> userMap = memberUserApi.getUserMap(convertSet(pageResult.getList(), PromotionBargainHelpDO::getUserId));
        return success(PromotionBargainHelpConvert.INSTANCE.convertPage(pageResult, userMap));
    }
}
