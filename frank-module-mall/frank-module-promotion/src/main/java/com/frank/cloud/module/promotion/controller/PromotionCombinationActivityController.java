package com.frank.cloud.module.promotion.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.ProductSpuApi;
import com.frank.cloud.module.api.dto.ProductSpuRespDTO;
import com.frank.cloud.module.enums.CombinationRecordStatusEnum;
import com.frank.cloud.module.promotion.entity.PromotionCombinationActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionCombinationProductDO;
import com.frank.cloud.module.promotion.entity.PromotionCombinationRecordDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionCombinationActivityConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityPageItemRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionCombinationActivityUpdateReqVO;
import com.frank.cloud.module.promotion.service.PromotionCombinationActivityService;
import com.frank.cloud.module.promotion.service.PromotionCombinationRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static cn.hutool.core.collection.CollectionUtil.newArrayList;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - 拼团活动")
@RestController
@RequestMapping("/promotion/combination-activity")
@Validated
public class PromotionCombinationActivityController {

    @Resource
    private PromotionCombinationActivityService combinationActivityService;

    @Resource
    private PromotionCombinationRecordService combinationRecordService;

    @Resource
    private ProductSpuApi productSpuApi;

    /**
     * 创建拼团活动
     *
     * @param createReqVO 创建拼团活动请求
     * @return 拼团活动 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建拼团活动")
    @PreAuthorize("@ss.hasPermission('promotion:combination-activity:create')")
    public CommonResult<Long> createCombinationActivity(@Valid @RequestBody PromotionCombinationActivityCreateReqVO createReqVO) {
        return success(combinationActivityService.createCombinationActivity(createReqVO));
    }

    /**
     * 更新拼团活动
     *
     * @param updateReqVO 更新拼团活动请求
     * @return 更新拼团活动是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新拼团活动")
    @PreAuthorize("@ss.hasPermission('promotion:combination-activity:update')")
    public CommonResult<Boolean> updateCombinationActivity(@Valid @RequestBody PromotionCombinationActivityUpdateReqVO updateReqVO) {
        combinationActivityService.updateCombinationActivity(updateReqVO);
        return success(true);
    }

    /**
     * 关闭拼团活动
     *
     * @param id 拼团活动 Id
     * @return 关闭拼团活动是否成功
     */
    @PutMapping("/close")
    @Operation(summary = "关闭拼团活动")
    @Parameter(name = "id", description = "拼团活动 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:combination-activity:close')")
    public CommonResult<Boolean> closeCombinationActivity(@RequestParam("id") Long id) {
        combinationActivityService.closeCombinationActivityById(id);
        return success(true);
    }

    /**
     * 删除拼团活动
     *
     * @param id 拼团活动 Id
     * @return 删除拼团活动是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除拼团活动")
    @Parameter(name = "id", description = "拼团活动 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:combination-activity:delete')")
    public CommonResult<Boolean> deleteCombinationActivity(@RequestParam("id") Long id) {
        combinationActivityService.deleteCombinationActivity(id);
        return success(true);
    }

    /**
     * 获取拼团活动
     *
     * @param id 拼团活动 Id
     * @return 拼团活动
     */
    @GetMapping("/get")
    @Operation(summary = "获取拼团活动")
    @Parameter(name = "id", description = "拼团活动 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('promotion:combination-activity:query')")
    public CommonResult<PromotionCombinationActivityRespVO> getCombinationActivity(@RequestParam("id") Long id) {
        PromotionCombinationActivityDO activity = combinationActivityService.getCombinationActivity(id);
        List<PromotionCombinationProductDO> products = combinationActivityService.getCombinationProductListByActivityIds(newArrayList(id));
        return success(PromotionCombinationActivityConvert.INSTANCE.convert(activity, products));
    }

    /**
     * 获取拼团活动列表
     *
     * @param ids 拼团活动 Ids
     * @return 拼团活动列表
     */
    @GetMapping("/list-by-ids")
    @Operation(summary = "获取拼团活动列表，基于拼团活动 Ids")
    @Parameter(name = "ids", description = "拼团活动 Ids", required = true, example = "[1024, 1025]")
    public CommonResult<List<PromotionCombinationActivityRespVO>> getCombinationActivityListByIds(@RequestParam("ids") List<Long> ids) {
        // 1. 获取开启的活动列表
        List<PromotionCombinationActivityDO> activityList = combinationActivityService.getCombinationActivityListByIds(ids);
        activityList.removeIf(activity -> CommonStatusEnum.isDisable(activity.getStatus()));
        if (CollUtil.isEmpty(activityList)) {
            return success(Collections.emptyList());
        }
        // 2. 拼接返回
        List<PromotionCombinationProductDO> productList = combinationActivityService.getCombinationProductListByActivityIds(convertList(activityList, PromotionCombinationActivityDO::getId));
        List<ProductSpuRespDTO> spuList = productSpuApi.getSpuList(convertList(activityList, PromotionCombinationActivityDO::getSpuId)).getCheckedData();
        return success(PromotionCombinationActivityConvert.INSTANCE.convertList(activityList, productList, spuList));
    }

    /**
     * 获取拼团活动分页列表
     *
     * @param pageVO 拼团活动分页请求
     * @return 拼团活动分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取拼团活动分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:combination-activity:query')")
    public CommonResult<PageResult<PromotionCombinationActivityPageItemRespVO>> getCombinationActivityPage(@Valid PromotionCombinationActivityPageReqVO pageVO) {
        // 查询拼团活动
        PageResult<PromotionCombinationActivityDO> pageResult = combinationActivityService.getCombinationActivityPage(pageVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty(pageResult.getTotal()));
        }

        // 统计数据
        Set<Long> activityIds = convertSet(pageResult.getList(), PromotionCombinationActivityDO::getId);
        Map<Long, Integer> groupCountMap = combinationRecordService.getCombinationRecordCountMapByActivity(activityIds, null, PromotionCombinationRecordDO.HEAD_ID_GROUP);
        Map<Long, Integer> groupSuccessCountMap = combinationRecordService.getCombinationRecordCountMapByActivity(activityIds,
                CombinationRecordStatusEnum.SUCCESS.getStatus(), PromotionCombinationRecordDO.HEAD_ID_GROUP);
        Map<Long, Integer> recordCountMap = combinationRecordService.getCombinationRecordCountMapByActivity(activityIds, null, null);
        // 拼接数据
        List<PromotionCombinationProductDO> products = combinationActivityService.getCombinationProductListByActivityIds(convertSet(pageResult.getList(), PromotionCombinationActivityDO::getId));
        List<ProductSpuRespDTO> spus = productSpuApi.getSpuList(convertSet(pageResult.getList(), PromotionCombinationActivityDO::getSpuId)).getCheckedData();
        return success(PromotionCombinationActivityConvert.INSTANCE.convertPage(pageResult, products, groupCountMap, groupSuccessCountMap, recordCountMap, spus));
    }
}
