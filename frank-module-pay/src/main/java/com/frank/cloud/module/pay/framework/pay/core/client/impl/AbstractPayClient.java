package com.frank.cloud.module.pay.framework.pay.core.client.impl;

import com.frank.cloud.module.pay.framework.pay.core.client.PayClient;
import com.frank.cloud.module.pay.framework.pay.core.client.PayClientConfig;
import lombok.extern.slf4j.Slf4j;

/**
 * 支付客户端的抽象类，提供模板方法，减少子类的冗余代码
 */
@Slf4j
public abstract class AbstractPayClient<T extends PayClientConfig> implements PayClient<T> {

}
