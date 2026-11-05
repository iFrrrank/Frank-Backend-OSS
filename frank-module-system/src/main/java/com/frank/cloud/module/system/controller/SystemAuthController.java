package com.frank.cloud.module.system.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.datapermission.core.annotation.DataPermission;
import com.frank.cloud.framework.security.config.SecurityProperties;
import com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils;
import com.frank.cloud.module.enums.LoginLogTypeEnum;
import com.frank.cloud.module.system.entity.SystemMenuDO;
import com.frank.cloud.module.system.entity.SystemRoleDO;
import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.entity.convert.SystemAuthConvert;
import com.frank.cloud.module.system.entity.vo.AuthSmsSendReqVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthLoginReqVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthLoginRespVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthPermissionInfoRespVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthRegisterReqVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthResetPasswordReqVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthSmsLoginReqVO;
import com.frank.cloud.module.system.entity.vo.SystemAuthSocialLoginReqVO;
import com.frank.cloud.module.system.service.SystemAuthService;
import com.frank.cloud.module.system.service.SystemMenuService;
import com.frank.cloud.module.system.service.SystemPermissionService;
import com.frank.cloud.module.system.service.SystemRoleService;
import com.frank.cloud.module.system.service.SystemSocialClientService;
import com.frank.cloud.module.system.service.SystemUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@RestController
@RequestMapping("/system/auth")
@Validated
@Slf4j
public class SystemAuthController {

    @Resource
    private SystemAuthService authService;

    @Resource
    private SystemUserService userService;

    @Resource
    private SystemRoleService roleService;

    @Resource
    private SystemMenuService menuService;

    @Resource
    private SecurityProperties securityProperties;

    @Resource
    private SystemPermissionService permissionService;

    @Resource
    private SystemSocialClientService socialClientService;

    /**
     * 注册用户
     *
     * @param registerReqVO 注册用户请求
     * @return 注册结果
     */
    @PostMapping("/register")
    @PermitAll
    @Operation(summary = "注册用户")
    public CommonResult<SystemAuthLoginRespVO> register(@RequestBody @Valid SystemAuthRegisterReqVO registerReqVO) {
        return success(authService.register(registerReqVO));
    }

    /**
     * 账号密码登录
     *
     * @param reqVO 登录请求
     * @return 登录结果
     */
    @PostMapping("/login")
    @PermitAll
    @Operation(summary = "使用账号密码登录")
    public CommonResult<SystemAuthLoginRespVO> login(@RequestBody @Valid SystemAuthLoginReqVO reqVO) {
        return success(authService.login(reqVO));
    }

    /**
     * 登出系统
     *
     * @param request 登出系统请求
     * @return 登出系统是否成功
     */
    @PostMapping("/logout")
    @PermitAll
    @Operation(summary = "登出系统")
    public CommonResult<Boolean> logout(HttpServletRequest request) {
        String token = SecurityFrameworkUtils.obtainAuthorization(request, securityProperties.getTokenHeader(), securityProperties.getTokenParameter());
        if (StrUtil.isNotBlank(token)) {
            authService.logout(token, LoginLogTypeEnum.LOGOUT_SELF.getType());
        }
        return success(true);
    }

    /**
     * 刷新访问令牌
     *
     * @param refreshToken 刷新令牌
     * @return 登录结果
     */
    @PostMapping("/refresh-token")
    @PermitAll
    @Operation(summary = "刷新令牌")
    @Parameter(name = "refreshToken", description = "刷新令牌", required = true)
    public CommonResult<SystemAuthLoginRespVO> refreshToken(@RequestParam("refreshToken") String refreshToken) {
        return success(authService.refreshToken(refreshToken));
    }

