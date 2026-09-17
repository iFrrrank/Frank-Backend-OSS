package com.frank.cloud.module.trade.framework.config;

import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.BargainActivityApi;
import com.frank.cloud.module.api.BargainRecordApi;
import com.frank.cloud.module.api.CombinationRecordApi;
import com.frank.cloud.module.api.CouponApi;
import com.frank.cloud.module.api.MemberLevelApi;
import com.frank.cloud.module.api.MemberPointApi;
import com.frank.cloud.module.api.MemberUserApi;
import com.frank.cloud.module.api.NotifyMessageSendApi;
import com.frank.cloud.module.api.PayOrderApi;
import com.frank.cloud.module.api.PayRefundApi;
import com.frank.cloud.module.api.PayTransferApi;
import com.frank.cloud.module.api.PayWalletApi;
import com.frank.cloud.module.api.PointActivityApi;
import com.frank.cloud.module.api.ProductCategoryApi;
import com.frank.cloud.module.api.ProductCommentApi;
import com.frank.cloud.module.api.ProductSkuApi;
import com.frank.cloud.module.api.ProductSpuApi;
import com.frank.cloud.module.api.SeckillActivityApi;
import com.frank.cloud.module.api.SocialClientApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {PayRefundApi.class, PayOrderApi.class, PointActivityApi.class, BargainActivityApi.class, BargainRecordApi.class,
        CombinationRecordApi.class, CouponApi.class, SeckillActivityApi.class, ProductSpuApi.class, ProductSkuApi.class, ProductCommentApi.class,
        ProductCategoryApi.class, SocialClientApi.class, MemberUserApi.class, MemberLevelApi.class, MemberPointApi.class, AdminUserApi.class,
        SeckillActivityApi.class, PayTransferApi.class, PayWalletApi.class, NotifyMessageSendApi.class})
public class TradeRpcConfiguration {

}
