package com.frank.cloud.module.crm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.crm.entity.CustomerPoolConfigDO;
import com.frank.cloud.module.crm.entity.vo.CustomerPoolConfigSaveReqVO;
import com.frank.cloud.module.crm.mapper.CustomerPoolConfigMapper;
import com.frank.cloud.module.crm.service.CustomerPoolConfigService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_CUSTOMER_POOL_CONFIG_SUB_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_CUSTOMER_POOL_CONFIG_SUCCESS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_CUSTOMER_POOL_CONFIG_TYPE;

@Service
public class CustomerPoolConfigServiceImpl implements CustomerPoolConfigService {

    @Resource
    private CustomerPoolConfigMapper customerPoolConfigMapper;

    /**
     * 获取客户公海配置
     *
     * @return 客户公海配置
     */
    @Override
    public CustomerPoolConfigDO getCustomerPoolConfig() {
        return customerPoolConfigMapper.selectOne();
    }

    /**
     * 保存客户公海配置
     *
     * @param updateReqVO 更新客户公海规则设置请求
     */
    @Override
    @LogRecord(type = CRM_CUSTOMER_POOL_CONFIG_TYPE, subType = CRM_CUSTOMER_POOL_CONFIG_SUB_TYPE, bizNo = "{{#poolConfigId}}", success = CRM_CUSTOMER_POOL_CONFIG_SUCCESS)
    public void updateCustomerPoolConfig(CustomerPoolConfigSaveReqVO updateReqVO) {
        // 1. 存在，则进行更新
        CustomerPoolConfigDO dbConfig = getCustomerPoolConfig();
        CustomerPoolConfigDO poolConfig = BeanUtils.toBean(updateReqVO, CustomerPoolConfigDO.class);
        if (Objects.nonNull(dbConfig)) {
            customerPoolConfigMapper.updateById(poolConfig.setId(dbConfig.getId()));
            // 记录操作日志上下文
            LogRecordContext.putVariable("isPoolConfigUpdate", Boolean.TRUE);
            LogRecordContext.putVariable("poolConfigId", poolConfig.getId());
            return;
        }

        // 2. 不存在，则进行插入
        customerPoolConfigMapper.insert(poolConfig);
        // 记录操作日志上下文
        LogRecordContext.putVariable("isPoolConfigUpdate", Boolean.FALSE);
        LogRecordContext.putVariable("poolConfigId", poolConfig.getId());
    }
}
