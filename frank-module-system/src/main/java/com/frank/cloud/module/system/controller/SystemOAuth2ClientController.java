package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemOAuth2ClientDO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2ClientPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2ClientRespVO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2ClientSaveReqVO;
import com.frank.cloud.module.system.service.SystemOAuth2ClientService;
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
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/system/oauth2-client")
@Validated
public class SystemOAuth2ClientController {

    @Resource
    private SystemOAuth2ClientService oAuth2ClientService;

    /**
     * 创建 OAuth2 客户端
     *
     * @param createReqVO 创建 OAuth2 客户端请求
     * @return OAuth2 客户端 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建 OAuth2 客户端")
    @PreAuthorize("@ss.hasPermission('system:oauth2-client:create')")
    public CommonResult<Long> createOAuth2Client(@Valid @RequestBody SystemOAuth2ClientSaveReqVO createReqVO) {
        return success(oAuth2ClientService.createOAuth2Client(createReqVO));
    }

    /**
     * 更新 OAuth2 客户端
     *
     * @param updateReqVO 更新 OAuth2 客户端请求
     * @return 更新 OAuth2 客户端是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新 OAuth2 客户端")
    @PreAuthorize("@ss.hasPermission('system:oauth2-client:update')")
    public CommonResult<Boolean> updateOAuth2Client(@Valid @RequestBody SystemOAuth2ClientSaveReqVO updateReqVO) {
        oAuth2ClientService.updateOAuth2Client(updateReqVO);
        return success(true);
    }

    /**
     * 删除 OAuth2 客户端
     *
     * @param id OAuth2 客户端 Id
     * @return 删除 OAuth2 客户端是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除 OAuth2 客户端")
    @Parameter(name = "id", description = "OAuth2 客户端 Id", required = true)
    @PreAuthorize("@ss.hasPermission('system:oauth2-client:delete')")
    public CommonResult<Boolean> deleteOAuth2Client(@RequestParam("id") Long id) {
        oAuth2ClientService.deleteOAuth2Client(id);
        return success(true);
    }

    /**
     * 批量删除 OAuth2 客户端
     *
     * @param ids OAuth2 客户端 Ids
     * @return 批量删除 OAuth2 客户端是否成功
     */
    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "OAuth2 客户端 Ids", required = true)
    @Operation(summary = "批量删除 OAuth2 客户端")
    @PreAuthorize("@ss.hasPermission('system:oauth2-client:delete')")
    public CommonResult<Boolean> deleteOAuth2ClientList(@RequestParam("ids") List<Long> ids) {
        oAuth2ClientService.deleteOAuth2ClientList(ids);
        return success(true);
    }

    /**
     * 获取 OAuth2 客户端
     *
     * @param id OAuth2 客户端 Id
     * @return OAuth2 客户端
     */
    @GetMapping("/get")
    @Operation(summary = "获取 OAuth2 客户端")
    @Parameter(name = "id", description = "OAuth2 客户端 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:oauth2-client:query')")
    public CommonResult<SystemOAuth2ClientRespVO> getOAuth2Client(@RequestParam("id") Long id) {
        SystemOAuth2ClientDO client = oAuth2ClientService.getOAuth2Client(id);
        return success(BeanUtils.toBean(client, SystemOAuth2ClientRespVO.class));
    }

    /**
     * 获取 OAuth2 客户端分页列表
     *
     * @param pageVO 客户端分页请求
     * @return OAuth2 客户端分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取 OAuth2 客户端分页列表")
    @PreAuthorize("@ss.hasPermission('system:oauth2-client:query')")
    public CommonResult<PageResult<SystemOAuth2ClientRespVO>> getOAuth2ClientPage(@Valid SystemOAuth2ClientPageReqVO pageVO) {
        PageResult<SystemOAuth2ClientDO> pageResult = oAuth2ClientService.getOAuth2ClientPage(pageVO);
        return success(BeanUtils.toBean(pageResult, SystemOAuth2ClientRespVO.class));
    }
}
