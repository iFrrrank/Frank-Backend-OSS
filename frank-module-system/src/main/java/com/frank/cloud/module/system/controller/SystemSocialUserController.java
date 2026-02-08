package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemSocialUserDO;
import com.frank.cloud.module.system.entity.convert.SystemSocialUserConvert;
import com.frank.cloud.module.system.entity.vo.SystemSocialUserBindReqVO;
import com.frank.cloud.module.system.entity.vo.SystemSocialUserPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemSocialUserRespVO;
import com.frank.cloud.module.system.entity.vo.SystemSocialUserUnbindReqVO;
import com.frank.cloud.module.system.service.SystemSocialUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@RestController
@RequestMapping("/system/social-user")
@Validated
public class SystemSocialUserController {

    @Resource
    private SystemSocialUserService socialUserService;

    /**
     * 社交绑定，使用 code 授权码
     *
     * @param reqVO 社交绑定请求
     * @return 社交绑定是否成功
     */
    @PostMapping("/bind")
    @Operation(summary = "社交绑定，使用 code 授权码")
    public CommonResult<Boolean> socialBind(@RequestBody @Valid SystemSocialUserBindReqVO reqVO) {
        socialUserService.bindSocialUser(SystemSocialUserConvert.INSTANCE.convert(getLoginUserId(), UserTypeEnum.ADMIN.getValue(), reqVO));
        return success(true);
    }

    /**
     * 取消社交绑定
     *
     * @param reqVO 取消社交绑定请求
     * @return 取消社交绑定是否成功
     */
    @DeleteMapping("/unbind")
    @Operation(summary = "取消社交绑定")
    public CommonResult<Boolean> socialUnbind(@RequestBody SystemSocialUserUnbindReqVO reqVO) {
        socialUserService.unbindSocialUser(getLoginUserId(), UserTypeEnum.ADMIN.getValue(), reqVO.getType(), reqVO.getOpenid());
        return success(true);
    }

    /**
     * 获取社交用户
     *
     * @param id 社交用户 Id
     * @return 社交用户
     */
    @GetMapping("/get")
    @Operation(summary = "获取社交用户")
    @Parameter(name = "id", description = "社交用户 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:social-user:query')")
    public CommonResult<SystemSocialUserRespVO> getSocialUser(@RequestParam("id") Long id) {
        SystemSocialUserDO socialUser = socialUserService.getSocialUser(id);
        return success(BeanUtils.toBean(socialUser, SystemSocialUserRespVO.class));
    }

    /**
     * 获取社交用户分页列表
     *
     * @param pageVO 社交用户分页请求
     * @return 社交用户分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取社交用户分页列表")
    @PreAuthorize("@ss.hasPermission('system:social-user:query')")
    public CommonResult<PageResult<SystemSocialUserRespVO>> getSocialUserPage(@Valid SystemSocialUserPageReqVO pageVO) {
        PageResult<SystemSocialUserDO> pageResult = socialUserService.getSocialUserPage(pageVO);
        return success(BeanUtils.toBean(pageResult, SystemSocialUserRespVO.class));
    }
}
