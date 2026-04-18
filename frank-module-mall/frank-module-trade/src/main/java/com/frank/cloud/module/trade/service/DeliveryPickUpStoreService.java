package com.frank.cloud.module.trade.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.trade.entity.DeliveryPickUpStoreDO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpBindReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpStoreCreateReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpStorePageReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpStoreUpdateReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

public interface DeliveryPickUpStoreService {

    /**
     * 创建自提门店
     *
     * @param createReqVO 创建自提门店请求
     * @return 自提门店 Id
     */
    Long createDeliveryPickUpStore(@Valid DeliveryPickUpStoreCreateReqVO createReqVO);

    /**
     * 更新自提门店
     *
     * @param updateReqVO 更新自提门店请求
     */
    void updateDeliveryPickUpStore(@Valid DeliveryPickUpStoreUpdateReqVO updateReqVO);

    /**
     * 删除自提门店
     *
     * @param id 自提门店 Id
     */
    void deleteDeliveryPickUpStore(Long id);

    /**
     * 获取自提门店
     *
     * @param id 自提门店 Id
     * @return 自提门店
     */
    DeliveryPickUpStoreDO getDeliveryPickUpStore(Long id);

    /**
     * 获取指定状态的自提门店列表
     *
     * @param status 状态
     * @return 自提门店列表
     */
    List<DeliveryPickUpStoreDO> getDeliveryPickUpStoreListByStatus(Integer status);

    /**
     * 获取自提门店列表
     *
     * @param ids 自提门店列表 Ids
     * @return 自提门店列表
     */
    List<DeliveryPickUpStoreDO> getDeliveryPickUpStoreList(Collection<Long> ids);

    /**
     * 获取自提门店分页列表
     *
     * @param pageVO 自提门店分页请求
     * @return 自提门店分页列表
     */
    PageResult<DeliveryPickUpStoreDO> getDeliveryPickUpStorePage(@Valid DeliveryPickUpStorePageReqVO pageVO);

    /**
     * 绑定自提店员
     *
     * @param bindReqVO 自提门店绑定核销人请求
     */
    void bindDeliveryPickUpStore(@Valid DeliveryPickUpBindReqVO bindReqVO);
}
