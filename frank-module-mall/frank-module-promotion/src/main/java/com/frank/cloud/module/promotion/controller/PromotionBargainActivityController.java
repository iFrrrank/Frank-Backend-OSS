package com.frank.cloud.module.promotion.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.ProductSpuApi;
import com.frank.cloud.module.api.dto.ProductSpuRespDTO;
import com.frank.cloud.module.enums.BargainRecordStatusEnum;
import com.frank.cloud.module.promotion.entity.PromotionBargainActivityDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionBargainActivityConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainActivityPageItemRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainActivityRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionBargainActivityUpdateReqVO;
import com.frank.cloud.module.promotion.service.PromotionBargainActivityService;
import com.frank.cloud.module.promotion.service.PromotionBargainHelpService;
import com.frank.cloud.module.promotion.service.PromotionBargainRecordService;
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
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Tag(name = "管理后台 - 砍价活动")
@RestController
@RequestMapping("/promotion/bargain-activity")
@Validated
public class PromotionBargainActivityController {

    @Resource
    private PromotionBargainActivityService bargainActivityService;

    @Resource
    private PromotionBargainRecordService bargainRecordService;

    @Resource
    private PromotionBargainHelpService bargainHelpService;

    @Resource
    private ProductSpuApi spuApi;

    /**
     * 创建砍价活动
     *
     * @param createReqVO 创建砍价活动请求
     * @return 砍价活动 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建砍价活动")
    @PreAuthorize("@ss.hasPermission('promotion:bargain-activity:create')")
    public CommonResult<Long> createBargainActivity(@Valid @RequestBody PromotionBargainActivityCreateReqVO createReqVO) {
        return success(bargainActivityService.createBargainActivity(createReqVO));
    }

    /**
     * 更新砍价活动
     *
     * @param updateReqVO 更新砍价活动请求
     * @return 更新砍价活动是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新砍价活动")
    @PreAuthorize("@ss.hasPermission('promotion:bargain-activity:update')")
    public CommonResult<Boolean> updateBargainActivity(@Valid @RequestBody PromotionBargainActivityUpdateReqVO updateReqVO) {
        bargainActivityService.updateBargainActivity(updateReqVO);
        return success(true);
    }

    /**
     * 关闭砍价活动
     *
     * @param id 砍价活动 Id
     * @return 关闭砍价活动是否成功
     */
    @PutMapping("/close")
    @Operation(summary = "关闭砍价活动")
    @Parameter(name = "id", description = "砍价活动 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:bargain-activity:close')")
    public CommonResult<Boolean> closeSeckillActivity(@RequestParam("id") Long id) {
        bargainActivityService.closeBargainActivityById(id);
        return success(true);
    }

    /**
     * 删除砍价活动
     *
     * @param id 砍价活动 Id
     * @return 删除砍价活动是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除砍价活动")
    @Parameter(name = "id", description = "砍价活动 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:bargain-activity:delete')")
    public CommonResult<Boolean> deleteBargainActivity(@RequestParam("id") Long id) {
        bargainActivityService.deleteBargainActivity(id);
        return success(true);
    }

    /**
     * 获取砍价活动
     *
     * @param id 砍价活动 Id
     * @return 砍价活动
     */
    @GetMapping("/get")
    @Operation(summary = "获取砍价活动")
    @Parameter(name = "id", description = "砍价活动 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('promotion:bargain-activity:query')")
    public CommonResult<PromotionBargainActivityRespVO> getBargainActivity(@RequestParam("id") Long id) {
        return success(PromotionBargainActivityConvert.INSTANCE.convert(bargainActivityService.getBargainActivity(id)));
    }

    /**
     * 获取砍价活动分页列表
     *
     * @param pageVO 砍价活动分页请求
     * @return 砍价活动分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取砍价活动分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:bargain-activity:query')")
    public CommonResult<PageResult<PromotionBargainActivityPageItemRespVO>> getBargainActivityPage(@Valid PromotionBargainActivityPageReqVO pageVO) {
        // 查询砍价活动
        PageResult<PromotionBargainActivityDO> pageResult = bargainActivityService.getBargainActivityPage(pageVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty(pageResult.getTotal()));
        }

        // 拼接数据
        List<ProductSpuRespDTO> spuList = spuApi.getSpuList(convertList(pageResult.getList(), PromotionBargainActivityDO::getSpuId)).getCheckedData();
        // 统计数据
        Collection<Long> activityIds = convertList(pageResult.getList(), PromotionBargainActivityDO::getId);
        Map<Long, Integer> recordUserCountMap = bargainRecordService.getBargainRecordUserCountMap(activityIds, null);
        Map<Long, Integer> recordSuccessUserCountMap = bargainRecordService.getBargainRecordUserCountMap(activityIds, BargainRecordStatusEnum.SUCCESS.getStatus());
        Map<Long, Integer> helpUserCountMap = bargainHelpService.getBargainHelpUserCountMapByActivity(activityIds);
        return success(PromotionBargainActivityConvert.INSTANCE.convertPage(pageResult, spuList, recordUserCountMap, recordSuccessUserCountMap, helpUserCountMap));
    }
}
