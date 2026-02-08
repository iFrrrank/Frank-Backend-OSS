package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemSocialClientDO;
import com.frank.cloud.module.system.entity.vo.SystemSocialClientPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemSocialClientRespVO;
import com.frank.cloud.module.system.entity.vo.SystemSocialClientSaveReqVO;
import com.frank.cloud.module.system.service.SystemSocialClientService;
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
import javax.validation.Valid;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/system/social-client")
@Validated
public class SystemSocialClientController {

    @Resource
    private SystemSocialClientService socialClientService;

    /**
     * 创建社交客户端
     *
     * @param createReqVO 创建社交客户端请求
     * @return 社交客户端 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建社交客户端")
    @PreAuthorize("@ss.hasPermission('system:social-client:create')")
    public CommonResult<Long> createSocialClient(@Valid @RequestBody SystemSocialClientSaveReqVO createReqVO) {
        return success(socialClientService.createSocialClient(createReqVO));
    }

    /**
     * 更新社交客户端
     *
     * @param updateReqVO 更新社交客户端请求
     * @return 更新社交客户端是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新社交客户端")
    @PreAuthorize("@ss.hasPermission('system:social-client:update')")
    public CommonResult<Boolean> updateSocialClient(@Valid @RequestBody SystemSocialClientSaveReqVO updateReqVO) {
        socialClientService.updateSocialClient(updateReqVO);
        return success(true);
    }

    /**
     * 删除社交客户端
     *
     * @param id 社交客户端 Id
     * @return 删除社交客户端是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除社交客户端")
    @Parameter(name = "id", description = "社交客户端 Id", required = true)
    @PreAuthorize("@ss.hasPermission('system:social-client:delete')")
    public CommonResult<Boolean> deleteSocialClient(@RequestParam("id") Long id) {
        socialClientService.deleteSocialClient(id);
        return success(true);
    }

    /**
     * 获取社交客户端
     *
     * @param id 社交客户端 Id
     * @return 社交客户端
     */
    @GetMapping("/get")
    @Operation(summary = "获取社交客户端")
    @Parameter(name = "id", description = "社交客户端 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:social-client:query')")
    public CommonResult<SystemSocialClientRespVO> getSocialClient(@RequestParam("id") Long id) {
        SystemSocialClientDO client = socialClientService.getSocialClient(id);
        return success(BeanUtils.toBean(client, SystemSocialClientRespVO.class));
    }

    /**
     * 获取社交客户端分页列表
     *
     * @param pageVO 社交客户端分页请求
     * @return 社交客户端分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取社交客户端分页列表")
    @PreAuthorize("@ss.hasPermission('system:social-client:query')")
    public CommonResult<PageResult<SystemSocialClientRespVO>> getSocialClientPage(@Valid SystemSocialClientPageReqVO pageVO) {
        PageResult<SystemSocialClientDO> pageResult = socialClientService.getSocialClientPage(pageVO);
        return success(BeanUtils.toBean(pageResult, SystemSocialClientRespVO.class));
    }
}
