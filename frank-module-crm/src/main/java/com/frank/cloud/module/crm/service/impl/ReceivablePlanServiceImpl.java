package com.frank.cloud.module.crm.service.impl;

import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.crm.entity.ReceivablePlanDO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
import com.frank.cloud.module.crm.mapper.ReceivablePlanMapper;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.crm.service.ReceivablePlanService;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_PLAN_NOT_EXISTS;

@Service
public class ReceivablePlanServiceImpl implements ReceivablePlanService {

    @Resource
    private ReceivablePlanMapper receivablePlanMapper;

    @Resource
    private ContractService contractService;

    @Resource
    private PermissionService permissionService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 获取回款计划
     *
     * @param id 回款计划 Id
     * @return 回款计划
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_RECEIVABLE_PLAN, bizId = "#id", level = CrmPermissionLevelEnum.READ)
    public ReceivablePlanDO getReceivablePlan(Long id) {
        return receivablePlanMapper.selectById(id);
    }

    /**
     * 更新回款计划关联的回款 Id
     *
     * @param id           回款计划 Id
     * @param receivableId 回款 Id
     */
    @Override
    public void updateReceivablePlanReceivableId(Long id, Long receivableId) {
        // 校验存在
        validateReceivablePlanExists(id);
        // 更新回款计划
        receivablePlanMapper.updateById(new ReceivablePlanDO().setId(id).setReceivableId(receivableId));
    }

    /**
     * 校验回款计划是否存在
     *
     * @param id 回款计划 Id
     * @return 回款计划
     */
    private ReceivablePlanDO validateReceivablePlanExists(Long id) {
        ReceivablePlanDO receivablePlan = receivablePlanMapper.selectById(id);
        if (receivablePlan == null) {
            throw exception(RECEIVABLE_PLAN_NOT_EXISTS);
        }
        return receivablePlan;
    }
}
