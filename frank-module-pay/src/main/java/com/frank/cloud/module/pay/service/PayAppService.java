package com.frank.cloud.module.pay.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.pay.entity.PayAppDO;
import com.frank.cloud.module.pay.entity.vo.PayAppCreateReqVO;
import com.frank.cloud.module.pay.entity.vo.PayAppPageReqVO;
import com.frank.cloud.module.pay.entity.vo.PayAppUpdateReqVO;

import javax.validation.Valid;
import java.util.List;

public interface PayAppService {

    /**
     * 创建支付应用
     *
     * @param createReqVO 创建支付应用请求
     * @return 支付应用 Id
     */
    Long createApp(@Valid PayAppCreateReqVO createReqVO);

    /**
     * 更新支付应用
     *
     * @param updateReqVO 更新支付应用请求
     */
    void updateApp(@Valid PayAppUpdateReqVO updateReqVO);

    /**
     * 更新支付应用状态
     *
     * @param id     支付应用 Id
     * @param status 支付应用状态
     */
    void updateAppStatus(Long id, Integer status);

    /**
     * 删除支付应用
     *
     * @param id 支付应用 Id
     */
    void deleteApp(Long id);

    /**
     * 获取支付应用信息
     *
     * @param id 支付应用 Id
     * @return 支付应用信息
     */
    PayAppDO getApp(Long id);

    /**
     * 获取支付应用信息分页列表
     *
     * @param pageReqVO 支付应用分页列表请求
     * @return 支付应用分页列表
     */
    PageResult<PayAppDO> getAppPage(PayAppPageReqVO pageReqVO);

    /**
     * 获取支付应用列表
     *
     * @return 支付应用列表
     */
    List<PayAppDO> getAppList();
}
