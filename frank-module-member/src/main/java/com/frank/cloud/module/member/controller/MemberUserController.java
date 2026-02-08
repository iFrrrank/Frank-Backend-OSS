package com.frank.cloud.module.member.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.enums.MemberPointBizTypeEnum;
import com.frank.cloud.module.member.entity.MemberGroupDO;
import com.frank.cloud.module.member.entity.MemberLevelDO;
import com.frank.cloud.module.member.entity.MemberTagDO;
import com.frank.cloud.module.member.entity.MemberUserDO;
import com.frank.cloud.module.member.entity.convert.MemberUserConvert;
import com.frank.cloud.module.member.entity.vo.MemberUserPageReqVO;
import com.frank.cloud.module.member.entity.vo.MemberUserRespVO;
import com.frank.cloud.module.member.entity.vo.MemberUserUpdateLevelReqVO;
import com.frank.cloud.module.member.entity.vo.MemberUserUpdatePointReqVO;
import com.frank.cloud.module.member.entity.vo.MemberUserUpdateReqVO;
import com.frank.cloud.module.member.service.MemberGroupService;
import com.frank.cloud.module.member.service.MemberLevelService;
import com.frank.cloud.module.member.service.MemberPointRecordService;
import com.frank.cloud.module.member.service.MemberTagService;
import com.frank.cloud.module.member.service.MemberUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - 会员用户")
@RestController
@RequestMapping("/member/user")
@Validated
public class MemberUserController {

    @Resource
    private MemberUserService memberUserService;

    @Resource
    private MemberTagService memberTagService;

    @Resource
    private MemberLevelService memberLevelService;

    @Resource
    private MemberGroupService memberGroupService;

    @Resource
    private MemberPointRecordService memberPointRecordService;

    /**
     * 更新会员用户
     *
     * @param updateReqVO 更新会员用户请求
     * @return 更新会员用户是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新会员用户")
    @PreAuthorize("@ss.hasPermission('member:user:update')")
    public CommonResult<Boolean> updateUser(@Valid @RequestBody MemberUserUpdateReqVO updateReqVO) {
        memberUserService.updateUser(updateReqVO);
        return success(true);
    }

    /**
     * 更新会员用户等级
     *
     * @param updateReqVO 更新会员用户等级请求
     * @return 更新会员用户等级是否成功
     */
    @PutMapping("/update-level")
    @Operation(summary = "更新会员用户等级")
    @PreAuthorize("@ss.hasPermission('member:user:update-level')")
    public CommonResult<Boolean> updateUserLevel(@Valid @RequestBody MemberUserUpdateLevelReqVO updateReqVO) {
        memberLevelService.updateUserLevel(updateReqVO);
        return success(true);
    }

    /**
     * 更新会员用户积分
     *
     * @param updateReqVO 更新会员用户积分请求
     * @return 更新会员用户积分是否成功
     */
    @PutMapping("/update-point")
    @Operation(summary = "更新会员用户积分")
    @PreAuthorize("@ss.hasPermission('member:user:update-point')")
    public CommonResult<Boolean> updateUserPoint(@Valid @RequestBody MemberUserUpdatePointReqVO updateReqVO) {
        memberPointRecordService.createPointRecord(updateReqVO.getId(), updateReqVO.getPoint(), MemberPointBizTypeEnum.ADMIN, String.valueOf(getLoginUserId()));
        return success(true);
    }

    /**
     * 获取会员用户
     *
     * @param id 会员用户 Id
     * @return 会员用户
     */
    @GetMapping("/get")
    @Operation(summary = "获取会员用户")
    @Parameter(name = "id", description = "会员用户 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('member:user:query')")
    public CommonResult<MemberUserRespVO> getUser(@RequestParam("id") Long id) {
        MemberUserDO user = memberUserService.getUser(id);
        return success(MemberUserConvert.INSTANCE.convert03(user));
    }

    /**
     * 获取会员用户分页列表
     *
     * @param pageVO 会员用户分页请求
     * @return 会员用户分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取会员用户分页列表")
    @PreAuthorize("@ss.hasPermission('member:user:query')")
    public CommonResult<PageResult<MemberUserRespVO>> getUserPage(@Valid MemberUserPageReqVO pageVO) {
        PageResult<MemberUserDO> pageResult = memberUserService.getUserPage(pageVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty());
        }

        // 处理用户标签返显
        Set<Long> tagIds = pageResult.getList().stream().map(MemberUserDO::getTagIds).filter(Objects::nonNull)
                .flatMap(Collection::stream).collect(Collectors.toSet());
        List<MemberTagDO> tags = memberTagService.getTagList(tagIds);
        // 处理用户级别返显
        List<MemberLevelDO> levels = memberLevelService.getLevelList(convertSet(pageResult.getList(), MemberUserDO::getLevelId));
        // 处理用户分组返显
        List<MemberGroupDO> groups = memberGroupService.getGroupList(convertSet(pageResult.getList(), MemberUserDO::getGroupId));
        return success(MemberUserConvert.INSTANCE.convertPage(pageResult, tags, levels, groups));
    }
}
