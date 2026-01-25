package com.frank.cloud.module.crm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.CustomerLimitConfigDO;
import com.frank.cloud.module.crm.entity.vo.CustomerLimitConfigPageReqVO;
import com.frank.cloud.module.crm.entity.vo.CustomerLimitConfigSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface CustomerLimitConfigService {

    /**
     * 创建客户限制配置
     *
     * @param createReqVO 创建客户限制配置请求
     * @return 客户限制配置 Id
     */
    Long createCustomerLimitConfig(@Valid CustomerLimitConfigSaveReqVO createReqVO);

    /**
     * 更新客户限制配置
     *
     * @param updateReqVO 更新客户限制配置请求
     */
    void updateCustomerLimitConfig(@Valid CustomerLimitConfigSaveReqVO updateReqVO);

    /**
     * 删除客户限制配置
     *
     * @param id 客户限制配置 Id
     */
    void deleteCustomerLimitConfig(Long id);

    /**
     * 获取客户限制配置
     *
     * @param id 客户限制配置 Id
     * @return 客户限制配置
     */
    CustomerLimitConfigDO getCustomerLimitConfig(Long id);

    /**
     * 获取客户限制配置分页列表
     *
     * @param pageVO 客户限制配置分页请求
     * @return 客户限制配置分页列表
     */
    PageResult<CustomerLimitConfigDO> getCustomerLimitConfigPage(@Valid CustomerLimitConfigPageReqVO pageVO);

    /**
     * 查询用户对应的配置列表
     *
     * @param type   类型
     * @param userId 用户 Id
     * @return 客户限制配置
     */
    List<CustomerLimitConfigDO> getCustomerLimitConfigListByUserId(Integer type, Long userId);
}
