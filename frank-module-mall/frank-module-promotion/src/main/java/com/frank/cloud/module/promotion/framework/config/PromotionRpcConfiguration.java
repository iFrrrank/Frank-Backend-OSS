package com.frank.cloud.module.promotion.framework.config;

import com.frank.cloud.module.api.BargainActivityApi;
import com.frank.cloud.module.api.BargainRecordApi;
import com.frank.cloud.module.api.CombinationRecordApi;
import com.frank.cloud.module.api.CouponApi;
import com.frank.cloud.module.api.MemberUserApi;
import com.frank.cloud.module.api.PointActivityApi;
import com.frank.cloud.module.api.ProductCategoryApi;
import com.frank.cloud.module.api.ProductSkuApi;
import com.frank.cloud.module.api.ProductSpuApi;
import com.frank.cloud.module.api.SeckillActivityApi;
import com.frank.cloud.module.api.SocialClientApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {PointActivityApi.class, BargainActivityApi.class, BargainRecordApi.class, CombinationRecordApi.class, CouponApi.class,
        SeckillActivityApi.class, ProductSpuApi.class, ProductSkuApi.class, ProductCategoryApi.class, MemberUserApi.class, SocialClientApi.class})
public class PromotionRpcConfiguration {

}
