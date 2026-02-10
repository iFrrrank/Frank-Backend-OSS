package com.frank.cloud.framework.common.util.json;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * JSON 工具类
 */
@Slf4j
public class JsonUtils {

    /**
     * ObjectMapper 是 Jackson 库用于处理 JSON 数据的核心类
     * 将 objectMapper 声明为静态成员变量，使得在类加载时初始化
     */
    private static ObjectMapper objectMapper = new ObjectMapper();

    // 对 objectMapper 进行全局配置
    static {
        // 在序列化空 Bean（即没有属性的 Bean）时不抛出异常
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        // 在反序列化时忽略未知属性，不抛出异常
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        // 在序列化时忽略值为 null 的属性
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        // 用于解决 LocalDateTime 等 Java 8 日期时间 API 的序列化和反序列化问题
        objectMapper.registerModules(new JavaTimeModule());
    }

    private JsonUtils() {
        // 防止工具类被 new
        throw new UnsupportedOperationException("工具类不允许实例化");
    }

    /**
     * 初始化 objectMapper 属性
     * 通过这样的方式，使用 Spring 创建的 ObjectMapper Bean
     *
     * @param objectMapper ObjectMapper 对象
     */
    public static void init(ObjectMapper objectMapper) {
        JsonUtils.objectMapper = objectMapper;
    }

    /**
     * 序列化：将 Java 对象序列化为 JSON 字符串
     *
     * @param object Java 对象
     * @return JSON 字符串
     */
    @SneakyThrows
    public static String toJsonString(Object object) {
        return objectMapper.writeValueAsString(object);
    }

    /**
     * 序列化：将 Java 对象序列化为 JSON 数组
     *
     * @param object Java 对象
     * @return JSON 数组
     */
    @SneakyThrows
    public static byte[] toJsonByte(Object object) {
        return objectMapper.writeValueAsBytes(object);
    }

    /**
     * 序列化：将 Java 对象序列化为 JSON 字符串（格式化缩进）
     *
     * @param object Java 对象
     * @return 格式化缩进的 JSON 字符串
     */
    @SneakyThrows
    public static String toJsonPrettyString(Object object) {
        return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(object);
    }

    /**
     * 反序列化：将 JSON 字符串反序列化为 Java 对象
     *
     * @param text  JSON 字符串
     * @param clazz class 对象
     * @param <T>   Java 对象的类型
     * @return Java 对象
     */
    public static <T> T parseObject(String text, Class<T> clazz) {
        if (StrUtil.isEmpty(text)) {
            return null;
        }
        try {
            return objectMapper.readValue(text, clazz);
        } catch (IOException e) {
            log.error("json 解析失败，json:{}", text, e);
            throw new RuntimeException(e);
        }
    }

    /**
     * 反序列化：从 JSON 字符串中提取指定路径的子节点，并将其解析为指定类型的 Java 对象
     *
     * @param text  JSON 字符串
     * @param path  指定的路径
     * @param clazz class 对象
     * @param <T>   Java 对象的类型
     * @return Java 对象
     */
    public static <T> T parseObject(String text, String path, Class<T> clazz) {
        if (StrUtil.isEmpty(text)) {
            return null;
        }
        try {
            JsonNode treeNode = objectMapper.readTree(text);
            JsonNode pathNode = treeNode.path(path);
            return objectMapper.readValue(pathNode.toString(), clazz);
        } catch (IOException e) {
            log.error("json 解析失败，json:{}", text, e);
            throw new RuntimeException(e);
        }
    }

    /**
     * 反序列化：将 JSON 字节数组反序列化为 Java 对象
     *
     * @param bytes JSON 字节数组
     * @param clazz class 对象
     * @param <T>   Java 对象的类型
     * @return Java 对象
     */
    public static <T> T parseObject(byte[] bytes, Class<T> clazz) {
        if (ArrayUtil.isEmpty(bytes)) {
            return null;
        }
        try {
            return objectMapper.readValue(bytes, clazz);
        } catch (IOException e) {
            log.error("json 解析失败，json:{}", bytes, e);
            throw new RuntimeException(e);
        }
    }

