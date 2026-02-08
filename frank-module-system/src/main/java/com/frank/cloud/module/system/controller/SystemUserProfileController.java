package com.frank.cloud.module.system.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.datapermission.core.annotation.DataPermission;
import com.frank.cloud.module.system.entity.SystemDeptDO;
import com.frank.cloud.module.system.entity.SystemPostDO;
import com.frank.cloud.module.system.entity.SystemRoleDO;
import com.frank.cloud.module.system.entity.SystemSocialUserDO;
import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.entity.convert.SystemUserConvert;
import com.frank.cloud.module.system.entity.vo.SystemUserProfileRespVO;
import com.frank.cloud.module.system.entity.vo.SystemUserProfileUpdatePasswordReqVO;
import com.frank.cloud.module.system.entity.vo.SystemUserProfileUpdateReqVO;
import com.frank.cloud.module.system.service.SystemDeptService;
import com.frank.cloud.module.system.service.SystemPermissionService;
import com.frank.cloud.module.system.service.SystemPostService;
import com.frank.cloud.module.system.service.SystemRoleService;
import com.frank.cloud.module.system.service.SystemSocialUserService;
import com.frank.cloud.module.system.service.SystemUserService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static com.frank.cloud.module.constants.ErrorCodeConstants.FILE_IS_EMPTY;

@RestController
@RequestMapping("/system/user/profile")
@Validated
@Slf4j
public class SystemUserProfileController {

    @Resource
    private SystemUserService userService;

    @Resource
    private SystemDeptService deptService;

    @Resource
    private SystemPostService postService;

    @Resource
    private SystemRoleService roleService;

    @Resource
    private SystemSocialUserService socialService;

    @Resource
    private SystemPermissionService permissionService;

    /**
     * 获取登录用户信息
     *
     * @return 登录用户信息
     */
    @GetMapping("/get")
    @Operation(summary = "获取登录用户信息")
    @DataPermission(enable = false) // 关闭数据权限，避免只查看自己时，查询不到部门。
    public CommonResult<SystemUserProfileRespVO> getUserProfile() {
        // 获取用户基本信息
        SystemUserDO user = userService.getUser(getLoginUserId());
        // 获取用户角色
        List<SystemRoleDO> userRoles = roleService.getRoleListFromCache(permissionService.getUserRoleIdListByUserId(user.getId()));
        // 获取部门信息
        SystemDeptDO dept = user.getDeptId() != null ? deptService.getDept(user.getDeptId()) : null;
        // 获取岗位信息
        List<SystemPostDO> posts = CollUtil.isNotEmpty(user.getPostIds()) ? postService.getPostList(user.getPostIds()) : null;
        // 获取社交用户信息
        List<SystemSocialUserDO> socialUsers = socialService.getSocialUserList(user.getId(), UserTypeEnum.ADMIN.getValue());
        return success(SystemUserConvert.INSTANCE.convert(user, userRoles, dept, posts, socialUsers));
    }

    /**
     * 修改用户个人信息
     *
     * @param reqVO 修改用户个人信息请求
     * @return 修改用户个人信息是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改用户个人信息")
    public CommonResult<Boolean> updateUserProfile(@Valid @RequestBody SystemUserProfileUpdateReqVO reqVO) {
        userService.updateUserProfile(getLoginUserId(), reqVO);
        return success(true);
    }

    /**
     * 修改用户个人密码
     *
     * @param reqVO 修改用户个人密码请求
     * @return 修改用户个人密码请求是否成功
     */
    @PutMapping("/update-password")
    @Operation(summary = "修改用户个人密码")
    public CommonResult<Boolean> updateUserProfilePassword(@Valid @RequestBody SystemUserProfileUpdatePasswordReqVO reqVO) {
        userService.updateUserPassword(getLoginUserId(), reqVO);
        return success(true);
    }

    /**
     * 上传用户头像
     *
     * @param file 用户头像
     * @return 用户头像 URL
     * @throws Exception Exception
     */
    @RequestMapping(value = "/update-avatar", method = {RequestMethod.POST, RequestMethod.PUT})
    @Operation(summary = "上传用户个人头像")
    public CommonResult<String> updateUserAvatar(@RequestParam("avatarFile") MultipartFile file) throws Exception {
        if (file.isEmpty()) {
            throw exception(FILE_IS_EMPTY);
        }
        String avatar = userService.updateUserAvatar(getLoginUserId(), file.getInputStream());
        return success(avatar);
    }
}
