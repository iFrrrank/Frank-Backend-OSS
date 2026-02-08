package com.frank.cloud.module.infra.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.constants.ErrorCodeConstants;
import com.frank.cloud.module.infra.entity.InfraConfigDO;
import com.frank.cloud.module.infra.entity.convert.InfraConfigConvert;
import com.frank.cloud.module.infra.entity.vo.InfraConfigPageReqVO;
import com.frank.cloud.module.infra.entity.vo.InfraConfigRespVO;
import com.frank.cloud.module.infra.entity.vo.InfraConfigSaveReqVO;
import com.frank.cloud.module.infra.service.InfraConfigService;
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
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 参数配置")
@RestController
@RequestMapping("/infra/config")
@Validated
public class InfraConfigController {

    @Resource
    private InfraConfigService configService;

    /**
     * 创建参数配置
     *
     * @param createReqVO 创建参数配置请求
     * @return 参数配置 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建参数配置")
    @PreAuthorize("@ss.hasPermission('infra:config:create')")
    public CommonResult<Long> createConfig(@Valid @RequestBody InfraConfigSaveReqVO createReqVO) {
        return success(configService.createConfig(createReqVO));
    }

    /**
     * 修改参数配置
     *
     * @param updateReqVO 修改参数配置请求
     * @return 修改参数配置是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改参数配置")
    @PreAuthorize("@ss.hasPermission('infra:config:update')")
    public CommonResult<Boolean> updateConfig(@Valid @RequestBody InfraConfigSaveReqVO updateReqVO) {
        configService.updateConfig(updateReqVO);
        return success(true);
    }

    /**
     * 删除参数配置
     *
     * @param id 参数配置 Id
     * @return 删除参数配置是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除参数配置")
    @Parameter(name = "id", description = "参数配置 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('infra:config:delete')")
    public CommonResult<Boolean> deleteConfig(@RequestParam("id") Long id) {
        configService.deleteConfig(id);
        return success(true);
    }

    /**
     * 批量删除参数配置
     *
     * @param ids 参数配置列表
     * @return 批量删除参数配置是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除参数配置")
    @Parameter(name = "ids", description = "参数配置列表", required = true)
    @PreAuthorize("@ss.hasPermission('infra:config:delete')")
    public CommonResult<Boolean> deleteConfigList(@RequestParam("ids") List<Long> ids) {
        configService.deleteConfigList(ids);
        return success(true);
    }

    /**
     * 获取参数配置
     *
     * @param id 参数配置 Id
     * @return 参数配置
     */
    @GetMapping(value = "/get")
    @Operation(summary = "获取参数配置")
    @Parameter(name = "id", description = "参数配置 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('infra:config:query')")
    public CommonResult<InfraConfigRespVO> getConfig(@RequestParam("id") Long id) {
        return success(InfraConfigConvert.INSTANCE.convert(configService.getConfig(id)));
    }

    /**
     * 根据参数键名查询参数值
     *
     * @param key 参数名
     * @return 参数值
     */
    @GetMapping(value = "/get-value-by-key")
    @Operation(summary = "根据参数键名查询参数值", description = "不可见的配置，不允许返回给前端")
    @Parameter(name = "key", description = "参数键", required = true, example = "user.username")
    public CommonResult<String> getConfigKey(@RequestParam("key") String key) {
        InfraConfigDO config = configService.getConfigByKey(key);
        if (config == null) {
            return success(null);
        }
        if (!config.getVisible()) {
            throw exception(ErrorCodeConstants.CONFIG_GET_VALUE_ERROR_IF_VISIBLE);
        }
        return success(config.getValue());
    }

    /**
     * 获取参数配置分页列表
     *
     * @param pageReqVO 参数配置分页请求
     * @return 参数配置分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取参数配置分页列表")
    @PreAuthorize("@ss.hasPermission('infra:config:query')")
    public CommonResult<PageResult<InfraConfigRespVO>> getConfigPage(@Valid InfraConfigPageReqVO pageReqVO) {
        PageResult<InfraConfigDO> page = configService.getConfigPage(pageReqVO);
        return success(InfraConfigConvert.INSTANCE.convertPage(page));
    }

    /**
     * 导出参数配置
     *
     * @param exportReqVO 导出参数配置请求
     * @param response    HttpServletResponse
     * @throws IOException 导出参数配置 IOException 异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出参数配置")
    @PreAuthorize("@ss.hasPermission('infra:config:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportConfig(InfraConfigPageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InfraConfigDO> list = configService.getConfigPage(exportReqVO).getList();
        // 输出
        ExcelUtils.write(response, "参数配置.xls", "数据", InfraConfigRespVO.class, InfraConfigConvert.INSTANCE.convertList(list));
    }
}
