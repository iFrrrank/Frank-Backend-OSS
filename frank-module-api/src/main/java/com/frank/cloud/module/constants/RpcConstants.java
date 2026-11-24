package com.frank.cloud.module.constants;

/**
 * RPC 相关的枚举
 */
public class RpcConstants {

    /**
     * RPC API 的前缀
     */
    public static final String RPC_API_PREFIX = "/rpc-api";

    /**
     * system 服务名
     * 注意，需要保证和 spring.application.name 保持一致
     */
    public static final String SYSTEM_SERVER_NAME = "system-server";

    /**
     * system 服务的前缀
     */
    public static final String SYSTEM_SERVER_PREFIX = RPC_API_PREFIX + "/system";

    /**
     * infra 服务名
     */
    public static final String INFRA_SERVER_NAME = "infra-server";

    /**
     * infra 服务的前缀
     */
    public static final String INFRA_SERVER_PREFIX = RPC_API_PREFIX + "/infra";

    /**
     * promotion 服务名
     */
    public static final String PROMOTION_SERVER_NAME = "promotion-server";

    /**
     * promotion 服务的前缀
     */
    public static final String PROMOTION_SERVER_PREFIX = RpcConstants.RPC_API_PREFIX + "/promotion";

    /**
     * bpm 服务名
     */
    public static final String BPM_SERVER_NAME = "bpm-server";

    /**
     * bpm 服务的前缀
     */
    public static final String BPM_SERVER_PREFIX = RpcConstants.RPC_API_PREFIX + "/bpm";

    /**
     * member 服务名
     */
    public static final String MEMBER_SERVER_NAME = "member-server";

    /**
     * member 服务的前缀
     */
    public static final String MEMBER_SERVER_PREFIX = RpcConstants.RPC_API_PREFIX + "/member";

    /**
     * pay 服务名
     */
    public static final String PAY_SERVER_NAME = "pay-server";

    /**
     * pay 服务的前缀
     */
    public static final String PAY_SERVER_PREFIX = RpcConstants.RPC_API_PREFIX + "/pay";

    /**
     * product 服务名
     */
    public static final String PRODUCT_SERVER_NAME = "product-server";

    /**
     * product 服务的前缀
     */
    public static final String PRODUCT_SERVER_PREFIX = RpcConstants.RPC_API_PREFIX + "/product";

    /**
     * crm 服务名
     */
    public static final String CRM_SERVER_NAME = "crm-server";

    /**
     * crm 服务的前缀
     */
    public static final String CRM_SERVER_PREFIX = RpcConstants.RPC_API_PREFIX + "/crm";

    /**
     * erp 服务名
     */
    public static final String ERP_SERVER_NAME = "erp-server";

    /**
     * erp 服务的前缀
     */
    public static final String ERP_SERVER_PREFIX = RpcConstants.RPC_API_PREFIX + "/erp";

    /**
     * statistics 服务名
     */
    public static final String STATISTICS_SERVER_NAME = "statistics-server";

    /**
     * statistics 服务的前缀
     */
    public static final String STATISTICS_SERVER_PREFIX = RpcConstants.RPC_API_PREFIX + "/statistics";

    /**
     * trade 服务名
     */
    public static final String TRADE_SERVER_NAME = "trade-server";

    /**
     * trade 服务的前缀
     */
    public static final String TRADE_SERVER_PREFIX = RpcConstants.RPC_API_PREFIX + "/trade";

    /**
     * hrm 服务名
     */
    public static final String HRM_SERVER_NAME = "hrm-server";

    /**
     * hrm 服务的前缀
     */
    public static final String HRM_SERVER_PREFIX = RpcConstants.RPC_API_PREFIX + "/hrm";

    /**
     * fms 服务名
     */
    public static final String FMS_SERVER_NAME = "fms-server";

    /**
     * fms 服务的前缀
     */
    public static final String FMS_SERVER_PREFIX = RpcConstants.RPC_API_PREFIX + "/fms";
}
