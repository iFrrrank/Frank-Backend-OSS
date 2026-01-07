package com.frank.cloud.module.promotion.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.promotion.entity.DiyPageDO;
import com.frank.cloud.module.promotion.entity.convert.DiyPageConvert;
import com.frank.cloud.module.promotion.entity.vo.DiyPageCreateReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiyPagePageReqVO;
import com.frank.cloud.module.promotion.entity.vo.DiyPagePropertyRespVO;
import com.frank.cloud.module.promotion.entity.vo.DiyPagePropertyUpdateRequestVO;
import com.frank.cloud.module.promotion.entity.vo.DiyPageRespVO;
import com.frank.cloud.module.promotion.entity.vo.DiyPageUpdateReqVO;
import com.frank.cloud.module.promotion.service.DiyPageService;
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
public class DiyPageController {

    @Resource
    private DiyPageService diyPageService;

    /**
     * 创建装修页面
     *
     * @param createReqVO 创建装修页面请求
     * @return 装修页面 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建装修页面")
    @PreAuthorize("@ss.hasPermission('promotion:diy-page:create')")
    public CommonResult<Long> createDiyPage(@Valid @RequestBody DiyPageCreateReqVO createReqVO) {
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
    public CommonResult<Boolean> updateDiyPage(@Valid @RequestBody DiyPageUpdateReqVO updateReqVO) {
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
    public CommonResult<DiyPageRespVO> getDiyPage(@RequestParam("id") Long id) {
        DiyPageDO diyPage = diyPageService.getDiyPage(id);
        return success(DiyPageConvert.INSTANCE.convert(diyPage));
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
    public CommonResult<List<DiyPageRespVO>> getDiyPageList(@RequestParam("ids") Collection<Long> ids) {
        List<DiyPageDO> list = diyPageService.getDiyPageList(ids);
        return success(DiyPageConvert.INSTANCE.convertList(list));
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
    public CommonResult<PageResult<DiyPageRespVO>> getDiyPagePage(@Valid DiyPagePageReqVO pageVO) {
        PageResult<DiyPageDO> pageResult = diyPageService.getDiyPagePage(pageVO);
        return success(DiyPageConvert.INSTANCE.convertPage(pageResult));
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
    public CommonResult<DiyPagePropertyRespVO> getDiyPageProperty(@RequestParam("id") Long id) {
        DiyPageDO diyPage = diyPageService.getDiyPage(id);
        return success(DiyPageConvert.INSTANCE.convertPropertyVo(diyPage));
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
    public CommonResult<Boolean> updateDiyPageProperty(@Valid @RequestBody DiyPagePropertyUpdateRequestVO updateReqVO) {
        diyPageService.updateDiyPageProperty(updateReqVO);
        return success(true);
    }
}
