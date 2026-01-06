package com.frank.cloud.module.promotion.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.CombinationRecordStatusEnum;
import com.frank.cloud.module.promotion.entity.CombinationActivityDO;
import com.frank.cloud.module.promotion.entity.CombinationProductDO;
import com.frank.cloud.module.promotion.entity.CombinationRecordDO;
import com.frank.cloud.module.promotion.entity.convert.CombinationActivityConvert;
import com.frank.cloud.module.promotion.entity.vo.CombinationRecordPageItemRespVO;
import com.frank.cloud.module.promotion.entity.vo.CombinationRecordReqPageVO;
import com.frank.cloud.module.promotion.entity.vo.CombinationRecordSummaryVO;
import com.frank.cloud.module.promotion.service.CombinationActivityService;
import com.frank.cloud.module.promotion.service.CombinationRecordService;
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
public class CombinationRecordController {

    @Resource
    private CombinationActivityService combinationActivityService;

    @Resource
    @Lazy
    private CombinationRecordService combinationRecordService;

    /**
     * 获取拼团记录分页列表
     *
     * @param pageVO 拼团记录分页请求
     * @return 拼团记录分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取拼团记录分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:combination-record:query')")
    public CommonResult<PageResult<CombinationRecordPageItemRespVO>> getCombinationRecordPage(@Valid CombinationRecordReqPageVO pageVO) {
        PageResult<CombinationRecordDO> recordPage = combinationRecordService.getCombinationRecordPage(pageVO);
        // 拼接数据
        List<CombinationActivityDO> activities = combinationActivityService.getCombinationActivityListByIds(convertSet(recordPage.getList(), CombinationRecordDO::getActivityId));
        List<CombinationProductDO> products = combinationActivityService.getCombinationProductListByActivityIds(convertSet(recordPage.getList(), CombinationRecordDO::getActivityId));
        return success(CombinationActivityConvert.INSTANCE.convert(recordPage, activities, products));
    }

    /**
     * 获取拼团记录详情
     *
     * @return 拼团记录详情
     */
    @GetMapping("/get-summary")
    @Operation(summary = "获取拼团记录的概要信息", description = "用于拼团记录页面展示")
    @PreAuthorize("@ss.hasPermission('promotion:combination-record:query')")
    public CommonResult<CombinationRecordSummaryVO> getCombinationRecordSummary() {
        CombinationRecordSummaryVO summaryVO = new CombinationRecordSummaryVO();
        // 获取拼团用户参与数量
        summaryVO.setUserCount(combinationRecordService.getCombinationUserCount());
        // 获取成团记录
        summaryVO.setSuccessCount(combinationRecordService.getCombinationRecordCount(CombinationRecordStatusEnum.SUCCESS.getStatus(), null, CombinationRecordDO.HEAD_ID_GROUP));
        // 获取虚拟成团记录
        summaryVO.setVirtualGroupCount(combinationRecordService.getCombinationRecordCount(null, Boolean.TRUE, CombinationRecordDO.HEAD_ID_GROUP));
        return success(summaryVO);
    }
}
