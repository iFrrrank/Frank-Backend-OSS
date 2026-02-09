package com.frank.cloud.module.promotion.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.PromotionDiyPageDO;
import com.frank.cloud.module.promotion.entity.convert.PromotionDiyPageConvert;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPageCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPagePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPagePropertyRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPagePropertyUpdateRequestVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPageRespVO;
import com.frank.cloud.module.promotion.entity.vo.PromotionDiyPageUpdateReqVO;
import com.frank.cloud.module.promotion.service.PromotionDiyPageService;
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

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 装修页面")
@RestController
@RequestMapping("/promotion/diy-page")
@Validated
public class PromotionDiyPageController {

    @Resource
    private PromotionDiyPageService diyPageService;

    /**
     * 创建装修页面
     *
     * @param createReqVO 创建装修页面请求
     * @return 装修页面 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建装修页面")
    @PreAuthorize("@ss.hasPermission('promotion:diy-page:create')")
    public CommonResult<Long> createDiyPage(@Valid @RequestBody PromotionDiyPageCreateReqVO createReqVO) {
        return success(diyPageService.createDiyPage(createReqVO));
    }

    /**
     * 更新装修页面
     *
     * @param updateReqVO 更新装修页面请求
     * @return 更新装修页面是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新装修页面")
    @PreAuthorize("@ss.hasPermission('promotion:diy-page:update')")
    public CommonResult<Boolean> updateDiyPage(@Valid @RequestBody PromotionDiyPageUpdateReqVO updateReqVO) {
        diyPageService.updateDiyPage(updateReqVO);
        return success(true);
    }

    /**
     * 删除装修页面
     *
     * @param id 装修页面 Id
     * @return 删除装修页面是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除装修页面")
    @Parameter(name = "id", description = "装修页面 Id", required = true)
    @PreAuthorize("@ss.hasPermission('promotion:diy-page:delete')")
    public CommonResult<Boolean> deleteDiyPage(@RequestParam("id") Long id) {
        diyPageService.deleteDiyPage(id);
        return success(true);
    }

    /**
     * 获取装修页面
     *
     * @param id 装修页面 Id
     * @return 装修页面
     */
    @GetMapping("/get")
    @Operation(summary = "获取装修页面")
    @Parameter(name = "id", description = "装修页面 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('promotion:diy-page:query')")
    public CommonResult<PromotionDiyPageRespVO> getDiyPage(@RequestParam("id") Long id) {
        PromotionDiyPageDO diyPage = diyPageService.getDiyPage(id);
        return success(PromotionDiyPageConvert.INSTANCE.convert(diyPage));
    }

    /**
     * 获取装修页面列表
     *
     * @param ids 装修页面 Ids
     * @return 装修页面列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取装修页面列表")
    @Parameter(name = "ids", description = "装修页面 Ids", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('promotion:diy-page:query')")
    public CommonResult<List<PromotionDiyPageRespVO>> getDiyPageList(@RequestParam("ids") Collection<Long> ids) {
        List<PromotionDiyPageDO> list = diyPageService.getDiyPageList(ids);
        return success(PromotionDiyPageConvert.INSTANCE.convertList(list));
    }

    /**
     * 获取装修页面分页列表
     *
     * @param pageVO 装修页面分页请求
     * @return 装修页面分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取装修页面分页列表")
    @PreAuthorize("@ss.hasPermission('promotion:diy-page:query')")
    public CommonResult<PageResult<PromotionDiyPageRespVO>> getDiyPagePage(@Valid PromotionDiyPagePageReqVO pageVO) {
        PageResult<PromotionDiyPageDO> pageResult = diyPageService.getDiyPagePage(pageVO);
        return success(PromotionDiyPageConvert.INSTANCE.convertPage(pageResult));
    }

    /**
     * 获取装修页面属性
     *
     * @param id 装修页面 Id
     * @return 装修页面属性
     */
    @GetMapping("/get-property")
    @Operation(summary = "获取装修页面属性")
    @Parameter(name = "id", description = "装修页面 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('promotion:diy-page:query')")
    public CommonResult<PromotionDiyPagePropertyRespVO> getDiyPageProperty(@RequestParam("id") Long id) {
        PromotionDiyPageDO diyPage = diyPageService.getDiyPage(id);
        return success(PromotionDiyPageConvert.INSTANCE.convertPropertyVo(diyPage));
    }

    /**
     * 更新装修页面属性
     *
     * @param updateReqVO 更新装修页面属性请求
     * @return 更新装修页面属性是否成功
     */
    @PutMapping("/update-property")
    @Operation(summary = "更新装修页面属性")
    @PreAuthorize("@ss.hasPermission('promotion:diy-page:update')")
    public CommonResult<Boolean> updateDiyPageProperty(@Valid @RequestBody PromotionDiyPagePropertyUpdateRequestVO updateReqVO) {
        diyPageService.updateDiyPageProperty(updateReqVO);
        return success(true);
    }
}
