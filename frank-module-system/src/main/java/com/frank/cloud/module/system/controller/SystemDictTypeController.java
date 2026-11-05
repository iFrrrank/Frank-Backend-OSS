package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.system.entity.SystemDictTypeDO;
import com.frank.cloud.module.system.entity.vo.SystemDictTypePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemDictTypeRespVO;
import com.frank.cloud.module.system.entity.vo.SystemDictTypeSaveReqVO;
import com.frank.cloud.module.system.entity.vo.SystemDictTypeSimpleRespVO;
import com.frank.cloud.module.system.service.SystemDictTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/system/dict-type")
@Validated
public class SystemDictTypeController {

    @Resource
    private SystemDictTypeService dictTypeService;

    /**
     * 创建字典类型
     *
     * @param createReqVO 创建字典类型请求
     * @return 字典类型 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建字典类型")
    @PreAuthorize("@ss.hasPermission('system:dict:create')")
    public CommonResult<Long> createDictType(@Valid @RequestBody SystemDictTypeSaveReqVO createReqVO) {
        Long dictTypeId = dictTypeService.createDictType(createReqVO);
        return success(dictTypeId);
    }

    /**
     * 修改字典类型
     *
     * @param updateReqVO 修改字典类型请求
     * @return 修改字典类型是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改字典类型")
    @PreAuthorize("@ss.hasPermission('system:dict:update')")
    public CommonResult<Boolean> updateDictType(@Valid @RequestBody SystemDictTypeSaveReqVO updateReqVO) {
        dictTypeService.updateDictType(updateReqVO);
        return success(true);
    }

    /**
     * 删除字典类型
     *
     * @param id 字典类型 Id
     * @return 删除字典类型是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除字典类型")
    @Parameter(name = "id", description = "字典类型 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:dict:delete')")
    public CommonResult<Boolean> deleteDictType(@RequestParam("id") Long id) {
        dictTypeService.deleteDictType(id);
        return success(true);
    }

    /**
     * 批量删除字典类型
     *
     * @param ids 字典类型 Ids
     * @return 批量删除字典类型是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除字典类型")
    @Parameter(name = "ids", description = "字典类型 Ids", required = true)
    @PreAuthorize("@ss.hasPermission('system:dict:delete')")
    public CommonResult<Boolean> deleteDictTypeList(@RequestParam("ids") List<Long> ids) {
        dictTypeService.deleteDictTypeList(ids);
        return success(true);
    }

    /**
     * 获取字典类型的分页列表
     *
     * @param pageReqVO 字典类型分页请求
     * @return 字典类型的分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取字典类型的分页列表")
    @PreAuthorize("@ss.hasPermission('system:dict:query')")
    public CommonResult<PageResult<SystemDictTypeRespVO>> pageDictTypes(@Valid SystemDictTypePageReqVO pageReqVO) {
        PageResult<SystemDictTypeDO> pageResult = dictTypeService.getDictTypePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SystemDictTypeRespVO.class));
    }

    /**
     * 获取字典类型详情
     *
     * @param id 字典类型 Id
     * @return 字典类型详情
     */
    @Operation(summary = "获取字典类型详情")
    @Parameter(name = "id", description = "字典类型 Id", required = true, example = "1024")
    @GetMapping(value = "/get")
    @PreAuthorize("@ss.hasPermission('system:dict:query')")
    public CommonResult<SystemDictTypeRespVO> getDictType(@RequestParam("id") Long id) {
        SystemDictTypeDO dictType = dictTypeService.getDictType(id);
        return success(BeanUtils.toBean(dictType, SystemDictTypeRespVO.class));
    }

    /**
     * 获取全部字典类型列表
     *
     * @return 全部字典类型列表
     */
    @GetMapping(value = {"/list-all-simple", "simple-list"})
    @Operation(summary = "获取全部字典类型列表", description = "包括开启 + 禁用的字典类型，主要用于前端的下拉选项")
    // 无需添加权限认证，因为前端全局都需要
    public CommonResult<List<SystemDictTypeSimpleRespVO>> getSimpleDictTypeList() {
        List<SystemDictTypeDO> list = dictTypeService.getDictTypeList();
        return success(BeanUtils.toBean(list, SystemDictTypeSimpleRespVO.class));
    }

    /**
     * 导出字典类型
     *
     * @param response    HttpServletResponse
     * @param exportReqVO 字典类型分页请求
     * @throws IOException IOException
     */
    @Operation(summary = "导出字典类型")
    @GetMapping({"/export", "/export-excel"})
    @PreAuthorize("@ss.hasPermission('system:dict:query')")
    @ApiAccessLog(operateType = EXPORT)
    public void export(HttpServletResponse response, @Valid SystemDictTypePageReqVO exportReqVO) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SystemDictTypeDO> list = dictTypeService.getDictTypePage(exportReqVO).getList();
        // 导出
        ExcelUtils.write(response, "字典类型.xls", "数据", SystemDictTypeRespVO.class, BeanUtils.toBean(list, SystemDictTypeRespVO.class));
    }
}
