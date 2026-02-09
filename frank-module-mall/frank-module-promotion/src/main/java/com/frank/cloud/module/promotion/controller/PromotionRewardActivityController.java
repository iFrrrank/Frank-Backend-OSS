package com.frank.cloud.module.promotion.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.promotion.entity.PromotionRewardActivityDO;
import com.frank.cloud.module.promotion.entity.vo.PromotionRewardActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionRewardActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionRewardActivityRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionRewardActivityUpdateReqVO;
import com.frank.cloud.module.promotion.service.PromotionRewardActivityService;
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

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 满减送活动")
@RestController
@RequestMapping("/promotion/reward-activity")
@Validated
public class PromotionRewardActivityController {

    @Resource
    private PromotionRewardActivityService rewardActivityService;

    /**
     * 创建满减送活动
     *
     * @param createReqVO 创建满减送活动请求
     * @return 满减送活动 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建满减送活动")
    @PreAuthorize("@ss.hasPermission('promotion:reward-activity:create')")
    public CommonResult<Long> createRewardActivity(@Valid @RequestBody PromotionRewardActivityCreateReqVO createReqVO) {
        return success(rewardActivityService.createRewardActivity(createReqVO));
    }

    /**
     * 更新满减送活动
     *
     * @param updateReqVO 更新满减送活动请求
     * @return 更新满减送活动是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新满减送活动")
    @PreAuthorize("@ss.hasPermission('promotion:reward-activity:update')")
    public CommonResult<Boolean> updateRewardActivity(@Valid @RequestBody PromotionRewardActivityUpdateReqVO updateReqVO) {
        rewardActivityService.updateRewardActivity(updateReqVO);
        return success(true);
    }

    /**
     * 关闭满减送活动
     *
     * @param id 满减送活动 Id
     * @return 关闭满减送活动是否成功
     */
    @PutMapping("/close")
    @Operation(summary = "关闭满减送活动")
    @Parameter(name = "id", description = "满减送活动 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:reward-activity:close')")
    public CommonResult<Boolean> closeRewardActivity(@RequestParam("id") Long id) {
        rewardActivityService.closeRewardActivity(id);
        return success(true);
    }

    /**
     * 删除满减送活动
     *
     * @param id 满减送活动 Id
     * @return 删除满减送活动是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除满减送活动")
    @Parameter(name = "id", description = "满减送活动 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:reward-activity:delete')")
    public CommonResult<Boolean> deleteRewardActivity(@RequestParam("id") Long id) {
        rewardActivityService.deleteRewardActivity(id);
        return success(true);
    }

    /**
     * 获取满减送活动
     *
     * @param id 满减送活动 Id
     * @return 满减送活动
     */
    @GetMapping("/get")
    @Operation(summary = "获取满减送活动")
    @Parameter(name = "id", description = "满减送活动 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('promotion:reward-activity:query')")
    public CommonResult<PromotionRewardActivityRespVO> getRewardActivity(@RequestParam("id") Long id) {
        PromotionRewardActivityDO rewardActivity = rewardActivityService.getRewardActivity(id);
        return success(BeanUtils.toBean(rewardActivity, PromotionRewardActivityRespVO.class));
    }

    /**
     * 获取满减送活动分页列表
     *
     * @param pageVO 满减送活动分页请求
     * @return 满减送活动分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取满减送活动分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:reward-activity:query')")
    public CommonResult<PageResult<PromotionRewardActivityRespVO>> getRewardActivityPage(@Valid PromotionRewardActivityPageReqVO pageVO) {
        PageResult<PromotionRewardActivityDO> pageResult = rewardActivityService.getRewardActivityPage(pageVO);
        return success(BeanUtils.toBean(pageResult, PromotionRewardActivityRespVO.class));
    }
}
