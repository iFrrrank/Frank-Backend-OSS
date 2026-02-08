package com.frank.cloud.module.member.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.member.entity.MemberLevelDO;
import com.frank.cloud.module.member.entity.convert.MemberLevelConvert;
import com.frank.cloud.module.member.entity.vo.MemberLevelCreateReqVO;
import com.frank.cloud.module.member.entity.vo.MemberLevelListReqVO;
import com.frank.cloud.module.member.entity.vo.MemberLevelRespVO;
import com.frank.cloud.module.member.entity.vo.MemberLevelSimpleRespVO;
import com.frank.cloud.module.member.entity.vo.MemberLevelUpdateReqVO;
import com.frank.cloud.module.member.service.MemberLevelService;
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

@Tag(name = "管理后台 - 会员等级")
@RestController
@RequestMapping("/member/level")
@Validated
public class MemberLevelController {

    @Resource
    private MemberLevelService levelService;

    /**
     * 创建会员等级
     *
     * @param createReqVO 创建会员等级请求
     * @return 会员等级 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建会员等级")
    @PreAuthorize("@ss.hasPermission('member:level:create')")
    public CommonResult<Long> createLevel(@Valid @RequestBody MemberLevelCreateReqVO createReqVO) {
        return success(levelService.createLevel(createReqVO));
    }

    /**
     * 更新会员等级
     *
     * @param updateReqVO 更新会员等级请求
     * @return 更新会员等级是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新会员等级")
    @PreAuthorize("@ss.hasPermission('member:level:update')")
    public CommonResult<Boolean> updateLevel(@Valid @RequestBody MemberLevelUpdateReqVO updateReqVO) {
        levelService.updateLevel(updateReqVO);
        return success(true);
    }

    /**
     * 删除会员等级
     *
     * @param id 会员等级 Id
     * @return 删除会员等级是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除会员等级")
    @Parameter(name = "id", description = "会员等级 Id", required = true)
    @PreAuthorize("@ss.hasPermission('member:level:delete')")
    public CommonResult<Boolean> deleteLevel(@RequestParam("id") Long id) {
        levelService.deleteLevel(id);
        return success(true);
    }

    /**
     * 获取会员等级
     *
     * @param id 会员等级 Id
     * @return 会员等级
     */
    @GetMapping("/get")
    @Operation(summary = "获取会员等级")
    @Parameter(name = "id", description = "会员等级 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('member:level:query')")
    public CommonResult<MemberLevelRespVO> getLevel(@RequestParam("id") Long id) {
        MemberLevelDO level = levelService.getLevel(id);
        return success(MemberLevelConvert.INSTANCE.convert(level));
    }

    /**
     * 获取会员等级精简信息列表
     *
     * @return 会员等级精简信息列表
     */
    @GetMapping("/list-all-simple")
    @Operation(summary = "获取会员等级精简信息列表", description = "只包含被开启的会员等级，主要用于前端的下拉选项")
    public CommonResult<List<MemberLevelSimpleRespVO>> getSimpleLevelList() {
        // 获取用户列表，只要开启状态的
        List<MemberLevelDO> list = levelService.getEnableLevelList();
        // 排序后，返回给前端
        return success(MemberLevelConvert.INSTANCE.convertSimpleList(list));
    }

    /**
     * 获取会员等级列表
     *
     * @param listReqVO 获取会员等级列表请求
     * @return 会员等级列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取会员等级列表")
    @PreAuthorize("@ss.hasPermission('member:level:query')")
    public CommonResult<List<MemberLevelRespVO>> getLevelList(@Valid MemberLevelListReqVO listReqVO) {
        List<MemberLevelDO> result = levelService.getLevelList(listReqVO);
        return success(MemberLevelConvert.INSTANCE.convertList(result));
    }
}
