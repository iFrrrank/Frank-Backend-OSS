package com.frank.cloud.module.trade.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.trade.entity.TradeConfigDO;
import com.frank.cloud.module.trade.entity.convert.TradeConfigConvert;
import com.frank.cloud.module.trade.entity.vo.TradeConfigRespVO;
import com.frank.cloud.module.trade.entity.vo.TradeConfigSaveReqVO;
import com.frank.cloud.module.trade.service.TradeConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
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

@Tag(name = "管理后台 - 交易中心配置")
@RestController
@RequestMapping("/trade/config")
@Validated
public class TradeConfigController {

    @Resource
    private TradeConfigService tradeConfigService;

    @Value("${frank.tencent-lbs-key}")
    private String tencentLbsKey;

    /**
     * 更新交易中心配置
     *
     * @param updateReqVO 更新交易中心配置请求
     * @return 更新交易中心配置是否成功
     */
    @PutMapping("/save")
    @Operation(summary = "更新交易中心配置")
    @PreAuthorize("@ss.hasPermission('trade:config:save')")
    public CommonResult<Boolean> updateConfig(@Valid @RequestBody TradeConfigSaveReqVO updateReqVO) {
        tradeConfigService.saveTradeConfig(updateReqVO);
        return success(true);
    }

    /**
     * 获取交易中心配置
     *
     * @return 交易中心配置
     */
    @GetMapping("/get")
    @Operation(summary = "获取交易中心配置")
    @PreAuthorize("@ss.hasPermission('trade:config:query')")
    public CommonResult<TradeConfigRespVO> getConfig() {
        TradeConfigDO config = tradeConfigService.getTradeConfig();
        TradeConfigRespVO configVO = TradeConfigConvert.INSTANCE.convert(config);
        if (configVO != null) {
            configVO.setTencentLbsKey(tencentLbsKey);
        }
        return success(configVO);
    }
}
