package com.frank.cloud.module.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.product.entity.BrowseHistoryDO;
import com.frank.cloud.module.product.entity.BrowseHistoryPageReqVO;
import com.frank.cloud.module.product.entity.BrowseHistoryRespVO;
import com.frank.cloud.module.product.entity.SpuDO;
import com.frank.cloud.module.product.service.BrowseHistoryService;
import com.frank.cloud.module.product.service.SpuService;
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
import java.util.Optional;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - 商品浏览记录")
@RestController
@RequestMapping("/product/browse-history")
@Validated
public class BrowseHistoryController {

    @Resource
    private BrowseHistoryService browseHistoryService;

    @Resource
    private SpuService productSpuService;

    /**
     * 获取商品浏览记录分页列表
     *
     * @param pageReqVO 商品浏览记录分页请求
     * @return 商品浏览记录分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取商品浏览记录分页列表")
    @PreAuthorize("@ss.hasPermission('product:browse-history:query')")
    public CommonResult<PageResult<BrowseHistoryRespVO>> getBrowseHistoryPage(@Valid BrowseHistoryPageReqVO pageReqVO) {
        PageResult<BrowseHistoryDO> pageResult = browseHistoryService.getBrowseHistoryPage(pageReqVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty());
        }

        // 得到商品 spu 信息
        Map<Long, SpuDO> spuMap = productSpuService.getSpuMap(convertSet(pageResult.getList(), BrowseHistoryDO::getSpuId));
        return success(BeanUtils.toBean(pageResult, BrowseHistoryRespVO.class, vo -> Optional.ofNullable(spuMap.get(vo.getSpuId())).ifPresent(spu ->
                vo.setSpuName(spu.getName()).setPicUrl(spu.getPicUrl()).setPrice(spu.getPrice()).setSalesCount(spu.getSalesCount()).setStock(spu.getStock()))));
    }
}
