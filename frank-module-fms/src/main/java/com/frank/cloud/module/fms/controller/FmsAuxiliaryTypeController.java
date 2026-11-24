package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.fms.entity.FmsAuxiliaryTypeDO;
import com.frank.cloud.module.fms.entity.vo.FmsAuxiliaryTypeRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsAuxiliaryTypeSaveReqVO;
import com.frank.cloud.module.fms.service.FmsAuxiliaryTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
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
import javax.validation.constraints.NotNull;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - FMS 辅助核算类别")
@RestController
@RequestMapping("/fms/config/auxiliary-type")
@Validated
public class FmsAuxiliaryTypeController {

    @Resource
    private FmsAuxiliaryTypeService auxiliaryTypeService;

    /**
     * 创建辅助核算类别
     *
     * @param createReqVO 创建辅助核算类别请求
     * @return 辅助核算类别 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建辅助核算类别")
    @PreAuthorize("@ss.hasPermission('fms:config:auxiliary:create')")
    public CommonResult<Long> createAuxiliaryType(@Valid @RequestBody FmsAuxiliaryTypeSaveReqVO createReqVO) {
        return success(auxiliaryTypeService.createAuxiliaryType(createReqVO, getLoginUserId()));
    }

    /**
     * 更新辅助核算类别
     *
     * @param updateReqVO 更新辅助核算类别请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新辅助核算类别")
    @PreAuthorize("@ss.hasPermission('fms:config:auxiliary:update')")
    public CommonResult<Boolean> updateAuxiliaryType(@Valid @RequestBody FmsAuxiliaryTypeSaveReqVO updateReqVO) {
        auxiliaryTypeService.updateAuxiliaryType(updateReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 删除辅助核算类别
     *
     * @param accountSetId 账套 Id
     * @param id           辅助核算类别 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除辅助核算类别")
    @Parameters({
            @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024"),
            @Parameter(name = "id", description = "辅助核算类别 Id", required = true, example = "1024")
    })
    @PreAuthorize("@ss.hasPermission('fms:config:auxiliary:delete')")
    public CommonResult<Boolean> deleteAuxiliaryType(
            @RequestParam("accountSetId") @NotNull Long accountSetId,
            @RequestParam("id") @NotNull Long id) {
        auxiliaryTypeService.deleteAuxiliaryType(accountSetId, id, getLoginUserId());
        return success(true);
    }

    /**
     * 获取辅助核算类别列表
     *
     * @param accountSetId 账套 Id
     * @return 辅助核算类别列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取辅助核算类别列表")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:config:auxiliary:query')")
    public CommonResult<List<FmsAuxiliaryTypeRespVO>> getAuxiliaryTypeList(
            @RequestParam("accountSetId") @NotNull Long accountSetId) {
        return success(BeanUtils.toBean(auxiliaryTypeService.getAuxiliaryTypeList(
                accountSetId, getLoginUserId()), FmsAuxiliaryTypeRespVO.class));
    }

    /**
     * 获取辅助核算类别精简列表
     *
     * @param accountSetId 账套 Id
     * @return 辅助核算类别列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取辅助核算类别精简列表", description = "主要用于前端的下拉选项")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    public CommonResult<List<FmsAuxiliaryTypeRespVO>> getAuxiliaryTypeSimpleList(
            @RequestParam("accountSetId") @NotNull Long accountSetId) {
        List<FmsAuxiliaryTypeDO> list = auxiliaryTypeService.getAuxiliaryTypeList(
                accountSetId, getLoginUserId());
        return success(convertList(list, auxiliaryType -> new FmsAuxiliaryTypeRespVO()
                .setId(auxiliaryType.getId()).setName(auxiliaryType.getName()).setType(auxiliaryType.getType())));
    }
}
