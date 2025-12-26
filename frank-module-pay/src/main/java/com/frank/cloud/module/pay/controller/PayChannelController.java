package com.frank.cloud.module.pay.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.pay.entity.PayChannelDO;
import com.frank.cloud.module.pay.entity.convert.PayChannelConvert;
import com.frank.cloud.module.pay.entity.vo.PayChannelCreateReqVO;
import com.frank.cloud.module.pay.entity.vo.PayChannelRespVO;
import com.frank.cloud.module.pay.entity.vo.PayChannelUpdateReqVO;
import com.frank.cloud.module.pay.service.PayChannelService;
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
import java.util.Set;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - 支付渠道")
@RestController
@RequestMapping("/pay/channel")
@Validated
public class PayChannelController {

    @Resource
    private PayChannelService channelService;

    /**
     * 创建支付渠道
     *
     * @param createReqVO 创建支付渠道请求
     * @return 支付渠道 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建支付渠道")
    @PreAuthorize("@ss.hasPermission('pay:channel:create')")
    public CommonResult<Long> createChannel(@Valid @RequestBody PayChannelCreateReqVO createReqVO) {
        return success(channelService.createChannel(createReqVO));
    }

    /**
     * 更新支付渠道
     *
     * @param updateReqVO 更新支付渠道请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新支付渠道")
    @PreAuthorize("@ss.hasPermission('pay:channel:update')")
    public CommonResult<Boolean> updateChannel(@Valid @RequestBody PayChannelUpdateReqVO updateReqVO) {
        channelService.updateChannel(updateReqVO);
        return success(true);
    }

    /**
     * 删除支付渠道
     *
     * @param id 支付渠道 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除支付渠道")
    @Parameter(name = "id", description = "支付渠道 Id", required = true)
    @PreAuthorize("@ss.hasPermission('pay:channel:delete')")
    public CommonResult<Boolean> deleteChannel(@RequestParam("id") Long id) {
        channelService.deleteChannel(id);
        return success(true);
    }

    /**
     * 获取支付渠道
     *
     * @param id    支付渠道 Id
     * @param appId 支付应用 Id
     * @param code  编码
     * @return 支付渠道
     */
    @GetMapping("/get")
    @Operation(summary = "获取支付渠道")
    @Parameter(name = "id", description = "支付渠道 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('pay:channel:query')")
    public CommonResult<PayChannelRespVO> getChannel(@RequestParam(value = "id", required = false) Long id,
                                                     @RequestParam(value = "appId", required = false) Long appId,
                                                     @RequestParam(value = "code", required = false) String code) {
        PayChannelDO channel = null;
        if (id != null) {
            channel = channelService.getChannel(id);
        } else if (appId != null && code != null) {
            channel = channelService.getChannelByAppIdAndCode(appId, code);
        }
        return success(PayChannelConvert.INSTANCE.convert(channel));
    }

    /**
     * 获取指定应用的开启的支付渠道编码列表
     *
     * @param appId 支付应用 Id
     * @return 支付渠道编码列表
     */
    @GetMapping("/get-enable-code-list")
    @Operation(summary = "获取指定应用的开启的支付渠道编码列表")
    @Parameter(name = "appId", description = "支付应用 Id", required = true, example = "1")
    public CommonResult<Set<String>> getEnableChannelCodeList(@RequestParam("appId") Long appId) {
        List<PayChannelDO> channels = channelService.getEnableChannelList(appId);
        return success(convertSet(channels, PayChannelDO::getCode));
    }
}