    /**
     * 反序列化：将 JSON 字符串通过 Type 反序列化为 Java 对象
     *
     * @param text JSON 字符串
     * @param type Type 对象
     * @param <T>  Java 对象的类型
     * @return Java 对象
     */
    public static <T> T parseObject(String text, Type type) {
        if (StrUtil.isEmpty(text)) {
            return null;
        }
        try {
            return objectMapper.readValue(text, objectMapper.getTypeFactory().constructType(type));
        } catch (IOException e) {
            log.error("json 解析失败，json:{}", text, e);
            throw new RuntimeException(e);
        }
    }

    /**
     * 反序列化：将 JSON 字符串通过 TypeReference 反序列化为 Java 对象
     *
     * @param text          JSON 字符串
     * @param typeReference TypeReference 对象
     * @param <T>           Java 对象的类型
     * @return Java 对象
     */
    public static <T> T parseObject(String text, TypeReference<T> typeReference) {
        try {
            return objectMapper.readValue(text, typeReference);
        } catch (IOException e) {
            log.error("json 解析失败，json:{}", text, e);
            throw new RuntimeException(e);
        }
    }

    /**
     * 反序列化：将字符串解析成指定类型的对象 使用 {@link #parseObject(String, Class)} 时，在@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS) 的场景下， 如果
     * text 没有 class 属性，则会报错。此时，使用这个方法，可以解决。
     *
     * @param text  字符串
     * @param clazz 类型
     * @return 对象
     */
    public static <T> T parseObject2(String text, Class<T> clazz) {
        if (StrUtil.isEmpty(text)) {
            return null;
        }
        return JSONUtil.toBean(text, clazz);
    }

    /**
     * 反序列化：解析 JSON 字符串成指定类型的对象，如果解析失败，则返回 null
     *
     * @param text          字符串
     * @param typeReference 类型引用
     * @return 指定类型的对象
     */
    public static <T> T parseObjectQuietly(String text, TypeReference<T> typeReference) {
        try {
            return objectMapper.readValue(text, typeReference);
        } catch (IOException e) {
            return null;
        }
    }

    /**
     * 反序列化：将 JSON 字符串反序列化为 Java 对象列表
     *
     * @param text  JSON 字符串
     * @param clazz class 对象
     * @param <T>   Java 对象类型
     * @return Java 对象列表
     */
    public static <T> List<T> parseArray(String text, Class<T> clazz) {
        if (StrUtil.isEmpty(text)) {
            return new ArrayList<>();
        }
        try {
            return objectMapper.readValue(text,
                    objectMapper.getTypeFactory().constructCollectionType(List.class, clazz));
        } catch (IOException e) {
            log.error("json 解析失败，json:{}", text, e);
            throw new RuntimeException(e);
        }
    }

    public static <T> List<T> parseArray(String text, String path, Class<T> clazz) {
        if (StrUtil.isEmpty(text)) {
            return null;
        }
        try {
            JsonNode treeNode = objectMapper.readTree(text);
            JsonNode pathNode = treeNode.path(path);
            return objectMapper.readValue(pathNode.toString(),
                    objectMapper.getTypeFactory().constructCollectionType(List.class, clazz));
        } catch (IOException e) {
            log.error("json 解析失败，json:{}", text, e);
            throw new RuntimeException(e);
        }
    }

    /**
     * 反序列化：将 JSON 字符串反序列化为 Java 对象节点
     *
     * @param text JSON 字符串
     * @return Java 对象节点
     */
    public static JsonNode parseTree(String text) {
        try {
            return objectMapper.readTree(text);
        } catch (IOException e) {
            log.error("json 解析失败，json:{}", text, e);
            throw new RuntimeException(e);
        }
    }

    public static JsonNode parseTree(byte[] text) {
        try {
            return objectMapper.readTree(text);
        } catch (IOException e) {
            log.error("json 解析失败，json:{}", text, e);
            throw new RuntimeException(e);
        }
    }

    /**
     * 判断字符串是否为 JSON 格式
     *
     * @param text 字符串
     * @return 是否为 JSON 格式
     */
    public static boolean isJson(String text) {
        return JSONUtil.isTypeJSON(text);
    }
}
