package com.frank.cloud.module.crm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.crm.entity.CrmCustomerPoolConfigDO;
import com.frank.cloud.module.crm.entity.vo.CrmCustomerPoolConfigSaveReqVO;
import com.frank.cloud.module.crm.mapper.CrmCustomerPoolConfigMapper;
import com.frank.cloud.module.crm.service.CrmCustomerPoolConfigService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_POOL_CONFIG_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_POOL_CONFIG_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_POOL_CONFIG_TYPE;

@Service
public class CrmCustomerPoolConfigServiceImpl implements CrmCustomerPoolConfigService {

    @Resource
    private CrmCustomerPoolConfigMapper customerPoolConfigMapper;

    /**
     * 获取客户公海配置
     *
     * @return 客户公海配置
     */
    @Override
    public CrmCustomerPoolConfigDO getCustomerPoolConfig() {
        return customerPoolConfigMapper.selectOne();
    }

    /**
     * 保存客户公海配置
     *
     * @param updateReqVO 更新客户公海规则设置请求
     */
    @Override
    @LogRecord(type = CRM_CUSTOMER_POOL_CONFIG_TYPE, subType = CRM_CUSTOMER_POOL_CONFIG_SUB_TYPE, bizNo = "{{#poolConfigId}}", success = CRM_CUSTOMER_POOL_CONFIG_SUCCESS)
    public void updateCustomerPoolConfig(CrmCustomerPoolConfigSaveReqVO updateReqVO) {
        // 1. 存在，则进行更新
        CrmCustomerPoolConfigDO dbConfig = getCustomerPoolConfig();
        CrmCustomerPoolConfigDO poolConfig = BeanUtils.toBean(updateReqVO, CrmCustomerPoolConfigDO.class);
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
