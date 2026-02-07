package com.frank.cloud.module.erp.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.erp.entity.ErpCustomerDO;
import com.frank.cloud.module.erp.entity.vo.ErpCustomerPageReqVO;
import com.frank.cloud.module.erp.entity.vo.ErpCustomerSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface ErpCustomerService {

    /**
     * 创建客户
     *
     * @param createReqVO 创建客户请求
     * @return 客户 Id
     */
    Long createCustomer(@Valid ErpCustomerSaveReqVO createReqVO);

    /**
     * 更新客户
     *
     * @param updateReqVO 更新客户请求
     */
    void updateCustomer(@Valid ErpCustomerSaveReqVO updateReqVO);

    /**
     * 删除客户
     *
     * @param id 客户 Id
     */
    void deleteCustomer(Long id);

    /**
     * 获取客户
     *
     * @param id 客户 Id
     * @return 客户
     */
    ErpCustomerDO getCustomer(Long id);

    /**
     * 获取客户分页列表
     *
     * @param pageReqVO 客户分页请求
     * @return 客户分页列表
     */
    PageResult<ErpCustomerDO> getCustomerPage(@Valid ErpCustomerPageReqVO pageReqVO);

    /**
     * 获取指定状态的客户列表
     *
     * @param status 状态
     * @return 客户列表
     */
    List<ErpCustomerDO> getCustomerListByStatus(Integer status);

    /**
     * 校验客户
     *
     * @param id 客户 Id
     * @return 客户
     */
    ErpCustomerDO validateCustomer(Long id);

    /**
     * 获取客户 Map
     *
     * @param ids 客户 Ids
     * @return 客户 Map
     */
    default Map<Long, ErpCustomerDO> getCustomerMap(Collection<Long> ids) {
        return convertMap(getCustomerList(ids), ErpCustomerDO::getId);
    }

    /**
     * 获取客户列表
     *
     * @param ids 客户 Ids
     * @return 客户列表
     */
    List<ErpCustomerDO> getCustomerList(Collection<Long> ids);
}
