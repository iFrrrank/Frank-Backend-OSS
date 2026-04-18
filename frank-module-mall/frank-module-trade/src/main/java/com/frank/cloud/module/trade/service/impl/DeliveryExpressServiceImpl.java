package com.frank.cloud.module.trade.service.impl;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.trade.entity.DeliveryExpressDO;
import com.frank.cloud.module.trade.entity.convert.DeliveryExpressConvert;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressCreateReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressExportReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressPageReqVO;
import com.frank.cloud.module.trade.entity.vo.DeliveryExpressUpdateReqVO;
import com.frank.cloud.module.trade.mapper.DeliveryExpressMapper;
import com.frank.cloud.module.trade.service.DeliveryExpressService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EXPRESS_CODE_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EXPRESS_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EXPRESS_STATUS_NOT_ENABLE;

@Service
public class DeliveryExpressServiceImpl implements DeliveryExpressService {

    @Resource
    private DeliveryExpressMapper deliveryExpressMapper;

    /**
     * 创建快递公司
     *
     * @param createReqVO 创建快递公司请求
     * @return 快递公司 Id
     */
    @Override
    public Long createDeliveryExpress(DeliveryExpressCreateReqVO createReqVO) {
        // 校验快递公司编码是否唯一
        validateExpressCodeUnique(createReqVO.getCode(), null);
        // 插入
        DeliveryExpressDO deliveryExpress = DeliveryExpressConvert.INSTANCE.convert(createReqVO);
        deliveryExpressMapper.insert(deliveryExpress);
        // 返回
        return deliveryExpress.getId();
    }

    /**
     * 更新快递公司
     *
     * @param updateReqVO 更新快递公司请求
     */
    @Override
    public void updateDeliveryExpress(DeliveryExpressUpdateReqVO updateReqVO) {
        // 校验快递公司是否存在
        validateDeliveryExpressExists(updateReqVO.getId());
        // 校验快递公司编码是否唯一
        validateExpressCodeUnique(updateReqVO.getCode(), updateReqVO.getId());
        // 更新
        DeliveryExpressDO updateObj = DeliveryExpressConvert.INSTANCE.convert(updateReqVO);
        deliveryExpressMapper.updateById(updateObj);
    }

    /**
     * 删除快递公司
     *
     * @param id 快递公司 Id
     */
    @Override
    public void deleteDeliveryExpress(Long id) {
        // 校验快递公司是否存在
        validateDeliveryExpressExists(id);
        // 删除
        deliveryExpressMapper.deleteById(id);
    }

    /**
     * 获取指定状态的快递公司列表
     *
     * @param status 状态
     * @return 快递公司列表
     */
    @Override
    public List<DeliveryExpressDO> getDeliveryExpressListByStatus(Integer status) {
        return deliveryExpressMapper.selectListByStatus(status);
    }

    /**
     * 获取快递公司分页列表
     *
     * @param pageVO 快递公司分页请求
     * @return 快递公司分页列表
     */
    @Override
    public PageResult<DeliveryExpressDO> getDeliveryExpressPage(DeliveryExpressPageReqVO pageVO) {
        return deliveryExpressMapper.selectPage(pageVO);
    }

    /**
     * 获取快递公司详情
     *
     * @param id 快递公司 Id
     * @return 快递公司
     */
    @Override
    public DeliveryExpressDO getDeliveryExpress(Long id) {
        return deliveryExpressMapper.selectById(id);
    }

    /**
     * 导出快递公司 Excel
     *
     * @param exportReqVO 导出快递公司请求
     */
    @Override
    public List<DeliveryExpressDO> getDeliveryExpressList(DeliveryExpressExportReqVO exportReqVO) {
        return deliveryExpressMapper.selectList(exportReqVO);
    }

    /**
     * 校验快递公司是否合法
     *
     * @param id 快递公司 Id
     * @return 快递公司
     */
    @Override
    public DeliveryExpressDO validateDeliveryExpress(Long id) {
        DeliveryExpressDO deliveryExpress = deliveryExpressMapper.selectById(id);
        if (deliveryExpress == null) {
            throw exception(EXPRESS_NOT_EXISTS);
        }
        if (deliveryExpress.getStatus().equals(CommonStatusEnum.DISABLE.getStatus())) {
            throw exception(EXPRESS_STATUS_NOT_ENABLE);
        }
        return deliveryExpress;
    }

    /**
     * 校验快递公司编码是否唯一
     *
     * @param code 快递公司编码
     * @param id   快递公司 Id
     */
    private void validateExpressCodeUnique(String code, Long id) {
        DeliveryExpressDO express = deliveryExpressMapper.selectByCode(code);
        if (express == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的快递公司
        if (id == null) {
            throw exception(EXPRESS_CODE_DUPLICATE);
        }
        if (!express.getId().equals(id)) {
            throw exception(EXPRESS_CODE_DUPLICATE);
        }
    }

    /**
     * 校验快递公司是否存在
     *
     * @param id 快递公司 Id
     */
    private void validateDeliveryExpressExists(Long id) {
        if (deliveryExpressMapper.selectById(id) == null) {
            throw exception(EXPRESS_NOT_EXISTS);
        }
    }
}
