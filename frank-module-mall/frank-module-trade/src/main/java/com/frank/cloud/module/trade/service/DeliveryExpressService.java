package com.frank.cloud.module.trade.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.trade.entity.DeliveryExpressDO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressCreateReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressExportReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressPageReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressUpdateReqVO;

import javax.validation.Valid;
import java.util.List;

public interface DeliveryExpressService {

    /**
     * 创建快递公司
     *
     * @param createReqVO 创建快递公司请求
     * @return 快递公司 Id
     */
    Long createDeliveryExpress(@Valid DeliveryExpressCreateReqVO createReqVO);

    /**
     * 更新快递公司
     *
     * @param updateReqVO 更新快递公司请求
     */
    void updateDeliveryExpress(@Valid DeliveryExpressUpdateReqVO updateReqVO);

    /**
     * 删除快递公司
     *
     * @param id 快递公司 Id
     */
    void deleteDeliveryExpress(Long id);

    /**
     * 获取指定状态的快递公司列表
     *
     * @param status 状态
     * @return 快递公司列表
     */
    List<DeliveryExpressDO> getDeliveryExpressListByStatus(Integer status);

    /**
     * 获取快递公司分页列表
     *
     * @param pageVO 快递公司分页请求
     * @return 快递公司分页列表
     */
    PageResult<DeliveryExpressDO> getDeliveryExpressPage(@Valid DeliveryExpressPageReqVO pageVO);

    /**
     * 获取快递公司详情
     *
     * @param id 快递公司 Id
     * @return 快递公司
     */
    DeliveryExpressDO getDeliveryExpress(Long id);

    /**
     * 导出快递公司 Excel
     *
     * @param exportReqVO 导出快递公司请求
     */
    List<DeliveryExpressDO> getDeliveryExpressList(@Valid DeliveryExpressExportReqVO exportReqVO);

    /**
     * 校验快递公司是否合法
     *
     * @param id 快递公司 Id
     * @return 快递公司
     */
    DeliveryExpressDO validateDeliveryExpress(Long id);
}
