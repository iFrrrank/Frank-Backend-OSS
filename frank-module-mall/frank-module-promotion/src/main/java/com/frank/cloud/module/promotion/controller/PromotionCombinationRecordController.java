package com.frank.cloud.module.promotion.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.CombinationRecordStatusEnum;
import com.frank.cloud.module.promotion.entity.PromotionCombinationActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionCombinationProductDO;
import com.frank.cloud.module.promotion.entity.PromotionCombinationRecordDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionCombinationActivityConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationRecordPageItemRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationRecordReqPageVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationRecordSummaryVO;
import com.frank.cloud.module.promotion.service.PromotionCombinationActivityService;
import com.frank.cloud.module.promotion.service.PromotionCombinationRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - 拼团记录")
@RestController
@RequestMapping("/promotion/combination-record")
@Validated
public class PromotionCombinationRecordController {

    @Resource
    private PromotionCombinationActivityService combinationActivityService;

    @Resource
    @Lazy
    private PromotionCombinationRecordService combinationRecordService;

    /**
     * 获取拼团记录分页列表
     *
     * @param pageVO 拼团记录分页请求
     * @return 拼团记录分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取拼团记录分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:combination-record:query')")
    public CommonResult<PageResult<PromotionCombinationRecordPageItemRespVO>> getCombinationRecordPage(@Valid PromotionCombinationRecordReqPageVO pageVO) {
        PageResult<PromotionCombinationRecordDO> recordPage = combinationRecordService.getCombinationRecordPage(pageVO);
        // 拼接数据
        List<PromotionCombinationActivityDO> activities = combinationActivityService.getCombinationActivityListByIds(convertSet(recordPage.getList(), PromotionCombinationRecordDO::getActivityId));
        List<PromotionCombinationProductDO> products = combinationActivityService.getCombinationProductListByActivityIds(convertSet(recordPage.getList(), PromotionCombinationRecordDO::getActivityId));
        return success(PromotionCombinationActivityConvert.INSTANCE.convert(recordPage, activities, products));
    }

    /**
     * 获取拼团记录详情
     *
     * @return 拼团记录详情
     */
    @GetMapping("/get-summary")
    @Operation(summary = "获取拼团记录的概要信息", description = "用于拼团记录页面展示")
    @PreAuthorize("@ss.hasPermission('promotion:combination-record:query')")
    public CommonResult<PromotionCombinationRecordSummaryVO> getCombinationRecordSummary() {
        PromotionCombinationRecordSummaryVO summaryVO = new PromotionCombinationRecordSummaryVO();
        // 获取拼团用户参与数量
        summaryVO.setUserCount(combinationRecordService.getCombinationUserCount());
        // 获取成团记录
        summaryVO.setSuccessCount(combinationRecordService.getCombinationRecordCount(CombinationRecordStatusEnum.SUCCESS.getStatus(), null, PromotionCombinationRecordDO.HEAD_ID_GROUP));
        // 获取虚拟成团记录
        summaryVO.setVirtualGroupCount(combinationRecordService.getCombinationRecordCount(null, Boolean.TRUE, PromotionCombinationRecordDO.HEAD_ID_GROUP));
        return success(summaryVO);
    }
}
