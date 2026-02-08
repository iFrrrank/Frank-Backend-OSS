package com.frank.cloud.module.system.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemDeptDO;
import com.frank.cloud.module.system.entity.SystemPostDO;
import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2UserInfoRespVO;
import com.frank.cloud.module.system.entity.vo.SystemOAuth2UserUpdateReqVO;
import com.frank.cloud.module.system.entity.vo.SystemUserProfileUpdateReqVO;
import com.frank.cloud.module.system.service.SystemDeptService;
import com.frank.cloud.module.system.service.SystemPostService;
import com.frank.cloud.module.system.service.SystemUserService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@RestController
@RequestMapping("/system/oauth2/user")
@Validated
@Slf4j
public class SystemOAuth2UserController {

    @Resource
    private SystemUserService userService;

    @Resource
    private SystemDeptService deptService;

    @Resource
    private SystemPostService postService;

    /**
     * 获取用户基本信息
     *
     * @return 用户基本信息
     */
    @GetMapping("/get")
    @Operation(summary = "获取用户基本信息")
    @PreAuthorize("@ss.hasScope('user.read')")
    public CommonResult<SystemOAuth2UserInfoRespVO> getUserInfo() {
        // 获取用户基本信息
        SystemUserDO user = userService.getUser(getLoginUserId());
        SystemOAuth2UserInfoRespVO resp = BeanUtils.toBean(user, SystemOAuth2UserInfoRespVO.class);
        // 获取部门信息
        if (user.getDeptId() != null) {
            SystemDeptDO dept = deptService.getDept(user.getDeptId());
            resp.setDept(BeanUtils.toBean(dept, SystemOAuth2UserInfoRespVO.Dept.class));
        }
        // 获取岗位信息
        if (CollUtil.isNotEmpty(user.getPostIds())) {
            List<SystemPostDO> posts = postService.getPostList(user.getPostIds());
            resp.setPosts(BeanUtils.toBean(posts, SystemOAuth2UserInfoRespVO.Post.class));
        }
        return success(resp);
    }

    /**
     * 更新用户基本信息
     *
     * @param reqVO 更新用户基本信息请求
     * @return 更新用户基本信息是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新用户基本信息")
    @PreAuthorize("@ss.hasScope('user.write')")
    public CommonResult<Boolean> updateUserInfo(@Valid @RequestBody SystemOAuth2UserUpdateReqVO reqVO) {
        // 这里将 SystemUserProfileUpdateReqVO => SystemUserProfileUpdateReqVO 对象，实现接口的复用。
        // 主要是，AdminUserService 没有自己的 BO 对象，所以复用只能这么做
        userService.updateUserProfile(getLoginUserId(), BeanUtils.toBean(reqVO, SystemUserProfileUpdateReqVO.class));
        return success(true);
    }
}
