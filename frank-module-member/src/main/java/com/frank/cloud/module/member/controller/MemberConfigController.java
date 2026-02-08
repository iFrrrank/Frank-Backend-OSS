package com.frank.cloud.module.member.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.member.entity.MemberConfigDO;
import com.frank.cloud.module.member.entity.convert.MemberConfigConvert;
import com.frank.cloud.module.member.entity.vo.MemberConfigRespVO;
import com.frank.cloud.module.member.entity.vo.MemberConfigSaveReqVO;
import com.frank.cloud.module.member.service.MemberConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 会员设置")
@RestController
@RequestMapping("/member/config")
@Validated
public class MemberConfigController {

    @Resource
    private MemberConfigService memberConfigService;

    /**
     * 保存会员配置
     *
     * @param saveReqVO 保存会员配置请求
     * @return 会员配置 Id
     */
    @PutMapping("/save")
    @Operation(summary = "保存会员配置")
    @PreAuthorize("@ss.hasPermission('member:config:save')")
    public CommonResult<Boolean> saveConfig(@Valid @RequestBody MemberConfigSaveReqVO saveReqVO) {
        memberConfigService.saveConfig(saveReqVO);
        return success(true);
    }

    /**
     * 获取会员配置
     *
     * @return 会员配置
     */
    @GetMapping("/get")
    @Operation(summary = "获取会员配置")
    @PreAuthorize("@ss.hasPermission('member:config:query')")
    public CommonResult<MemberConfigRespVO> getConfig() {
        MemberConfigDO config = memberConfigService.getConfig();
        return success(MemberConfigConvert.INSTANCE.convert(config));
    }
}
