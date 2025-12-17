package com.frank.cloud.framework.monitor.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * BizTracer 配置类
 */
@Data
@ConfigurationProperties("frank.tracer")
public class TracerProperties {
}
