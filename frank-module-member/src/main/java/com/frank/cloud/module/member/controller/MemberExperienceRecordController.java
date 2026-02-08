package com.frank.cloud.module.member.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.member.entity.MemberExperienceRecordDO;
import com.frank.cloud.module.member.entity.convert.MemberExperienceRecordConvert;
import com.frank.cloud.module.member.entity.vo.MemberExperienceRecordPageReqVO;
import com.frank.cloud.module.member.entity.vo.MemberExperienceRecordRespVO;
import com.frank.cloud.module.member.service.MemberExperienceRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 会员经验记录")
@RestController
@RequestMapping("/member/experience-record")
@Validated
public class MemberExperienceRecordController {

    @Resource
    private MemberExperienceRecordService experienceLogService;

    /**
     * 获取会员经验记录
     *
     * @param id 经验记录 Id
     * @return 会员经验记录
     */
    @GetMapping("/get")
    @Operation(summary = "获取会员经验记录")
    @Parameter(name = "id", description = "经验记录 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('member:experience-record:query')")
    public CommonResult<MemberExperienceRecordRespVO> getExperienceRecord(@RequestParam("id") Long id) {
        MemberExperienceRecordDO experienceLog = experienceLogService.getExperienceRecord(id);
        return success(MemberExperienceRecordConvert.INSTANCE.convert(experienceLog));
    }

    /**
     * 获取会员经验记录分页列表
     *
     * @param pageVO 会员经验记录分页请求
     * @return 会员经验记录分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取会员经验记录分页列表")
    @PreAuthorize("@ss.hasPermission('member:experience-record:query')")
    public CommonResult<PageResult<MemberExperienceRecordRespVO>> getExperienceRecordPage(@Valid MemberExperienceRecordPageReqVO pageVO) {
        PageResult<MemberExperienceRecordDO> pageResult = experienceLogService.getExperienceRecordPage(pageVO);
        return success(MemberExperienceRecordConvert.INSTANCE.convertPage(pageResult));
    }
}
