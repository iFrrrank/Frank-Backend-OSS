package com.frank.cloud.module.product.framework.config;

import com.frank.cloud.module.api.MemberUserApi;
import com.frank.cloud.module.api.ProductCategoryApi;
import com.frank.cloud.module.api.ProductCommentApi;
import com.frank.cloud.module.api.ProductSkuApi;
import com.frank.cloud.module.api.ProductSpuApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {ProductSpuApi.class, ProductSkuApi.class, ProductCategoryApi.class, ProductCommentApi.class, MemberUserApi.class})
public class ProductRpcConfiguration {

}
