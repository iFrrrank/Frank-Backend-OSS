package com.frank.cloud.module.member.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberGroupDO;
import com.frank.cloud.module.member.entity.convert.MemberGroupConvert;
import com.frank.cloud.module.member.entity.vo.MemberGroupCreateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberGroupPageReqVO;
import com.frank.cloud.module.member.entity.vo.MemberGroupRespVO;
import com.frank.cloud.module.member.entity.vo.MemberGroupSimpleRespVO;
import com.frank.cloud.module.member.entity.vo.MemberGroupUpdateReqVO;
import com.frank.cloud.module.member.service.MemberGroupService;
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

@Tag(name = "管理后台 - 用户分组")
@RestController
@RequestMapping("/member/group")
@Validated
public class MemberGroupController {

    @Resource
    private MemberGroupService groupService;

    /**
     * 创建用户分组
     *
     * @param createReqVO 创建用户分组请求
     * @return 用户分组 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建用户分组")
    @PreAuthorize("@ss.hasPermission('member:group:create')")
    public CommonResult<Long> createGroup(@Valid @RequestBody MemberGroupCreateReqVO createReqVO) {
        return success(groupService.createGroup(createReqVO));
    }

    /**
     * 更新用户分组
     *
     * @param updateReqVO 更新用户分组请求
     * @return 更新用户分组是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新用户分组")
    @PreAuthorize("@ss.hasPermission('member:group:update')")
    public CommonResult<Boolean> updateGroup(@Valid @RequestBody MemberGroupUpdateReqVO updateReqVO) {
        groupService.updateGroup(updateReqVO);
        return success(true);
    }

    /**
     * 删除用户分组
     *
     * @param id 用户分组 Id
     * @return 删除用户分组是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除用户分组")
    @Parameter(name = "id", description = "用户分组 Id", required = true)
    @PreAuthorize("@ss.hasPermission('member:group:delete')")
    public CommonResult<Boolean> deleteGroup(@RequestParam("id") Long id) {
        groupService.deleteGroup(id);
        return success(true);
    }

    /**
     * 获取用户分组
     *
     * @param id 用户分组 Id
     * @return 用户分组
     */
    @GetMapping("/get")
    @Operation(summary = "获取用户分组")
    @Parameter(name = "id", description = "用户分组 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('member:group:query')")
    public CommonResult<MemberGroupRespVO> getGroup(@RequestParam("id") Long id) {
        MemberGroupDO group = groupService.getGroup(id);
        return success(MemberGroupConvert.INSTANCE.convert(group));
    }

    /**
     * 获取会员分组精简信息列表
     *
     * @return 会员分组精简信息列表
     */
    @GetMapping("/list-all-simple")
    @Operation(summary = "获取会员分组精简信息列表", description = "只包含被开启的会员分组，主要用于前端的下拉选项")
    public CommonResult<List<MemberGroupSimpleRespVO>> getSimpleGroupList() {
        // 获取用户列表，只要开启状态的
        List<MemberGroupDO> list = groupService.getEnableGroupList();
        return success(MemberGroupConvert.INSTANCE.convertSimpleList(list));
    }

    /**
     * 获取用户分组分页列表
     *
     * @param pageVO 用户分组分页请求
     * @return 用户分组分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取用户分组分页列表")
    @PreAuthorize("@ss.hasPermission('member:group:query')")
    public CommonResult<PageResult<MemberGroupRespVO>> getGroupPage(@Valid MemberGroupPageReqVO pageVO) {
        PageResult<MemberGroupDO> pageResult = groupService.getGroupPage(pageVO);
        return success(MemberGroupConvert.INSTANCE.convertPage(pageResult));
    }
}
