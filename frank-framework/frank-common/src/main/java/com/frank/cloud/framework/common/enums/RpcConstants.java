package com.frank.cloud.framework.common.enums;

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
    public static final String SYSTEM_NAME = "system-server";

    /**
     * system 服务的前缀
     */
    public static final String SYSTEM_PREFIX = RPC_API_PREFIX + "/system";

    /**
     * infra 服务名
     * 注意，需要保证和 spring.application.name 保持一致
     */
    public static final String INFRA_NAME = "infra-server";

    /**
     * infra 服务的前缀
     */
    public static final String INFRA_PREFIX = RPC_API_PREFIX + "/infra";
}
