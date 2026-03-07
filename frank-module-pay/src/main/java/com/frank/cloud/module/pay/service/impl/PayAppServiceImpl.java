package com.frank.cloud.module.pay.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.exception.ServiceException;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.constants.ErrorCodeConstants;
import com.frank.cloud.module.pay.entity.PayAppDO;
import com.frank.cloud.module.pay.entity.convert.PayAppConvert;
import com.frank.cloud.module.pay.entity.vo.PayAppCreateReqVO;
import com.frank.cloud.module.pay.entity.vo.PayAppPageReqVO;
import com.frank.cloud.module.pay.entity.vo.PayAppUpdateReqVO;
import com.frank.cloud.module.pay.mapper.PayAppMapper;
import com.frank.cloud.module.pay.service.PayAppService;
import com.frank.cloud.module.pay.service.PayOrderService;
import com.frank.cloud.module.pay.service.PayRefundService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.APP_EXIST_ORDER_CANT_DELETE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.APP_EXIST_REFUND_CANT_DELETE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.APP_KEY_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.APP_NOT_FOUND;

@Service
@Validated
public class PayAppServiceImpl implements PayAppService {

    @Resource
    private PayAppMapper appMapper;

    @Resource
    @Lazy // 延迟加载，避免循环依赖报错
    private PayOrderService orderService;

    @Resource
    @Lazy // 延迟加载，避免循环依赖报错
    private PayRefundService refundService;

    /**
     * 创建支付应用
     *
     * @param createReqVO 创建支付应用请求
     * @return 支付应用 Id
     */
    @Override
    public Long createApp(PayAppCreateReqVO createReqVO) {
        // 验证 appKey 是否重复
        validateAppKeyUnique(null, createReqVO.getAppKey());
        // 插入
        PayAppDO app = PayAppConvert.INSTANCE.convert(createReqVO);
        appMapper.insert(app);
        // 返回
        return app.getId();
    }

    /**
     * 更新支付应用
     *
     * @param updateReqVO 更新支付应用请求
     */
    @Override
    public void updateApp(PayAppUpdateReqVO updateReqVO) {
        // 校验支付应用是否存在
        validateAppExists(updateReqVO.getId());
        // 验证 appKey 是否重复
        validateAppKeyUnique(updateReqVO.getId(), updateReqVO.getAppKey());
        // 更新
        PayAppDO updateObj = PayAppConvert.INSTANCE.convert(updateReqVO);
        appMapper.updateById(updateObj);
    }

    /**
     * 更新支付应用状态
     *
     * @param id     支付应用 Id
     * @param status 支付应用状态
     */
    @Override
    public void updateAppStatus(Long id, Integer status) {
        // 校验支付应用是否存在
        validateAppExists(id);
        // 更新状态
        appMapper.updateById(new PayAppDO().setId(id).setStatus(status));
    }

    /**
     * 删除支付应用
     *
     * @param id 支付应用 Id
     */
    @Override
    public void deleteApp(Long id) {
        // 校验存在
        validateAppExists(id);
        // 校验关联数据是否存在
        if (orderService.getOrderCountByAppId(id) > 0) {
            throw exception(APP_EXIST_ORDER_CANT_DELETE);
        }
        if (refundService.getRefundCountByAppId(id) > 0) {
            throw exception(APP_EXIST_REFUND_CANT_DELETE);
        }

        // 删除
        appMapper.deleteById(id);
    }

    /**
     * 获取支付应用信息
     *
     * @param id 支付应用 Id
     * @return 支付应用信息
     */
    @Override
    public PayAppDO getApp(Long id) {
        return appMapper.selectById(id);
    }

    /**
     * 获取支付应用信息分页列表
     *
     * @param pageReqVO 支付应用分页列表请求
     * @return 支付应用分页列表
     */
    @Override
    public PageResult<PayAppDO> getAppPage(PayAppPageReqVO pageReqVO) {
        return appMapper.selectPage(pageReqVO);
    }

    /**
     * 获取支付应用列表
     *
     * @return 支付应用列表
     */
    @Override
    public List<PayAppDO> getAppList() {
        return appMapper.selectList();
    }

    /**
     * 获取支付应用列表
     *
     * @param ids 支付应用 Ids
     * @return 支付应用列表
     */
    @Override
    public List<PayAppDO> getAppList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return appMapper.selectByIds(ids);
    }

    /**
     * 校验支付应用的合法性
     * 如果不合法，抛出 {@link ServiceException} 业务异常
     *
     * @param id 支付应用 Id
     * @return 支付应用
     */
    @Override
    public PayAppDO validPayApp(Long id) {
        PayAppDO app = appMapper.selectById(id);
        return validatePayApp(app);
    }

    /**
     * 校验支付应用的合法性
     * 如果不合法，抛出 {@link ServiceException} 业务异常
     *
     * @param appKey 应用标识
     * @return 支付应用
     */
    @Override
    public PayAppDO validPayApp(String appKey) {
        PayAppDO app = appMapper.selectByAppKey(appKey);
        return validatePayApp(app);
    }

    /**
     * 验证 appKey 是否重复
     *
     * @param id     支付应用 Id
     * @param appKey appKey
     */
    void validateAppKeyUnique(Long id, String appKey) {
        PayAppDO app = appMapper.selectByAppKey(appKey);
        if (app == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 appKey 的应用
        if (id == null) {
            throw exception(APP_KEY_EXISTS);
        }
        if (!app.getId().equals(id)) {
            throw exception(APP_KEY_EXISTS);
        }
    }

    /**
     * 校验支付应用是否存在
     *
     * @param id 支付应用 Id
     */
    private void validateAppExists(Long id) {
        if (appMapper.selectById(id) == null) {
            throw exception(APP_NOT_FOUND);
        }
    }

    /**
     * 校验支付应用的有效性：存在 + 开启
     *
     * @param app 待校验的支付应用
     * @return 校验通过的支付应用
     */
    private PayAppDO validatePayApp(PayAppDO app) {
        // 校验是否存在
        if (app == null) {
            throw exception(ErrorCodeConstants.APP_NOT_FOUND);
        }
        // 校验是否禁用
        if (CommonStatusEnum.isDisable(app.getStatus())) {
            throw exception(ErrorCodeConstants.APP_IS_DISABLE);
        }
        return app;
    }
}
