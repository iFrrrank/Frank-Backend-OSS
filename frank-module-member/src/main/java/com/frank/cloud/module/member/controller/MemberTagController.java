package com.frank.cloud.module.member.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberTagDO;
import com.frank.cloud.module.member.entity.convert.MemberTagConvert;
import com.frank.cloud.module.member.entity.vo.MemberTagCreateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberTagPageReqVO;
import com.frank.cloud.module.member.entity.vo.MemberTagRespVO;
import com.frank.cloud.module.member.entity.vo.MemberTagUpdateReqVO;
import com.frank.cloud.module.member.service.MemberTagService;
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
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 会员标签")
@RestController
@RequestMapping("/member/tag")
@Validated
public class MemberTagController {

    @Resource
    private MemberTagService tagService;

    /**
     * 创建会员标签
     *
     * @param createReqVO 创建会员标签请求
     * @return 会员标签 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建会员标签")
    @PreAuthorize("@ss.hasPermission('member:tag:create')")
    public CommonResult<Long> createTag(@Valid @RequestBody MemberTagCreateReqVO createReqVO) {
        return success(tagService.createTag(createReqVO));
    }

    /**
     * 更新会员标签
     *
     * @param updateReqVO 更新会员标签请求
     * @return 更新会员标签是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新会员标签")
    @PreAuthorize("@ss.hasPermission('member:tag:update')")
    public CommonResult<Boolean> updateTag(@Valid @RequestBody MemberTagUpdateReqVO updateReqVO) {
        tagService.updateTag(updateReqVO);
        return success(true);
    }

    /**
     * 删除会员标签
     *
     * @param id 会员标签 Id
     * @return 删除会员标签是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除会员标签")
    @Parameter(name = "id", description = "会员标签 Id", required = true)
    @PreAuthorize("@ss.hasPermission('member:tag:delete')")
    public CommonResult<Boolean> deleteTag(@RequestParam("id") Long id) {
        tagService.deleteTag(id);
        return success(true);
    }

    /**
     * 获取会员标签
     *
     * @param id 会员标签 Id
     * @return 会员标签
     */
    @GetMapping("/get")
    @Operation(summary = "获取会员标签")
    @Parameter(name = "id", description = "会员标签 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('member:tag:query')")
    public CommonResult<MemberTagRespVO> getMemberTag(@RequestParam("id") Long id) {
        MemberTagDO tag = tagService.getTag(id);
        return success(MemberTagConvert.INSTANCE.convert(tag));
    }

    /**
     * 获取会员标签精简信息列表
     *
     * @return 会员标签精简信息列表
     */
    @GetMapping("/list-all-simple")
    @Operation(summary = "获取会员标签精简信息列表", description = "只包含被开启的会员标签，主要用于前端的下拉选项")
    public CommonResult<List<MemberTagRespVO>> getSimpleTagList() {
        // 获用户列表，只要开启状态的
        List<MemberTagDO> list = tagService.getTagList();
        // 排序后，返回给前端
        return success(MemberTagConvert.INSTANCE.convertList(list));
    }

    /**
     * 获取会员标签列表
     *
     * @param ids 会员标签 Ids
     * @return 会员标签列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取会员标签列表")
    @Parameter(name = "ids", description = "会员标签 Ids", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('member:tag:query')")
    public CommonResult<List<MemberTagRespVO>> getMemberTagList(@RequestParam("ids") Collection<Long> ids) {
        List<MemberTagDO> list = tagService.getTagList(ids);
        return success(MemberTagConvert.INSTANCE.convertList(list));
    }

    /**
     * 获取会员标签分页列表
     *
     * @param pageVO 会员标签分页请求
     * @return 会员标签分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取会员标签分页列表")
    @PreAuthorize("@ss.hasPermission('member:tag:query')")
    public CommonResult<PageResult<MemberTagRespVO>> getTagPage(@Valid MemberTagPageReqVO pageVO) {
        PageResult<MemberTagDO> pageResult = tagService.getTagPage(pageVO);
        return success(MemberTagConvert.INSTANCE.convertPage(pageResult));
    }
}
