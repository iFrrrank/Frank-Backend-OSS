package com.frank.cloud.module.bpm.controller;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.BpmCategoryDO;
import com.frank.cloud.module.bpm.entity.vo.BpmCategoryPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.BpmCategoryRespVO;
import com.frank.cloud.module.bpm.entity.vo.BpmCategorySaveReqVO;
import com.frank.cloud.module.bpm.service.BpmCategoryService;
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
import java.util.Comparator;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Tag(name = "管理后台 - BPM 流程分类")
@RestController
@RequestMapping("/bpm/category")
@Validated
public class BpmCategoryController {

    @Resource
    private BpmCategoryService categoryService;

    /**
     * 创建流程分类
     *
     * @param createReqVO 创建流程分类请求
     * @return 流程分类 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建流程分类")
    @PreAuthorize("@ss.hasPermission('bpm:category:create')")
    public CommonResult<Long> createCategory(@Valid @RequestBody BpmCategorySaveReqVO createReqVO) {
        return success(categoryService.createCategory(createReqVO));
    }

    /**
     * 更新流程分类
     *
     * @param updateReqVO 更新流程分类请求
     * @return 更新流程分类是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新流程分类")
    @PreAuthorize("@ss.hasPermission('bpm:category:update')")
    public CommonResult<Boolean> updateCategory(@Valid @RequestBody BpmCategorySaveReqVO updateReqVO) {
        categoryService.updateCategory(updateReqVO);
        return success(true);
    }

    /**
     * 批量更新流程分类排序
     *
     * @param ids 流程分类 Ids
     * @return 批量更新流程分类排序是否成功
     */
    @PutMapping("/update-sort-batch")
    @Operation(summary = "批量更新流程分类排序")
    @Parameter(name = "ids", description = "流程分类 Ids", required = true, example = "1,2,3")
    @PreAuthorize("@ss.hasPermission('bpm:category:update')")
    public CommonResult<Boolean> updateCategorySortBatch(@RequestParam("ids") List<Long> ids) {
        categoryService.updateCategorySortBatch(ids);
        return success(true);
    }

    /**
     * 删除流程分类
     *
     * @param id 流程分类 Id
     * @return 删除流程分类是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除流程分类")
    @Parameter(name = "id", description = "流程分类 Id", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:category:delete')")
    public CommonResult<Boolean> deleteCategory(@RequestParam("id") Long id) {
        categoryService.deleteCategory(id);
        return success(true);
    }

    /**
     * 获取流程分类
     *
     * @param id 流程分类 Id
     * @return 流程分类
     */
    @GetMapping("/get")
    @Operation(summary = "获取流程分类")
    @Parameter(name = "id", description = "流程分类 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('bpm:category:query')")
    public CommonResult<BpmCategoryRespVO> getCategory(@RequestParam("id") Long id) {
        BpmCategoryDO category = categoryService.getCategory(id);
        return success(BeanUtils.toBean(category, BpmCategoryRespVO.class));
    }

    /**
     * 获取流程分类分页列表
     *
     * @param pageReqVO 流程分类分页请求
     * @return 流程分类分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取流程分类分页列表")
    @PreAuthorize("@ss.hasPermission('bpm:category:query')")
    public CommonResult<PageResult<BpmCategoryRespVO>> getCategoryPage(@Valid BpmCategoryPageReqVO pageReqVO) {
        PageResult<BpmCategoryDO> pageResult = categoryService.getCategoryPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, BpmCategoryRespVO.class));
    }

    /**
     * 获取流程分类的精简信息列表
     *
     * @return 流程分类的精简信息列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取流程分类的精简信息列表", description = "只包含被开启的分类，主要用于前端的下拉选项")
    public CommonResult<List<BpmCategoryRespVO>> getCategorySimpleList() {
        List<BpmCategoryDO> list = categoryService.getCategoryListByStatus(CommonStatusEnum.ENABLE.getStatus());
        list.sort(Comparator.comparingInt(BpmCategoryDO::getSort));
        return success(convertList(list, category -> new BpmCategoryRespVO().setId(category.getId()).setName(category.getName()).setCode(category.getCode())));
    }
}
