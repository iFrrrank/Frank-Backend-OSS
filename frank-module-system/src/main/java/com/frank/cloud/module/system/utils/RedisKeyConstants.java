package com.frank.cloud.module.system.utils;

/**
 * System Redis Key 枚举类
 */
public interface RedisKeyConstants {

    /**
     * 用户拥有的角色编号的缓存
     * KEY 格式：user_role_ids:{userId}
     * VALUE 数据类型：String 角色编号集合
     */
    String USER_ROLE_ID_LIST = "user_role_ids";
}
