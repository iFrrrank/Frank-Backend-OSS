package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemSmsChannelDO;
import com.frank.cloud.module.system.entity.vo.SystemSmsChannelPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemSmsChannelRespVO;
import com.frank.cloud.module.system.entity.vo.SystemSmsChannelSaveReqVO;
import com.frank.cloud.module.system.entity.vo.SystemSmsChannelSimpleRespVO;
import com.frank.cloud.module.system.service.SystemSmsChannelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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
import java.util.Comparator;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/system/sms-channel")
@Validated
public class SystemSmsChannelController {

    @Resource
    private SystemSmsChannelService smsChannelService;

    /**
     * 创建短信渠道
     *
     * @param createReqVO 创建短信渠道请求
     * @return 短信渠道 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建短信渠道")
    @PreAuthorize("@ss.hasPermission('system:sms-channel:create')")
    public CommonResult<Long> createSmsChannel(@Valid @RequestBody SystemSmsChannelSaveReqVO createReqVO) {
        return success(smsChannelService.createSmsChannel(createReqVO));
    }

    /**
     * 更新短信渠道
     *
     * @param updateReqVO 更新短信渠道请求
     * @return 更新短信渠道是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新短信渠道")
    @PreAuthorize("@ss.hasPermission('system:sms-channel:update')")
    public CommonResult<Boolean> updateSmsChannel(@Valid @RequestBody SystemSmsChannelSaveReqVO updateReqVO) {
        smsChannelService.updateSmsChannel(updateReqVO);
        return success(true);
    }

    /**
     * 删除短信渠道
     *
     * @param id 短信渠道 Id
     * @return 删除短信渠道是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除短信渠道")
    @Parameter(name = "id", description = "短信渠道 Id", required = true)
    @PreAuthorize("@ss.hasPermission('system:sms-channel:delete')")
    public CommonResult<Boolean> deleteSmsChannel(@RequestParam("id") Long id) {
        smsChannelService.deleteSmsChannel(id);
        return success(true);
    }

    /**
     * 批量删除短信渠道
     *
     * @param ids 短信渠道 Ids
     * @return 删除短信渠道是否成功
     */
    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "短信渠道 Ids", required = true)
    @Operation(summary = "批量删除短信渠道")
    @PreAuthorize("@ss.hasPermission('system:sms-channel:delete')")
    public CommonResult<Boolean> deleteSmsChannelList(@RequestParam("ids") List<Long> ids) {
        smsChannelService.deleteSmsChannelList(ids);
        return success(true);
    }

    /**
     * 获取短信渠道
     *
     * @param id 短信渠道 Id
     * @return 短信渠道
     */
    @GetMapping("/get")
    @Operation(summary = "获取短信渠道")
    @Parameter(name = "id", description = "短信渠道 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:sms-channel:query')")
    public CommonResult<SystemSmsChannelRespVO> getSmsChannel(@RequestParam("id") Long id) {
        SystemSmsChannelDO channel = smsChannelService.getSmsChannel(id);
        return success(BeanUtils.toBean(channel, SystemSmsChannelRespVO.class));
    }

    /**
     * 获取短信渠道分页列表
     *
     * @param pageVO 短信渠道分页请求
     * @return 短信渠道分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取短信渠道分页列表")
    @PreAuthorize("@ss.hasPermission('system:sms-channel:query')")
    public CommonResult<PageResult<SystemSmsChannelRespVO>> getSmsChannelPage(@Valid SystemSmsChannelPageReqVO pageVO) {
        PageResult<SystemSmsChannelDO> pageResult = smsChannelService.getSmsChannelPage(pageVO);
        return success(BeanUtils.toBean(pageResult, SystemSmsChannelRespVO.class));
    }

    /**
     * 获取短信渠道精简列表
     *
     * @return 短信渠道精简列表
     */
    @GetMapping({"/list-all-simple", "/simple-list"})
    @Operation(summary = "获取短信渠道精简列表", description = "包含被禁用的短信渠道")
    public CommonResult<List<SystemSmsChannelSimpleRespVO>> getSimpleSmsChannelList() {
        List<SystemSmsChannelDO> list = smsChannelService.getSmsChannelList();
        list.sort(Comparator.comparing(SystemSmsChannelDO::getId));
        return success(BeanUtils.toBean(list, SystemSmsChannelSimpleRespVO.class));
    }
}
