package com.frank.cloud.module.pay.framework.pay.core.client.impl;

import com.frank.cloud.framework.common.exception.ServiceException;
import com.frank.cloud.framework.common.util.validation.ValidationUtils;
import com.frank.cloud.module.pay.framework.pay.core.client.PayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.PayClientConfig;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.order.PayOrderRespDTO;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.order.PayOrderUnifiedReqDTO;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.refund.PayRefundRespDTO;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.refund.PayRefundUnifiedReqDTO;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.transfer.PayTransferRespDTO;
import com.frank.cloud.module.pay.framework.pay.core.client.dto.transfer.PayTransferUnifiedReqDTO;
import com.frank.cloud.module.pay.framework.pay.core.client.exception.PayClientException;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

import static com.frank.cloud.framework.common.util.json.JsonUtils.toJsonString;

/**
 * 支付客户端的抽象类，提供模板方法，减少子类的冗余代码
 */
@Slf4j
public abstract class AbstractPayClient<T extends PayClientConfig> implements PayClient<T> {

    /**
     * 支付渠道 Id
     */
    private final Long channelId;

    /**
     * 支付渠道编码
     */
    private final String channelCode;

    /**
     * 支付配置
     */
    protected T config;

    public AbstractPayClient(Long channelId, String channelCode, T config) {
        this.channelId = channelId;
        this.channelCode = channelCode;
        this.config = config;
    }

    /**
     * 初始化
     */
    public final void init() {
        doInit();
        log.debug("[init][客户端({})初始化完成]", getId());
    }

    /**
     * 自定义初始化
     */
    protected abstract void doInit();

    /**
     * 获得渠道编号
     *
     * @return 渠道编号
     */
    @Override
    public Long getId() {
        return channelId;
    }

    /**
     * 获得渠道配置
     *
     * @return 渠道配置
     */
    @Override
    public T getConfig() {
        return config;
    }

    /**
     * 调用支付渠道，统一下单
     *
     * @param reqDTO 下单信息
     * @return 支付订单信息
     */
    @Override
    public final PayOrderRespDTO unifiedOrder(PayOrderUnifiedReqDTO reqDTO) {
        ValidationUtils.validate(reqDTO);
        // 执行统一下单
        PayOrderRespDTO resp;
        try {
            resp = doUnifiedOrder(reqDTO);
        } catch (ServiceException ex) {
            throw ex;
        } catch (Throwable ex) {
            // 系统异常，则包装成 PayException 异常抛出
            log.error("[unifiedOrder][客户端({}) request({}) 发起支付异常]", getId(), toJsonString(reqDTO), ex);
            throw buildPayException(ex);
        }
        return resp;
    }

    /**
     * 解析 order 回调数据
     *
     * @param params  HTTP 回调接口 content type 为 application/x-www-form-urlencoded 的所有参数
     * @param body    HTTP 回调接口的 request body
     * @param headers HTTP 回调接口的 request headers
     * @return 支付订单信息
     */
    @Override
    public final PayOrderRespDTO parseOrderNotify(Map<String, String> params, String body, Map<String, String> headers) {
        try {
            return doParseOrderNotify(params, body, headers);
        } catch (ServiceException ex) {
            throw ex;
        } catch (Throwable ex) {
            log.error("[parseOrderNotify][客户端({}) params({}) body({}) headers({}) 解析失败]", getId(), params, body, headers, ex);
            throw buildPayException(ex);
        }
    }

    /**
     * 获得支付订单信息
     *
     * @param outTradeNo 外部订单号
     * @return 支付订单信息
     */
    @Override
    public final PayOrderRespDTO getOrder(String outTradeNo) {
        try {
            return doGetOrder(outTradeNo);
        } catch (ServiceException ex) {
            throw ex;
        } catch (Throwable ex) {
            log.error("[getOrder][客户端({}) outTradeNo({}) 查询支付单异常]", getId(), outTradeNo, ex);
            throw buildPayException(ex);
        }
    }

    /**
     * 调用支付渠道，进行退款
     *
     * @param reqDTO 统一退款请求信息
     * @return 退款信息
     */
    @Override
    public final PayRefundRespDTO unifiedRefund(PayRefundUnifiedReqDTO reqDTO) {
        ValidationUtils.validate(reqDTO);
        // 执行统一退款
        PayRefundRespDTO resp;
        try {
            resp = doUnifiedRefund(reqDTO);
        } catch (ServiceException ex) {
            throw ex;
        } catch (Throwable ex) {
            // 系统异常，则包装成 PayException 异常抛出
            log.error("[unifiedRefund][客户端({}) request({}) 发起退款异常]", getId(), toJsonString(reqDTO), ex);
            throw buildPayException(ex);
        }
        return resp;
    }

