package com.frank.cloud.module.promotion.controller;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionSeckillConfigDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionSeckillConfigConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillConfigCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillConfigPageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillConfigRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillConfigSimpleRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillConfigUpdateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionSeckillConfigUpdateStatusReqVO;
import com.frank.cloud.module.promotion.service.PromotionSeckillConfigService;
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
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 秒杀配置")
@RestController
@RequestMapping("/promotion/seckill-config")
@Validated
public class PromotionSeckillConfigController {

    @Resource
    private PromotionSeckillConfigService seckillConfigService;

    /**
     * 创建秒杀配置
     *
     * @param createReqVO 创建秒杀配置请求
     * @return 秒杀配置 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建秒杀时段")
    @PreAuthorize("@ss.hasPermission('promotion:seckill-config:create')")
    public CommonResult<Long> createSeckillConfig(@Valid @RequestBody PromotionSeckillConfigCreateReqVO createReqVO) {
        return success(seckillConfigService.createSeckillConfig(createReqVO));
    }

    /**
     * 更新秒杀配置
     *
     * @param updateReqVO 更新秒杀配置请求
     * @return 更新秒杀配置是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新秒杀配置")
    @PreAuthorize("@ss.hasPermission('promotion:seckill-config:update')")
    public CommonResult<Boolean> updateSeckillConfig(@Valid @RequestBody PromotionSeckillConfigUpdateReqVO updateReqVO) {
        seckillConfigService.updateSeckillConfig(updateReqVO);
        return success(true);
    }

    /**
     * 修改秒杀配置状态
     *
     * @param reqVO 修改秒杀配置状态请求
     * @return 修改秒杀配置状态是否成功
     */
    @PutMapping("/update-status")
    @Operation(summary = "修改时段配置状态")
    @PreAuthorize("@ss.hasPermission('promotion:seckill-config:update')")
    public CommonResult<Boolean> updateSeckillConfigStatus(@Valid @RequestBody PromotionSeckillConfigUpdateStatusReqVO reqVO) {
        seckillConfigService.updateSeckillConfigStatus(reqVO.getId(), reqVO.getStatus());
        return success(true);
    }

    /**
     * 删除秒杀配置
     *
     * @param id 秒杀配置 Id
     * @return 删除秒杀配置是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除秒杀配置")
    @Parameter(name = "id", description = "秒杀配置 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:seckill-config:delete')")
    public CommonResult<Boolean> deleteSeckillConfig(@RequestParam("id") Long id) {
        seckillConfigService.deleteSeckillConfig(id);
        return success(true);
    }

    /**
     * 获取秒杀配置
     *
     * @param id 秒杀配置 Id
     * @return 秒杀配置
     */
    @GetMapping("/get")
    @Operation(summary = "获取秒杀配置")
    @Parameter(name = "id", description = "秒杀配置 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('promotion:seckill-config:query')")
    public CommonResult<PromotionSeckillConfigRespVO> getSeckillConfig(@RequestParam("id") Long id) {
        PromotionSeckillConfigDO seckillConfig = seckillConfigService.getSeckillConfig(id);
        return success(PromotionSeckillConfigConvert.INSTANCE.convert(seckillConfig));
    }

    /**
     * 获取所有秒杀配置列表
     *
     * @return 所有秒杀配置列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取所有秒杀配置列表")
    @PreAuthorize("@ss.hasPermission('promotion:seckill-config:query')")
    public CommonResult<List<PromotionSeckillConfigRespVO>> getSeckillConfigList() {
        List<PromotionSeckillConfigDO> list = seckillConfigService.getSeckillConfigList();
        return success(PromotionSeckillConfigConvert.INSTANCE.convertList(list));
    }

    /**
     * 获取所有开启状态的秒杀配置精简列表
     *
     * @return 所有开启状态的秒杀配置精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取所有开启状态的秒杀配置精简列表", description = "主要用于前端的下拉选项")
    public CommonResult<List<PromotionSeckillConfigSimpleRespVO>> getSeckillConfigSimpleList() {
        List<PromotionSeckillConfigDO> list = seckillConfigService.getSeckillConfigListByStatus(CommonStatusEnum.ENABLE.getStatus());
        return success(PromotionSeckillConfigConvert.INSTANCE.convertList1(list));
    }

    /**
     * 获取秒杀配置分页列表
     *
     * @param pageVO 秒杀配置分页请求
     * @return 秒杀配置分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取秒杀配置分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:seckill-config:query')")
    public CommonResult<PageResult<PromotionSeckillConfigRespVO>> getSeckillActivityPage(@Valid PromotionSeckillConfigPageReqVO pageVO) {
        PageResult<PromotionSeckillConfigDO> pageResult = seckillConfigService.getSeckillConfigPage(pageVO);
        return success(PromotionSeckillConfigConvert.INSTANCE.convertPage(pageResult));
    }
}
