package com.frank.cloud.module.pay.service;

import com.frank.cloud.framework.common.exception.ServiceException;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.pay.entity.PayAppDO;
import com.frank.cloud.module.pay.entity.vo.PayAppCreateReqVO;
import com.frank.cloud.module.pay.entity.vo.PayAppPageReqVO;
import com.frank.cloud.module.pay.entity.vo.PayAppUpdateReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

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

    /**
     * 获取支付应用列表
     *
     * @param ids 支付应用 Ids
     * @return 支付应用列表
     */
    List<PayAppDO> getAppList(Collection<Long> ids);

    /**
     * 获取指定编号的商户 Map
     *
     * @param ids 应用编号集合
     * @return 商户 Map
     */
    default Map<Long, PayAppDO> getAppMap(Collection<Long> ids) {
        List<PayAppDO> list = getAppList(ids);
        return CollectionUtils.convertMap(list, PayAppDO::getId);
    }

    /**
     * 校验支付应用的合法性
     * 如果不合法，抛出 {@link ServiceException} 业务异常
     *
     * @param id 支付应用 Id
     * @return 支付应用
     */
    PayAppDO validPayApp(Long id);

    /**
     * 校验支付应用的合法性
     * 如果不合法，抛出 {@link ServiceException} 业务异常
     *
     * @param appKey 应用标识
     * @return 支付应用
     */
    PayAppDO validPayApp(String appKey);
}
