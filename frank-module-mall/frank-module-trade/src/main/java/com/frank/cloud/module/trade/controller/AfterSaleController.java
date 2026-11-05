package com.frank.cloud.module.trade.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.MemberUserApi;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.api.dto.PayRefundNotifyReqDTO;
import com.frank.cloud.module.trade.entity.AfterSaleDO;
import com.frank.cloud.module.trade.entity.AfterSaleLogDO;
import com.frank.cloud.module.trade.entity.TradeOrderDO;
import com.frank.cloud.module.trade.entity.TradeOrderItemDO;
import com.frank.cloud.module.trade.entity.convert.AfterSaleConvert;
import com.frank.cloud.module.trade.entity.vo.AfterSaleDetailRespVO;
import com.frank.cloud.module.trade.entity.vo.AfterSaleDisagreeReqVO;
import com.frank.cloud.module.trade.entity.vo.AfterSalePageReqVO;
import com.frank.cloud.module.trade.entity.vo.AfterSaleRefuseReqVO;
import com.frank.cloud.module.trade.entity.vo.AfterSaleRespPageItemVO;
import com.frank.cloud.module.trade.service.AfterSaleLogService;
import com.frank.cloud.module.trade.service.AfterSaleService;
import com.frank.cloud.module.trade.service.TradeOrderQueryService;
import com.frank.cloud.module.trade.service.TradeOrderUpdateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.validation.Valid;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.servlet.ServletUtils.getClientIP;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - 售后订单")
@RestController
@RequestMapping("/trade/after-sale")
@Validated
@Slf4j
public class AfterSaleController {

    @Resource
    private AfterSaleService afterSaleService;

    @Resource
    private MemberUserApi memberUserApi;

    @Resource
    private TradeOrderQueryService tradeOrderQueryService;

    @Resource
    private AfterSaleLogService afterSaleLogService;

    @Resource
    private TradeOrderUpdateService tradeOrderUpdateService;

    /**
     * 获取售后订单分页列表
     *
     * @param pageVO 售后订单分页请求
     * @return 售后订单分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取售后订单分页列表")
    @PreAuthorize("@ss.hasPermission('trade:after-sale:query')")
    public CommonResult<PageResult<AfterSaleRespPageItemVO>> getAfterSalePage(@Valid AfterSalePageReqVO pageVO) {
        // 查询售后
        PageResult<AfterSaleDO> pageResult = afterSaleService.getAfterSalePage(pageVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty());
        }

        // 查询会员
        Map<Long, MemberUserRespDTO> memberUsers = memberUserApi.getUserMap(convertSet(pageResult.getList(), AfterSaleDO::getUserId));
        return success(AfterSaleConvert.INSTANCE.convertPage(pageResult, memberUsers));
    }

    /**
     * 获取售后订单详情
     *
     * @param id 售后单 Id
     * @return 售后订单详情
     */
    @GetMapping("/get-detail")
    @Operation(summary = "获取售后订单详情")
    @Parameter(name = "id", description = "售后单 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('trade:after-sale:query')")
    public CommonResult<AfterSaleDetailRespVO> getOrderDetail(@RequestParam("id") Long id) {
        // 查询订单
        AfterSaleDO afterSale = afterSaleService.getAfterSale(id);
        if (afterSale == null) {
            return success(null);
        }

        // 查询订单
        TradeOrderDO order = tradeOrderQueryService.getOrder(afterSale.getOrderId());
        // 查询订单项
        TradeOrderItemDO orderItem = tradeOrderQueryService.getOrderItem(afterSale.getOrderItemId());
        // 拼接数据
        MemberUserRespDTO user = memberUserApi.getUser(afterSale.getUserId()).getCheckedData();
        List<AfterSaleLogDO> logs = afterSaleLogService.getAfterSaleLogList(afterSale.getId());
        return success(AfterSaleConvert.INSTANCE.convert(afterSale, order, orderItem, user, logs));
    }

