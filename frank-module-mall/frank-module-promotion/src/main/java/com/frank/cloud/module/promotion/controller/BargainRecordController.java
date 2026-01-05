package com.frank.cloud.module.promotion.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.MemberUserApi;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.promotion.entity.BargainActivityDO;
import com.frank.cloud.module.promotion.entity.BargainRecordDO;
import com.frank.cloud.module.promotion.entity.convert.BargainRecordConvert;
import com.frank.cloud.module.promotion.entity.vo.BargainRecordPageItemRespVO;
import com.frank.cloud.module.promotion.entity.vo.BargainRecordPageReqVO;
import com.frank.cloud.module.promotion.service.BargainActivityService;
import com.frank.cloud.module.promotion.service.BargainHelpService;
import com.frank.cloud.module.promotion.service.BargainRecordService;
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
public class BargainRecordController {

    @Resource
    private BargainRecordService bargainRecordService;

    @Resource
    private BargainActivityService bargainActivityService;

    @Resource
    private BargainHelpService bargainHelpService;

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
    public CommonResult<PageResult<BargainRecordPageItemRespVO>> getBargainRecordPage(@Valid BargainRecordPageReqVO pageVO) {
        PageResult<BargainRecordDO> pageResult = bargainRecordService.getBargainRecordPage(pageVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty(pageResult.getTotal()));
        }

        // 拼接数据
        Map<Long, MemberUserRespDTO> userMap = memberUserApi.getUserMap(convertSet(pageResult.getList(), BargainRecordDO::getUserId));
        List<BargainActivityDO> activityList = bargainActivityService.getBargainActivityList(convertSet(pageResult.getList(), BargainRecordDO::getActivityId));
        Map<Long, Integer> helpCountMap = bargainHelpService.getBargainHelpUserCountMapByRecord(convertSet(pageResult.getList(), BargainRecordDO::getId));
        return success(BargainRecordConvert.INSTANCE.convertPage(pageResult, helpCountMap, activityList, userMap));
    }
}
