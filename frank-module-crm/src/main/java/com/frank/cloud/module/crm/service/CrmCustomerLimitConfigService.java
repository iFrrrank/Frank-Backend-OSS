package com.frank.cloud.module.crm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.CrmCustomerLimitConfigDO;
import com.frank.cloud.module.crm.entity.vo.CrmCustomerLimitConfigPageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmCustomerLimitConfigSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface CrmCustomerLimitConfigService {

    /**
     * 创建客户限制配置
     *
     * @param createReqVO 创建客户限制配置请求
     * @return 客户限制配置 Id
     */
    Long createCustomerLimitConfig(@Valid CrmCustomerLimitConfigSaveReqVO createReqVO);

    /**
     * 更新客户限制配置
     *
     * @param updateReqVO 更新客户限制配置请求
     */
    void updateCustomerLimitConfig(@Valid CrmCustomerLimitConfigSaveReqVO updateReqVO);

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
    CrmCustomerLimitConfigDO getCustomerLimitConfig(Long id);

    /**
     * 获取客户限制配置分页列表
     *
     * @param pageVO 客户限制配置分页请求
     * @return 客户限制配置分页列表
     */
    PageResult<CrmCustomerLimitConfigDO> getCustomerLimitConfigPage(@Valid CrmCustomerLimitConfigPageReqVO pageVO);

    /**
     * 查询用户对应的配置列表
     *
     * @param type   类型
     * @param userId 用户 Id
     * @return 客户限制配置
     */
    List<CrmCustomerLimitConfigDO> getCustomerLimitConfigListByUserId(Integer type, Long userId);
}
