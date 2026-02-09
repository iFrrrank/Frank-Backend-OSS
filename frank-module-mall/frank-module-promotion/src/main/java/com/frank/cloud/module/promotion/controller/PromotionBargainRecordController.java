package com.frank.cloud.module.promotion.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.MemberUserApi;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionBargainActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionBargainRecordDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionBargainRecordConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainRecordPageItemRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainRecordPageReqVO;
import com.frank.cloud.module.promotion.service.PromotionBargainActivityService;
import com.frank.cloud.module.promotion.service.PromotionBargainHelpService;
import com.frank.cloud.module.promotion.service.PromotionBargainRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - 砍价记录")
@RestController
@RequestMapping("/promotion/bargain-record")
@Validated
public class PromotionBargainRecordController {

    @Resource
    private PromotionBargainRecordService bargainRecordService;

    @Resource
    private PromotionBargainActivityService bargainActivityService;

    @Resource
    private PromotionBargainHelpService bargainHelpService;

    @Resource
    private MemberUserApi memberUserApi;

    /**
     * 获取砍价记录分页列表
     *
     * @param pageVO 砍价记录分页请求
     * @return 砍价记录分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取砍价记录分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:bargain-record:query')")
    public CommonResult<PageResult<PromotionBargainRecordPageItemRespVO>> getBargainRecordPage(@Valid PromotionBargainRecordPageReqVO pageVO) {
        PageResult<PromotionBargainRecordDO> pageResult = bargainRecordService.getBargainRecordPage(pageVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty(pageResult.getTotal()));
        }

        // 拼接数据
        Map<Long, MemberUserRespDTO> userMap = memberUserApi.getUserMap(convertSet(pageResult.getList(), PromotionBargainRecordDO::getUserId));
        List<PromotionBargainActivityDO> activityList = bargainActivityService.getBargainActivityList(convertSet(pageResult.getList(), PromotionBargainRecordDO::getActivityId));
        Map<Long, Integer> helpCountMap = bargainHelpService.getBargainHelpUserCountMapByRecord(convertSet(pageResult.getList(), PromotionBargainRecordDO::getId));
        return success(PromotionBargainRecordConvert.INSTANCE.convertPage(pageResult, helpCountMap, activityList, userMap));
    }
}
