package com.frank.cloud.module.trade.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.trade.entity.DeliveryPickUpStoreDO;
import com.frank.cloud.module.trade.entity.convert.DeliveryPickUpStoreConvert;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpBindReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpStoreCreateReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpStorePageReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryPickUpStoreUpdateReqVO;
import com.frank.cloud.module.trade.mapper.DeliveryPickUpStoreMapper;
import com.frank.cloud.module.trade.service.DeliveryPickUpStoreService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.PICK_UP_STORE_NOT_EXISTS;

@Service
public class DeliveryPickUpStoreServiceImpl implements DeliveryPickUpStoreService {

    @Resource
    private DeliveryPickUpStoreMapper deliveryPickUpStoreMapper;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 创建自提门店
     *
     * @param createReqVO 创建自提门店请求
     * @return 自提门店 Id
     */
    @Override
    public Long createDeliveryPickUpStore(DeliveryPickUpStoreCreateReqVO createReqVO) {
        // 插入
        DeliveryPickUpStoreDO deliveryPickUpStore = DeliveryPickUpStoreConvert.INSTANCE.convert(createReqVO);
        deliveryPickUpStoreMapper.insert(deliveryPickUpStore);
        // 返回
        return deliveryPickUpStore.getId();
    }

    /**
     * 更新自提门店
     *
     * @param updateReqVO 更新自提门店请求
     */
    @Override
    public void updateDeliveryPickUpStore(DeliveryPickUpStoreUpdateReqVO updateReqVO) {
        // 校验自提门店是否存在
        validateDeliveryPickUpStoreExists(updateReqVO.getId());
        // 更新
        DeliveryPickUpStoreDO updateObj = DeliveryPickUpStoreConvert.INSTANCE.convert(updateReqVO);
        deliveryPickUpStoreMapper.updateById(updateObj);
    }

    /**
     * 删除自提门店
     *
     * @param id 自提门店 Id
     */
    @Override
    public void deleteDeliveryPickUpStore(Long id) {
        // 校验自提门店是否存在
        validateDeliveryPickUpStoreExists(id);
        // 删除
        deliveryPickUpStoreMapper.deleteById(id);
    }

    /**
     * 获取自提门店
     *
     * @param id 自提门店 Id
     * @return 自提门店
     */
    @Override
    public DeliveryPickUpStoreDO getDeliveryPickUpStore(Long id) {
        return deliveryPickUpStoreMapper.selectById(id);
    }

    /**
     * 获取指定状态的自提门店列表
     *
     * @param status 状态
     * @return 自提门店列表
     */
    @Override
    public List<DeliveryPickUpStoreDO> getDeliveryPickUpStoreListByStatus(Integer status) {
        return deliveryPickUpStoreMapper.selectListByStatus(status);
    }

    /**
     * 获取自提门店列表
     *
     * @param ids 自提门店列表 Ids
     * @return 自提门店列表
     */
    @Override
    public List<DeliveryPickUpStoreDO> getDeliveryPickUpStoreList(Collection<Long> ids) {
        return deliveryPickUpStoreMapper.selectByIds(ids);
    }

    /**
     * 获取自提门店分页列表
     *
     * @param pageVO 自提门店分页请求
     * @return 自提门店分页列表
     */
    @Override
    public PageResult<DeliveryPickUpStoreDO> getDeliveryPickUpStorePage(DeliveryPickUpStorePageReqVO pageVO) {
        return deliveryPickUpStoreMapper.selectPage(pageVO);
    }

    /**
     * 绑定自提店员
     *
     * @param bindReqVO 自提门店绑定核销人请求
     */
    @Override
    public void bindDeliveryPickUpStore(DeliveryPickUpBindReqVO bindReqVO) {
        // 1.1 校验自提门店是否存在
        validateDeliveryPickUpStoreExists(bindReqVO.getId());
        // 1.2 校验用户存在
        adminUserApi.validateUserList(bindReqVO.getVerifyUserIds()).checkError();

        // 2. 更新
        DeliveryPickUpStoreDO updateObj = BeanUtils.toBean(bindReqVO, DeliveryPickUpStoreDO.class);
        deliveryPickUpStoreMapper.updateById(updateObj);
    }

    /**
     * 校验自提门店是否存在
     *
     * @param id 自提门店 Id
     */
    private void validateDeliveryPickUpStoreExists(Long id) {
        DeliveryPickUpStoreDO deliveryPickUpStore = deliveryPickUpStoreMapper.selectById(id);
        if (deliveryPickUpStore == null) {
            throw exception(PICK_UP_STORE_NOT_EXISTS);
        }
    }
}