    /**
     * 获取登录用户的权限信息
     *
     * @return 登录用户的权限信息
     */
    @GetMapping("/get-permission-info")
    @DataPermission(enable = false) // 忽略数据权限，避免因为过滤，导致无法查询用户
    @Operation(summary = "获取登录用户的权限信息")
    public CommonResult<SystemAuthPermissionInfoRespVO> getPermissionInfo() {
        // 1.1 获取用户信息
        SystemUserDO user = userService.getUser(getLoginUserId());
        if (user == null) {
            return success(null);
        }

        // 1.2 获取角色列表
        Set<Long> roleIds = permissionService.getUserRoleIdListByUserId(getLoginUserId());
        if (CollUtil.isEmpty(roleIds)) {
            return success(SystemAuthConvert.INSTANCE.convert(user, Collections.emptyList(), Collections.emptyList()));
        }
        List<SystemRoleDO> roles = roleService.getRoleList(roleIds);
        roles.removeIf(role -> !CommonStatusEnum.ENABLE.getStatus().equals(role.getStatus())); // 移除禁用的角色

        // 1.3 获取菜单列表
        Set<Long> menuIds = permissionService.getRoleMenuListByRoleId(convertSet(roles, SystemRoleDO::getId));
        List<SystemMenuDO> menuList = menuService.getMenuList(menuIds);
        menuList = menuService.filterDisableMenus(menuList);

        // 2. 拼接结果返回
        return success(SystemAuthConvert.INSTANCE.convert(user, roles, menuList));
    }

    /**
     * 短信验证码登录
     *
     * @param reqVO 短信验证码登录请求
     * @return 登录结果
     */
    @PostMapping("/sms-login")
    @PermitAll
    @Operation(summary = "使用短信验证码登录")
    public CommonResult<SystemAuthLoginRespVO> smsLogin(@RequestBody @Valid SystemAuthSmsLoginReqVO reqVO) {
        return success(authService.smsLogin(reqVO));
    }

    /**
     * 发送手机验证码
     *
     * @param reqVO 发送手机验证码请求
     * @return 发送是否成功
     */
    @PostMapping("/send-sms-code")
    @PermitAll
    @Operation(summary = "发送手机验证码")
    public CommonResult<Boolean> sendLoginSmsCode(@RequestBody @Valid AuthSmsSendReqVO reqVO) {
        authService.sendSmsCode(reqVO);
        return success(true);
    }

    /**
     * 重置密码
     *
     * @param reqVO 重置密码请求
     * @return 重置密码是否成功
     */
    @PostMapping("/reset-password")
    @PermitAll
    @Operation(summary = "重置密码")
    public CommonResult<Boolean> resetPassword(@RequestBody @Valid SystemAuthResetPasswordReqVO reqVO) {
        authService.resetPassword(reqVO);
        return success(true);
    }

    /**
     * 社交授权的跳转
     *
     * @param type        社交平台的类型
     * @param redirectUri 重定向 URL
     * @return 社交平台的授权 URL
     */
    @GetMapping("/social-auth-redirect")
    @PermitAll
    @Operation(summary = "社交授权的跳转")
    @Parameters({
            @Parameter(name = "type", description = "社交类型", required = true),
            @Parameter(name = "redirectUri", description = "回调路径")
    })
    public CommonResult<String> socialLogin(@RequestParam("type") Integer type, @RequestParam("redirectUri") String redirectUri) {
        return success(socialClientService.getAuthorizeUrl(type, UserTypeEnum.ADMIN.getValue(), redirectUri));
    }

    /**
     * 社交快捷登录
     *
     * @param reqVO 社交快捷登录请求
     * @return 登录结果
     */
    @PostMapping("/social-login")
    @PermitAll
    @Operation(summary = "社交快捷登录，使用 code 授权码", description = "适合未登录的用户，但是社交账号已绑定用户")
    public CommonResult<SystemAuthLoginRespVO> socialQuickLogin(@RequestBody @Valid SystemAuthSocialLoginReqVO reqVO) {
        return success(authService.socialLogin(reqVO));
    }
}
