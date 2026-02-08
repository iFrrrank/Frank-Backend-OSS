package com.frank.cloud.module.member.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.member.entity.MemberAddressDO;
import com.frank.cloud.module.member.entity.convert.MemberAddressConvert;
import com.frank.cloud.module.member.entity.vo.MemberAddressRespVO;
import com.frank.cloud.module.member.service.MemberAddressService;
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
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 用户收件地址")
@RestController
@RequestMapping("/member/address")
@Validated
public class MemberAddressController {

    @Resource
    private MemberAddressService addressService;

    /**
     * 获取用户收件地址列表
     *
     * @param userId 用户 Id
     * @return 用户收件地址列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取用户收件地址列表")
    @Parameter(name = "userId", description = "用户 Id", required = true)
    @PreAuthorize("@ss.hasPermission('member:user:query')")
    public CommonResult<List<MemberAddressRespVO>> getAddressList(@RequestParam("userId") Long userId) {
        List<MemberAddressDO> list = addressService.getAddressList(userId);
        return success(MemberAddressConvert.INSTANCE.convertList2(list));
    }
}
