package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.system.entity.SystemDictDataDO;
import com.frank.cloud.module.system.entity.vo.SystemDictDataPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemDictDataRespVO;
import com.frank.cloud.module.system.entity.vo.SystemDictDataSaveReqVO;
import com.frank.cloud.module.system.entity.vo.SystemDictDataSimpleRespVO;
import com.frank.cloud.module.system.service.SystemDictDataService;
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
@RequestMapping("/system/dict-data")
@Validated
public class SystemDictDataController {

    @Resource
    private SystemDictDataService dictDataService;

    /**
     * 新增字典数据
     *
     * @param createReqVO 新增字典数据请求
     * @return 字典数据 Id
     */
    @PostMapping("/create")
    @Operation(summary = "新增字典数据")
    @PreAuthorize("@ss.hasPermission('system:dict:create')")
    public CommonResult<Long> createDictData(@Valid @RequestBody SystemDictDataSaveReqVO createReqVO) {
        Long dictDataId = dictDataService.createDictData(createReqVO);
        return success(dictDataId);
    }

    /**
     * 修改字典数据
     *
     * @param updateReqVO 修改字典数据请求
     * @return 修改字典数据是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改字典数据")
    @PreAuthorize("@ss.hasPermission('system:dict:update')")
    public CommonResult<Boolean> updateDictData(@Valid @RequestBody SystemDictDataSaveReqVO updateReqVO) {
        dictDataService.updateDictData(updateReqVO);
        return success(true);
    }

    /**
     * 删除字典数据
     *
     * @param id 字典数据 Id
     * @return 删除字典数据是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除字典数据")
    @Parameter(name = "id", description = "字典数据 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:dict:delete')")
    public CommonResult<Boolean> deleteDictData(@RequestParam("id") Long id) {
        dictDataService.deleteDictData(id);
        return success(true);
    }

    /**
     * 批量删除字典数据
     *
     * @param ids 字典数据 Ids
     * @return 批量删除字典数据是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除字典数据")
    @Parameter(name = "ids", description = "字典数据 Ids", required = true)
    @PreAuthorize("@ss.hasPermission('system:dict:delete')")
    public CommonResult<Boolean> deleteDictDataList(@RequestParam("ids") List<Long> ids) {
        dictDataService.deleteDictDataList(ids);
        return success(true);
    }

    /**
     * 获取全部字典数据列表
     *
     * @return 全部字典数据列表
     */
    @GetMapping(value = {"/list-all-simple", "simple-list"})
    @Operation(summary = "获取全部字典数据列表", description = "一般用于管理后台缓存字典数据在本地")
    // 无需添加权限认证，因为前端全局都需要
    public CommonResult<List<SystemDictDataSimpleRespVO>> getSimpleDictDataList() {
        List<SystemDictDataDO> list = dictDataService.getDictDataList(CommonStatusEnum.ENABLE.getStatus(), null);
        return success(BeanUtils.toBean(list, SystemDictDataSimpleRespVO.class));
    }

    /**
     * 获取字典数据分页列表
     *
     * @param pageReqVO 字典数据分页请求
     * @return 字典数据分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取字典数据分页列表")
    @PreAuthorize("@ss.hasPermission('system:dict:query')")
    public CommonResult<PageResult<SystemDictDataRespVO>> getDictTypePage(@Valid SystemDictDataPageReqVO pageReqVO) {
        PageResult<SystemDictDataDO> pageResult = dictDataService.getDictDataPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SystemDictDataRespVO.class));
    }

    /**
     * 获取字典数据详情
     *
     * @param id 字典数据 Id
     * @return 字典数据详情
     */
    @GetMapping(value = "/get")
    @Operation(summary = "获取字典数据详情")
    @Parameter(name = "id", description = "字典数据 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:dict:query')")
    public CommonResult<SystemDictDataRespVO> getDictData(@RequestParam("id") Long id) {
        SystemDictDataDO dictData = dictDataService.getDictData(id);
        return success(BeanUtils.toBean(dictData, SystemDictDataRespVO.class));
    }

    /**
     * 导出字典数据
     *
     * @param response    HttpServletResponse
     * @param exportReqVO 字典数据分页请求
     * @throws IOException 导出失败，抛出异常
     */
    @GetMapping({"/export", "/export-excel"})
    @Operation(summary = "导出字典数据")
    @PreAuthorize("@ss.hasPermission('system:dict:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void export(HttpServletResponse response, @Valid SystemDictDataPageReqVO exportReqVO) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SystemDictDataDO> list = dictDataService.getDictDataPage(exportReqVO).getList();
        ExcelUtils.write(response, "字典数据.xls", "数据", SystemDictDataRespVO.class, BeanUtils.toBean(list, SystemDictDataRespVO.class));
    }
}