    /**
     * 解析 refund 回调数据
     *
     * @param params  HTTP 回调接口 content type 为 application/x-www-form-urlencoded 的所有参数
     * @param body    HTTP 回调接口的 request body
     * @param headers HTTP 回调接口的 request headers
     * @return 支付订单信息
     */
    @Override
    public final PayRefundRespDTO parseRefundNotify(Map<String, String> params, String body, Map<String, String> headers) {
        try {
            return doParseRefundNotify(params, body, headers);
        } catch (ServiceException ex) {
            throw ex;
        } catch (Throwable ex) {
            log.error("[parseRefundNotify][客户端({}) params({}) body({}) headers({}) 解析失败]", getId(), params, body, headers, ex);
            throw buildPayException(ex);
        }
    }

    /**
     * 获得退款订单信息
     *
     * @param outTradeNo  外部订单号
     * @param outRefundNo 外部退款号
     * @return 退款订单信息
     */
    @Override
    public final PayRefundRespDTO getRefund(String outTradeNo, String outRefundNo) {
        try {
            return doGetRefund(outTradeNo, outRefundNo);
        } catch (ServiceException ex) {
            throw ex;
        } catch (Throwable ex) {
            log.error("[getRefund][客户端({}) outTradeNo({}) outRefundNo({}) 查询退款单异常]", getId(), outTradeNo, outRefundNo, ex);
            throw buildPayException(ex);
        }
    }

    /**
     * 调用渠道，进行转账
     *
     * @param reqDTO 统一转账请求信息
     * @return 转账信息
     */
    @Override
    public final PayTransferRespDTO unifiedTransfer(PayTransferUnifiedReqDTO reqDTO) {
        PayTransferRespDTO resp;
        try {
            resp = doUnifiedTransfer(reqDTO);
        } catch (ServiceException ex) {
            throw ex;
        } catch (Throwable ex) {
            // 系统异常，则包装成 PayException 异常抛出
            log.error("[unifiedTransfer][客户端({}) request({}) 发起转账异常]", getId(), toJsonString(reqDTO), ex);
            throw buildPayException(ex);
        }
        return resp;
    }

    /**
     * 解析 transfer 回调数据
     *
     * @param params  HTTP 回调接口 content type 为 application/x-www-form-urlencoded 的所有参数
     * @param body    HTTP 回调接口的 request body
     * @param headers HTTP 回调接口的 request headers
     * @return 转账信息
     */
    @Override
    public final PayTransferRespDTO parseTransferNotify(Map<String, String> params, String body, Map<String, String> headers) {
        try {
            return doParseTransferNotify(params, body, headers);
        } catch (ServiceException ex) {
            throw ex;
        } catch (Throwable ex) {
            log.error("[doParseTransferNotify][客户端({}) params({}) body({}) headers({}) 解析失败]", getId(), params, body, headers, ex);
            throw buildPayException(ex);
        }
    }

    /**
     * 获得转账订单信息
     *
     * @param outTradeNo 外部订单号
     * @return 转账信息
     */
    @Override
    public final PayTransferRespDTO getTransfer(String outTradeNo) {
        try {
            return doGetTransfer(outTradeNo);
        } catch (ServiceException ex) {

            throw ex;
        } catch (Throwable ex) {
            log.error("[getTransfer][客户端({})outTradeNo({}) 查询转账单异常]", getId(), outTradeNo, ex);
            throw buildPayException(ex);
        }
    }

    protected abstract PayOrderRespDTO doGetOrder(String outTradeNo) throws Throwable;

    protected abstract PayOrderRespDTO doUnifiedOrder(PayOrderUnifiedReqDTO reqDTO) throws Throwable;

    protected abstract PayRefundRespDTO doGetRefund(String outTradeNo, String outRefundNo) throws Throwable;

    protected abstract PayRefundRespDTO doUnifiedRefund(PayRefundUnifiedReqDTO reqDTO) throws Throwable;

    protected abstract PayOrderRespDTO doParseOrderNotify(Map<String, String> params, String body, Map<String, String> headers) throws Throwable;

    protected abstract PayRefundRespDTO doParseRefundNotify(Map<String, String> params, String body, Map<String, String> headers) throws Throwable;

    protected abstract PayTransferRespDTO doParseTransferNotify(Map<String, String> params, String body, Map<String, String> headers) throws Throwable;

    protected abstract PayTransferRespDTO doGetTransfer(String outTradeNo) throws Throwable;

    protected abstract PayTransferRespDTO doUnifiedTransfer(PayTransferUnifiedReqDTO reqDTO) throws Throwable;

    /**
     * 刷新客户端
     *
     * @param config 客户端配置
     */
    public final void refresh(T config) {
        // 判断是否更新
        if (config.equals(this.config)) {
            return;
        }
        log.info("[refresh][客户端({})发生变化，重新初始化]", getId());
        this.config = config;
        // 初始化
        this.init();
    }

    private PayClientException buildPayException(Throwable ex) {
        if (ex instanceof PayClientException) {
            return (PayClientException) ex;
        }
        throw new PayClientException(ex);
    }
}
