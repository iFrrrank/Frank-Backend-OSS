package com.frank.cloud.module.infra.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.infra.entity.InfraFileConfigDO;
import com.frank.cloud.module.infra.entity.vo.InfraFileConfigPageReqVO;
import com.frank.cloud.module.infra.entity.vo.InfraFileConfigRespVO;
import com.frank.cloud.module.infra.entity.vo.InfraFileConfigSaveReqVO;
import com.frank.cloud.module.infra.service.InfraFileConfigService;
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

@Tag(name = "管理后台 - 文件配置")
@RestController
@RequestMapping("/infra/file-config")
@Validated
public class InfraFileConfigController {

    @Resource
    private InfraFileConfigService fileConfigService;

    /**
     * 创建文件配置
     *
     * @param createReqVO 创建文件配置请求
     * @return 文件配置
     */
    @PostMapping("/create")
    @Operation(summary = "创建文件配置")
    @PreAuthorize("@ss.hasPermission('infra:file-config:create')")
    public CommonResult<Long> createFileConfig(@Valid @RequestBody InfraFileConfigSaveReqVO createReqVO) {
        return success(fileConfigService.createFileConfig(createReqVO));
    }

    /**
     * 更新文件配置
     *
     * @param updateReqVO 更新文件配置请求
     * @return 更新文件配置是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新文件配置")
    @PreAuthorize("@ss.hasPermission('infra:file-config:update')")
    public CommonResult<Boolean> updateFileConfig(@Valid @RequestBody InfraFileConfigSaveReqVO updateReqVO) {
        fileConfigService.updateFileConfig(updateReqVO);
        return success(true);
    }

    /**
     * 更新文件配置为 Master
     *
     * @param id 文件配置 Id
     * @return 更新文件配置为 Master 是否成功
     */
    @PutMapping("/update-master")
    @Operation(summary = "更新文件配置为 Master")
    @PreAuthorize("@ss.hasPermission('infra:file-config:update')")
    public CommonResult<Boolean> updateFileConfigMaster(@RequestParam("id") Long id) {
        fileConfigService.updateFileConfigMaster(id);
        return success(true);
    }

    /**
     * 删除文件配置
     *
     * @param id 文件配置 Id
     * @return 删除文件配置是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除文件配置")
    @Parameter(name = "id", description = "文件配置 Id", required = true)
    @PreAuthorize("@ss.hasPermission('infra:file-config:delete')")
    public CommonResult<Boolean> deleteFileConfig(@RequestParam("id") Long id) {
        fileConfigService.deleteFileConfig(id);
        return success(true);
    }

    /**
     * 批量删除文件配置
     *
     * @param ids 文件配置 Ids 列表
     * @return 批量删除文件配置是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除文件配置")
    @Parameter(name = "ids", description = "文件配置 Ids 列表", required = true)
    @PreAuthorize("@ss.hasPermission('infra:file-config:delete')")
    public CommonResult<Boolean> deleteFileConfigList(@RequestParam("ids") List<Long> ids) {
        fileConfigService.deleteFileConfigList(ids);
        return success(true);
    }

    /**
     * 获取文件配置
     *
     * @param id 文件配置 Id
     * @return 文件配置
     */
    @GetMapping("/get")
    @Operation(summary = "获取文件配置")
    @Parameter(name = "id", description = "文件配置 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('infra:file-config:query')")
    public CommonResult<InfraFileConfigRespVO> getFileConfig(@RequestParam("id") Long id) {
        InfraFileConfigDO config = fileConfigService.getFileConfig(id);
        return success(BeanUtils.toBean(config, InfraFileConfigRespVO.class));
    }

    /**
     * 获取文件配置分页列表
     *
     * @param pageReqVO 文件配置分页请求
     * @return 文件配置分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取文件配置分页列表")
    @PreAuthorize("@ss.hasPermission('infra:file-config:query')")
    public CommonResult<PageResult<InfraFileConfigRespVO>> getFileConfigPage(@Valid InfraFileConfigPageReqVO pageReqVO) {
        PageResult<InfraFileConfigDO> pageResult = fileConfigService.getFileConfigPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, InfraFileConfigRespVO.class));
    }

    /**
     * 测试文件配置是否正确
     *
     * @param id 文件配置 Id
     * @return 文件路径 URL
     * @throws Exception 异常
     */
    @GetMapping("/test")
    @Operation(summary = "测试文件配置是否正确")
    @PreAuthorize("@ss.hasPermission('infra:file-config:query')")
    public CommonResult<String> testFileConfig(@RequestParam("id") Long id) throws Exception {
        String url = fileConfigService.testFileConfig(id);
        return success(url);
    }
}
