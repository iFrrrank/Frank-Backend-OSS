package com.frank.cloud.module.bpm.controller;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.UserGroupDO;
import com.frank.cloud.module.bpm.entity.vo.UserGroupPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.UserGroupRespVO;
import com.frank.cloud.module.bpm.entity.vo.UserGroupSaveReqVO;
import com.frank.cloud.module.bpm.service.UserGroupService;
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
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Tag(name = "管理后台 - 用户组")
@RestController
@RequestMapping("/bpm/user-group")
@Validated
public class UserGroupController {

    @Resource
    private UserGroupService userGroupService;

    /**
     * 创建用户组
     *
     * @param createReqVO 创建用户组请求
     * @return 用户组 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建用户组")
    @PreAuthorize("@ss.hasPermission('bpm:user-group:create')")
    public CommonResult<Long> createUserGroup(@Valid @RequestBody UserGroupSaveReqVO createReqVO) {
        return success(userGroupService.createUserGroup(createReqVO));
    }

    /**
     * 更新用户组
     *
     * @param updateReqVO 更新用户组请求
     * @return 更新用户组是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新用户组")
    @PreAuthorize("@ss.hasPermission('bpm:user-group:update')")
    public CommonResult<Boolean> updateUserGroup(@Valid @RequestBody UserGroupSaveReqVO updateReqVO) {
        userGroupService.updateUserGroup(updateReqVO);
        return success(true);
    }

    /**
     * 删除用户组
     *
     * @param id 用户组 Id
     * @return 删除用户组是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除用户组")
    @Parameter(name = "id", description = "用户组 Id", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:user-group:delete')")
    public CommonResult<Boolean> deleteUserGroup(@RequestParam("id") Long id) {
        userGroupService.deleteUserGroup(id);
        return success(true);
    }

    /**
     * 获取用户组
     *
     * @param id 用户组 Id
     * @return 用户组
     */
    @GetMapping("/get")
    @Operation(summary = "获取用户组")
    @Parameter(name = "id", description = "用户组 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('bpm:user-group:query')")
    public CommonResult<UserGroupRespVO> getUserGroup(@RequestParam("id") Long id) {
        UserGroupDO userGroup = userGroupService.getUserGroup(id);
        return success(BeanUtils.toBean(userGroup, UserGroupRespVO.class));
    }

    /**
     * 获取用户组分页列表
     *
     * @param pageVO 用户组分页请求
     * @return 用户组分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取用户组分页列表")
    @PreAuthorize("@ss.hasPermission('bpm:user-group:query')")
    public CommonResult<PageResult<UserGroupRespVO>> getUserGroupPage(@Valid UserGroupPageReqVO pageVO) {
        PageResult<UserGroupDO> pageResult = userGroupService.getUserGroupPage(pageVO);
        return success(BeanUtils.toBean(pageResult, UserGroupRespVO.class));
    }

    /**
     * 获取用户组精简信息列表
     *
     * @return 用户组精简信息列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取用户组精简信息列表", description = "只包含被开启的用户组，主要用于前端的下拉选项")
    public CommonResult<List<UserGroupRespVO>> getUserGroupSimpleList() {
        List<UserGroupDO> list = userGroupService.getUserGroupListByStatus(CommonStatusEnum.ENABLE.getStatus());
        return success(convertList(list, group -> new UserGroupRespVO().setId(group.getId()).setName(group.getName())));
    }
}
