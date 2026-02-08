package com.frank.cloud.module.infra.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.infra.entity.InfraDataSourceConfigDO;
import com.frank.cloud.module.infra.entity.vo.InfraDataSourceConfigRespVO;
import com.frank.cloud.module.infra.entity.vo.InfraDataSourceConfigSaveReqVO;
import com.frank.cloud.module.infra.service.InfraDataSourceConfigService;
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

@Tag(name = "管理后台 - 数据源配置")
@RestController
@RequestMapping("/infra/data-source-config")
@Validated
public class InfraDataSourceConfigController {

    @Resource
    private InfraDataSourceConfigService dataSourceConfigService;

    /**
     * 创建数据源配置
     *
     * @param createReqVO 创建数据源配置请求
     * @return 数据源配置 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建数据源配置")
    @PreAuthorize("@ss.hasPermission('infra:data-source-config:create')")
    public CommonResult<Long> createDataSourceConfig(@Valid @RequestBody InfraDataSourceConfigSaveReqVO createReqVO) {
        return success(dataSourceConfigService.createDataSourceConfig(createReqVO));
    }

    /**
     * 更新数据源配置
     *
     * @param updateReqVO 更新数据源配置请求
     * @return 更新数据源配置是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新数据源配置")
    @PreAuthorize("@ss.hasPermission('infra:data-source-config:update')")
    public CommonResult<Boolean> updateDataSourceConfig(@Valid @RequestBody InfraDataSourceConfigSaveReqVO updateReqVO) {
        dataSourceConfigService.updateDataSourceConfig(updateReqVO);
        return success(true);
    }

    /**
     * 删除数据源配置
     *
     * @param id 数据源配置 Id
     * @return 删除数据源配置是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除数据源配置")
    @Parameter(name = "id", description = "数据源配置 Id", required = true)
    @PreAuthorize("@ss.hasPermission('infra:data-source-config:delete')")
    public CommonResult<Boolean> deleteDataSourceConfig(@RequestParam("id") Long id) {
        dataSourceConfigService.deleteDataSourceConfig(id);
        return success(true);
    }

    /**
     * 批量删除数据源配置
     *
     * @param ids 数据源配置 Id 列表
     * @return 批量删除数据源配置是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除数据源配置")
    @Parameter(name = "ids", description = "数据源配置 Id 列表", required = true)
    @PreAuthorize("@ss.hasPermission('infra:data-source-config:delete')")
    public CommonResult<Boolean> deleteDataSourceConfigList(@RequestParam("ids") List<Long> ids) {
        dataSourceConfigService.deleteDataSourceConfigList(ids);
        return success(true);
    }

    /**
     * 获取数据源配置
     *
     * @param id 数据源配置 Id
     * @return 数据源配置
     */
    @GetMapping("/get")
    @Operation(summary = "获取数据源配置")
    @Parameter(name = "id", description = "数据源配置 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('infra:data-source-config:query')")
    public CommonResult<InfraDataSourceConfigRespVO> getDataSourceConfig(@RequestParam("id") Long id) {
        InfraDataSourceConfigDO config = dataSourceConfigService.getDataSourceConfig(id);
        return success(BeanUtils.toBean(config, InfraDataSourceConfigRespVO.class));
    }

    /**
     * 获取数据源配置列表
     *
     * @return 数据源配置列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取数据源配置列表")
    @PreAuthorize("@ss.hasPermission('infra:data-source-config:query')")
    public CommonResult<List<InfraDataSourceConfigRespVO>> getDataSourceConfigList() {
        List<InfraDataSourceConfigDO> list = dataSourceConfigService.getDataSourceConfigList();
        return success(BeanUtils.toBean(list, InfraDataSourceConfigRespVO.class));
    }
}
