package com.frank.cloud.module.system.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.datapermission.core.annotation.DataPermission;
import com.frank.cloud.module.system.entity.DeptDO;
import com.frank.cloud.module.system.entity.PostDO;
import com.frank.cloud.module.system.entity.RoleDO;
import com.frank.cloud.module.system.entity.SocialUserDO;
import com.frank.cloud.module.system.entity.UserDO;
import com.frank.cloud.module.system.entity.convert.UserConvert;
import com.frank.cloud.module.system.entity.vo.UserProfileRespVO;
import com.frank.cloud.module.system.entity.vo.UserProfileUpdatePasswordReqVO;
import com.frank.cloud.module.system.entity.vo.UserProfileUpdateReqVO;
import com.frank.cloud.module.system.service.DeptService;
import com.frank.cloud.module.system.service.PermissionService;
import com.frank.cloud.module.system.service.PostService;
import com.frank.cloud.module.system.service.RoleService;
import com.frank.cloud.module.system.service.SocialUserService;
import com.frank.cloud.module.system.service.UserService;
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
public class UserProfileController {

    @Resource
    private UserService userService;

    @Resource
    private DeptService deptService;

    @Resource
    private PostService postService;

    @Resource
    private RoleService roleService;

    @Resource
    private SocialUserService socialService;

    @Resource
    private PermissionService permissionService;

    /**
     * 获取登录用户信息
     *
     * @return 登录用户信息
     */
    @GetMapping("/get")
    @Operation(summary = "获取登录用户信息")
    @DataPermission(enable = false) // 关闭数据权限，避免只查看自己时，查询不到部门。
    public CommonResult<UserProfileRespVO> getUserProfile() {
        // 获取用户基本信息
        UserDO user = userService.getUser(getLoginUserId());
        // 获取用户角色
        List<RoleDO> userRoles = roleService.getRoleListFromCache(permissionService.getUserRoleIdListByUserId(user.getId()));
        // 获取部门信息
        DeptDO dept = user.getDeptId() != null ? deptService.getDept(user.getDeptId()) : null;
        // 获取岗位信息
        List<PostDO> posts = CollUtil.isNotEmpty(user.getPostIds()) ? postService.getPostList(user.getPostIds()) : null;
        // 获取社交用户信息
        List<SocialUserDO> socialUsers = socialService.getSocialUserList(user.getId(), UserTypeEnum.ADMIN.getValue());
        return success(UserConvert.INSTANCE.convert(user, userRoles, dept, posts, socialUsers));
    }

    /**
     * 修改用户个人信息
     *
     * @param reqVO 修改用户个人信息请求
     * @return 修改用户个人信息是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改用户个人信息")
    public CommonResult<Boolean> updateUserProfile(@Valid @RequestBody UserProfileUpdateReqVO reqVO) {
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
    public CommonResult<Boolean> updateUserProfilePassword(@Valid @RequestBody UserProfileUpdatePasswordReqVO reqVO) {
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