    /**
     * 是否同意售后
     *
     * @param id 售后单 Id
     * @return 是否同意售后
     */
    @PutMapping("/agree")
    @Operation(summary = "是否同意售后")
    @Parameter(name = "id", description = "售后单 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('trade:after-sale:agree')")
    public CommonResult<Boolean> agreeAfterSale(@RequestParam("id") Long id) {
        afterSaleService.agreeAfterSale(getLoginUserId(), id);
        return success(true);
    }

    /**
     * 是否拒绝售后
     *
     * @param disagreeReqVO 拒绝售后请求
     * @return 是否拒绝售后
     */
    @PutMapping("/disagree")
    @Operation(summary = "拒绝售后")
    @PreAuthorize("@ss.hasPermission('trade:after-sale:disagree')")
    public CommonResult<Boolean> disagreeAfterSale(@RequestBody AfterSaleDisagreeReqVO disagreeReqVO) {
        afterSaleService.disagreeAfterSale(getLoginUserId(), disagreeReqVO);
        return success(true);
    }

    /**
     * 是否确认收货
     *
     * @param id 售后单 Id
     * @return 是否确认收货
     */
    @PutMapping("/receive")
    @Operation(summary = "确认收货")
    @Parameter(name = "id", description = "售后单 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('trade:after-sale:receive')")
    public CommonResult<Boolean> receiveAfterSale(@RequestParam("id") Long id) {
        afterSaleService.receiveAfterSale(getLoginUserId(), id);
        return success(true);
    }

    /**
     * 是否拒绝收货
     *
     * @param refuseReqVO 拒绝收货请求
     * @return 是否拒绝收货
     */
    @PutMapping("/refuse")
    @Operation(summary = "拒绝收货")
    @Parameter(name = "id", description = "售后单 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('trade:after-sale:receive')")
    public CommonResult<Boolean> refuseAfterSale(AfterSaleRefuseReqVO refuseReqVO) {
        afterSaleService.refuseAfterSale(getLoginUserId(), refuseReqVO);
        return success(true);
    }

    /**
     * 是否确认退款
     *
     * @param id 售后单 Id
     * @return 是否确认退款
     */
    @PutMapping("/refund")
    @Operation(summary = "是否确认退款")
    @Parameter(name = "id", description = "售后单 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('trade:after-sale:refund')")
    public CommonResult<Boolean> refundAfterSale(@RequestParam("id") Long id) {
        afterSaleService.refundAfterSale(getLoginUserId(), getClientIP(), id);
        return success(true);
    }

    /**
     * 更新售后订单状态为已退款
     * 由 pay-module 支付服务，进行回调，参见 PayNotifyJob
     *
     * @param notifyReqDTO 退款单
     * @return 更新售后订单为已退款是否成功
     */
    @PostMapping("/update-refunded")
    @Operation(summary = "更新售后订单为已退款")
    @PermitAll // 无需登录，安全由 AfterSaleService 内部校验实现
    public CommonResult<Boolean> updateAfterSaleRefunded(@RequestBody PayRefundNotifyReqDTO notifyReqDTO) {
        log.info("[updateAfterRefund][notifyReqDTO({})]", notifyReqDTO);
        if (StrUtil.startWithAny(notifyReqDTO.getMerchantRefundId(), "order-")) {
            Long orderId = Long.parseLong(StrUtil.subAfter(notifyReqDTO.getMerchantRefundId(), "order-", true));
            tradeOrderUpdateService.updatePaidOrderRefunded(orderId, notifyReqDTO.getPayRefundId());
        } else {
            afterSaleService.updateAfterSaleRefunded(Long.parseLong(notifyReqDTO.getMerchantRefundId()), Long.parseLong(notifyReqDTO.getMerchantOrderId()), notifyReqDTO.getPayRefundId());
        }
        return success(true);
    }
}
