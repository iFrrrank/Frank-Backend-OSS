package com.frank.cloud.framework.apilog.config;

import com.frank.cloud.framework.apilog.core.filter.ApiAccessLogFilter;
import com.frank.cloud.framework.apilog.core.interceptor.ApiAccessLogInterceptor;
import com.frank.cloud.framework.apilog.core.service.ApiAccessLogFrameworkService;
import com.frank.cloud.framework.apilog.core.service.ApiErrorLogFrameworkService;
import com.frank.cloud.framework.apilog.core.service.impl.ApiAccessLogFrameworkServiceImpl;
import com.frank.cloud.framework.apilog.core.service.impl.ApiErrorLogFrameworkServiceImpl;
import com.frank.cloud.framework.common.enums.WebFilterOrderEnum;
import com.frank.cloud.framework.web.config.FrankWebAutoConfiguration;
import com.frank.cloud.framework.web.config.WebProperties;
import com.frank.cloud.module.api.ApiAccessLogApi;
import com.frank.cloud.module.api.ApiErrorLogApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.servlet.Filter;

@AutoConfiguration(after = FrankWebAutoConfiguration.class)
public class FrankApiLogAutoConfiguration implements WebMvcConfigurer {

    private static <T extends Filter> FilterRegistrationBean<T> createFilterBean(T filter) {
        FilterRegistrationBean<T> bean = new FilterRegistrationBean<>(filter);
        bean.setOrder(WebFilterOrderEnum.API_ACCESS_LOG_FILTER);
        return bean;
    }

    @Bean
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    public ApiAccessLogFrameworkService apiAccessLogFrameworkService(ApiAccessLogApi apiAccessLogApi) {
        return new ApiAccessLogFrameworkServiceImpl(apiAccessLogApi);
    }

    @Bean
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    public ApiErrorLogFrameworkService apiErrorLogFrameworkService(ApiErrorLogApi apiErrorLogApi) {
        return new ApiErrorLogFrameworkServiceImpl(apiErrorLogApi);
    }

    /**
     * 创建 ApiAccessLogFilter Bean，记录 API 请求日志
     */
    @Bean
    @ConditionalOnProperty(prefix = "frank.access-log", value = "enable", matchIfMissing = true)
    // 允许使用 frank.access-log.enable=false 禁用访问日志
    public FilterRegistrationBean<ApiAccessLogFilter> apiAccessLogFilter(WebProperties webProperties,
                                                                         @Value("${spring.application.name}") String applicationName,
                                                                         ApiAccessLogFrameworkService apiAccessLogFrameworkService) {
        ApiAccessLogFilter filter = new ApiAccessLogFilter(webProperties, applicationName, apiAccessLogFrameworkService);
        return createFilterBean(filter);
    }

    /**
     * 添加 API 访问日志拦截器
     *
     * @param registry 拦截器注册器
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new ApiAccessLogInterceptor());
    }
}
