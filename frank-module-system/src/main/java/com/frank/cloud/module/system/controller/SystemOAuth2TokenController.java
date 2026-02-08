package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.LoginLogTypeEnum;
import com.frank.cloud.module.system.entity.SystemOAuth2AccessTokenDO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2AccessTokenPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2AccessTokenRespVO;
import com.frank.cloud.module.system.service.SystemAuthService;
import com.frank.cloud.module.system.service.SystemOAuth2TokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/system/oauth2-token")
public class SystemOAuth2TokenController {

    @Resource
    private SystemOAuth2TokenService oauth2TokenService;

    @Resource
    private SystemAuthService authService;

    /**
     * 获取访问令牌分页列表
     *
     * @param reqVO 分页请求
     * @return 访问令牌分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取访问令牌分页列表", description = "只返回有效期内的")
    @PreAuthorize("@ss.hasPermission('system:oauth2-token:page')")
    public CommonResult<PageResult<SystemOAuth2AccessTokenRespVO>> getAccessTokenPage(@Valid SystemOAuth2AccessTokenPageReqVO reqVO) {
        PageResult<SystemOAuth2AccessTokenDO> pageResult = oauth2TokenService.getAccessTokenPage(reqVO);
        return success(BeanUtils.toBean(pageResult, SystemOAuth2AccessTokenRespVO.class));
    }

    /**
     * 删除访问令牌
     *
     * @param accessToken 访问令牌
     * @return 删除访问令牌是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除访问令牌")
    @Parameter(name = "accessToken", description = "访问令牌", required = true, example = "3xBe8yPTemT4CokF")
    @PreAuthorize("@ss.hasPermission('system:oauth2-token:delete')")
    public CommonResult<Boolean> deleteAccessToken(@RequestParam("accessToken") String accessToken) {
        authService.logout(accessToken, LoginLogTypeEnum.LOGOUT_DELETE.getType());
        return success(true);
    }
}
