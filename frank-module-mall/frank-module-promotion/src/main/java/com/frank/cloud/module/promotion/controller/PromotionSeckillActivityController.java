package com.frank.cloud.module.promotion.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.ProductSpuApi;
import com.frank.cloud.module.api.dto.ProductSpuRespDTO;
import com.frank.cloud.module.promotion.entity.PromotionSeckillActivityDO;
import com.frank.cloud.module.promotion.entity.PromotionSeckillProductDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionSeckillActivityConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityDetailRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillActivityUpdateReqVO;
import com.frank.cloud.module.promotion.service.PromotionSeckillActivityService;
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

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - 秒杀活动")
@RestController
@RequestMapping("/promotion/seckill-activity")
@Validated
public class PromotionSeckillActivityController {

    @Resource
    private PromotionSeckillActivityService seckillActivityService;

    @Resource
    private ProductSpuApi productSpuApi;

    /**
     * 创建秒杀活动
     *
     * @param createReqVO 创建秒杀活动请求
     * @return 秒杀活动 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建秒杀活动")
    @PreAuthorize("@ss.hasPermission('promotion:seckill-activity:create')")
    public CommonResult<Long> createSeckillActivity(@Valid @RequestBody PromotionSeckillActivityCreateReqVO createReqVO) {
        return success(seckillActivityService.createSeckillActivity(createReqVO));
    }

    /**
     * 更新秒杀活动
     *
     * @param updateReqVO 更新秒杀活动请求
     * @return 更新秒杀活动是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新秒杀活动")
    @PreAuthorize("@ss.hasPermission('promotion:seckill-activity:update')")
    public CommonResult<Boolean> updateSeckillActivity(@Valid @RequestBody PromotionSeckillActivityUpdateReqVO updateReqVO) {
        seckillActivityService.updateSeckillActivity(updateReqVO);
        return success(true);
    }

    /**
     * 关闭秒杀活动
     *
     * @param id 秒杀活动 Id
     * @return 关闭秒杀活动是否成功
     */
    @PutMapping("/close")
    @Operation(summary = "关闭秒杀活动")
    @Parameter(name = "id", description = "秒杀活动 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:seckill-activity:close')")
    public CommonResult<Boolean> closeSeckillActivity(@RequestParam("id") Long id) {
        seckillActivityService.closeSeckillActivity(id);
        return success(true);
    }

    /**
     * 删除秒杀活动
     *
     * @param id 秒杀活动 Id
     * @return 删除秒杀活动是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除秒杀活动")
    @Parameter(name = "id", description = "秒杀活动 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:seckill-activity:delete')")
    public CommonResult<Boolean> deleteSeckillActivity(@RequestParam("id") Long id) {
        seckillActivityService.deleteSeckillActivity(id);
        return success(true);
    }

    /**
     * 获取秒杀活动
     *
     * @param id 秒杀活动 Id
     * @return 秒杀活动
     */
    @GetMapping("/get")
    @Operation(summary = "获取秒杀活动")
    @Parameter(name = "id", description = "秒杀活动 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('promotion:seckill-activity:query')")
    public CommonResult<PromotionSeckillActivityDetailRespVO> getSeckillActivity(@RequestParam("id") Long id) {
        PromotionSeckillActivityDO activity = seckillActivityService.getSeckillActivity(id);
        List<PromotionSeckillProductDO> products = seckillActivityService.getSeckillProductListByActivityId(id);
        return success(PromotionSeckillActivityConvert.INSTANCE.convert(activity, products));
    }

    /**
     * 获取秒杀活动分页列表
     *
     * @param pageVO 秒杀活动分页请求
     * @return 秒杀活动分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取秒杀活动分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:seckill-activity:query')")
    public CommonResult<PageResult<PromotionSeckillActivityRespVO>> getSeckillActivityPage(@Valid PromotionSeckillActivityPageReqVO pageVO) {
        // 查询活动列表
        PageResult<PromotionSeckillActivityDO> pageResult = seckillActivityService.getSeckillActivityPage(pageVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty(pageResult.getTotal()));
        }

        // 拼接数据
        List<PromotionSeckillProductDO> products = seckillActivityService.getSeckillProductListByActivityIds(convertSet(pageResult.getList(), PromotionSeckillActivityDO::getId));
        List<ProductSpuRespDTO> spuList = productSpuApi.getSpuList(convertSet(pageResult.getList(), PromotionSeckillActivityDO::getSpuId)).getCheckedData();
        return success(PromotionSeckillActivityConvert.INSTANCE.convertPage(pageResult, products, spuList));
    }

    /**
     * 通过秒杀活动 Ids 获取秒杀活动列表
     *
     * @param ids 秒杀活动 Ids
     * @return 秒杀活动列表
     */
    @GetMapping("/list-by-ids")
    @Operation(summary = "通过秒杀活动 Ids 获取秒杀活动列表")
    @Parameter(name = "ids", description = "秒杀活动 Ids", required = true, example = "[1024, 1025]")
    public CommonResult<List<PromotionSeckillActivityRespVO>> getSeckillActivityListByIds(@RequestParam("ids") List<Long> ids) {
        // 1. 获取开启的活动列表
        List<PromotionSeckillActivityDO> activityList = seckillActivityService.getSeckillActivityListByIds(ids);
        activityList.removeIf(activity -> CommonStatusEnum.isDisable(activity.getStatus()));
        if (CollUtil.isEmpty(activityList)) {
            return success(Collections.emptyList());
        }
        // 2. 拼接返回
        List<PromotionSeckillProductDO> productList = seckillActivityService.getSeckillProductListByActivityIds(convertList(activityList, PromotionSeckillActivityDO::getId));
        List<ProductSpuRespDTO> spuList = productSpuApi.getSpuList(convertList(activityList, PromotionSeckillActivityDO::getSpuId)).getCheckedData();
        return success(PromotionSeckillActivityConvert.INSTANCE.convertList(activityList, productList, spuList));
    }
}
