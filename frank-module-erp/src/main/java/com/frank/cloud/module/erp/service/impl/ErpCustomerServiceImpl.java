package com.frank.cloud.module.erp.service.impl;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.erp.entity.ErpCustomerDO;
import com.frank.cloud.module.erp.entity.vo.ErpCustomerPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpCustomerSaveReqVO;
import com.frank.cloud.module.erp.mapper.ErpCustomerMapper;
import com.frank.cloud.module.erp.service.ErpCustomerService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_NOT_ENABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_NOT_EXISTS;

@Service
public class ErpCustomerServiceImpl implements ErpCustomerService {

    @Resource
    private ErpCustomerMapper customerMapper;

    /**
     * 创建客户
     *
     * @param createReqVO 创建客户请求
     * @return 客户 Id
     */
    @Override
    public Long createCustomer(ErpCustomerSaveReqVO createReqVO) {
        // 插入
        ErpCustomerDO customer = BeanUtils.toBean(createReqVO, ErpCustomerDO.class);
        customerMapper.insert(customer);
        // 返回
        return customer.getId();
    }

    /**
     * 更新客户
     *
     * @param updateReqVO 更新客户请求
     */
    @Override
    public void updateCustomer(ErpCustomerSaveReqVO updateReqVO) {
        // 校验客户是否存在
        validateCustomerExists(updateReqVO.getId());
        // 更新
        ErpCustomerDO updateObj = BeanUtils.toBean(updateReqVO, ErpCustomerDO.class);
        customerMapper.updateById(updateObj);
    }

    /**
     * 删除客户
     *
     * @param id 客户 Id
     */
    @Override
    public void deleteCustomer(Long id) {
        // 校验客户是否存在
        validateCustomerExists(id);
        // 删除
        customerMapper.deleteById(id);
    }

    /**
     * 获取客户
     *
     * @param id 客户 Id
     * @return 客户
     */
    @Override
    public ErpCustomerDO getCustomer(Long id) {
        return customerMapper.selectById(id);
    }

    /**
     * 获取客户分页列表
     *
     * @param pageReqVO 客户分页请求
     * @return 客户分页列表
     */
    @Override
    public PageResult<ErpCustomerDO> getCustomerPage(ErpCustomerPageReqVO pageReqVO) {
        return customerMapper.selectPage(pageReqVO);
    }

    /**
     * 获取指定状态的客户列表
     *
     * @param status 状态
     * @return 客户列表
     */
    @Override
    public List<ErpCustomerDO> getCustomerListByStatus(Integer status) {
        return customerMapper.selectListByStatus(status);
    }

    /**
     * 校验客户
     *
     * @param id 客户 Id
     * @return 客户
     */
    @Override
    public ErpCustomerDO validateCustomer(Long id) {
        ErpCustomerDO customer = customerMapper.selectById(id);
        if (customer == null) {
            throw exception(CUSTOMER_NOT_EXISTS);
        }
        if (CommonStatusEnum.isDisable(customer.getStatus())) {
            throw exception(CUSTOMER_NOT_ENABLE, customer.getName());
        }
        return customer;
    }

    /**
     * 获取客户列表
     *
     * @param ids 客户 Ids
     * @return 客户列表
     */
    @Override
    public List<ErpCustomerDO> getCustomerList(Collection<Long> ids) {
        return customerMapper.selectByIds(ids);
    }

    /**
     * 校验客户是否存在
     *
     * @param id 客户 Id
     */
    private void validateCustomerExists(Long id) {
        if (customerMapper.selectById(id) == null) {
            throw exception(CUSTOMER_NOT_EXISTS);
        }
    }
}
