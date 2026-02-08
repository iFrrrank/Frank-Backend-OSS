package com.frank.cloud.module.crm.service.impl;

import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.crm.entity.CrmContractConfigDO;
import com.frank.cloud.module.crm.entity.vo.CrmContractConfigSaveReqVO;
import com.frank.cloud.module.crm.mapper.CrmContractConfigMapper;
import com.frank.cloud.module.crm.service.CrmContractConfigService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_CONFIG_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_CONFIG_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_CONFIG_TYPE;

@Service
public class CrmContractConfigServiceImpl implements CrmContractConfigService {

    @Resource
    private CrmContractConfigMapper contractConfigMapper;

    /**
     * 获取合同配置
     *
     * @return 合同配置
     */
    @Override
    public CrmContractConfigDO getContractConfig() {
        return contractConfigMapper.selectOne();
    }

    /**
     * 保存合同配置
     *
     * @param saveReqVO 合同配置更新请求
     */
    @Override
    @LogRecord(type = CRM_CONTRACT_CONFIG_TYPE, subType = CRM_CONTRACT_CONFIG_SUB_TYPE, bizNo = "{{#configId}}", success = CRM_CONTRACT_CONFIG_SUCCESS)
    public void saveContractConfig(CrmContractConfigSaveReqVO saveReqVO) {
        // 1. 存在，则进行更新
        CrmContractConfigDO dbConfig = getContractConfig();
        CrmContractConfigDO config = BeanUtils.toBean(saveReqVO, CrmContractConfigDO.class);
        if (Objects.nonNull(dbConfig)) {
            contractConfigMapper.updateById(config.setId(dbConfig.getId()));
            // 记录操作日志上下文
            LogRecordContext.putVariable("isConfigUpdate", Boolean.TRUE);
            LogRecordContext.putVariable("configId", config.getId());
            return;
        }

        // 2. 不存在，则进行插入
        contractConfigMapper.insert(config);
        // 记录操作日志上下文
        LogRecordContext.putVariable("isConfigUpdate", Boolean.FALSE);
        LogRecordContext.putVariable("configId", config.getId());
    }
}
