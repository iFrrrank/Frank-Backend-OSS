package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.BpmProcessInstanceApi;
import com.frank.cloud.module.crm.entity.ContractDO;
import com.frank.cloud.module.crm.entity.ReceivableDO;
import com.frank.cloud.module.crm.entity.ReceivablePlanDO;
import com.frank.cloud.module.crm.entity.bo.PermissionCreateReqBO;
import com.frank.cloud.module.crm.entity.vo.ReceivableSaveReqVO;
import com.frank.cloud.module.crm.framework.redis.no.CrmNoRedisDAO;
import com.frank.cloud.module.crm.mapper.ReceivableMapper;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.crm.service.ReceivablePlanService;
import com.frank.cloud.module.crm.service.ReceivableService;
import com.frank.cloud.module.enums.CrmAuditStatusEnum;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_RECEIVABLE_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_RECEIVABLE_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_RECEIVABLE_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_CREATE_FAIL_CONTRACT_NOT_APPROVE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_CREATE_FAIL_PRICE_EXCEEDS_LIMIT;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_NO_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_PLAN_EXISTS_RECEIVABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_PLAN_NOT_EXISTS;

@Service
public class ReceivableServiceImpl implements ReceivableService {

    /**
     * BPM 合同审批流程标识
     */
    public static final String BPM_PROCESS_DEFINITION_KEY = "crm-receivable-audit";

    @Resource
    private ReceivableMapper receivableMapper;

    @Resource
    private CrmNoRedisDAO noRedisDAO;

    @Resource
    private ContractService contractService;

    @Resource
    @Lazy
    private ReceivablePlanService receivablePlanService;

    @Resource
    private PermissionService permissionService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    /**
     * 创建回款
     *
     * @param createReqVO 创建回款请求
     * @return 回款 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_RECEIVABLE_TYPE, subType = CRM_RECEIVABLE_CREATE_SUB_TYPE, bizNo = "{{#receivable.id}}", success = CRM_RECEIVABLE_CREATE_SUCCESS)
    public Long createReceivable(ReceivableSaveReqVO createReqVO) {
        // 1.1 校验可回款金额超过上限
        validateReceivablePriceExceedsLimit(createReqVO);
        // 1.2 校验关联数据存在
        validateRelationDataExists(createReqVO);
        // 1.3 生成回款编号
        String no = noRedisDAO.generate(CrmNoRedisDAO.RECEIVABLE_PREFIX);
        if (receivableMapper.selectByNo(no) != null) {
            throw exception(RECEIVABLE_NO_EXISTS);
        }

        // 2.1 插入回款
        ReceivableDO receivable = BeanUtils.toBean(createReqVO, ReceivableDO.class).setNo(no).setAuditStatus(CrmAuditStatusEnum.DRAFT.getStatus());
        receivableMapper.insert(receivable);
        // 2.2

        // 3. 创建数据权限
        permissionService.createPermission(new PermissionCreateReqBO().setBizType(CrmBizTypeEnum.CRM_RECEIVABLE.getType())
                .setBizId(receivable.getId()).setUserId(createReqVO.getOwnerUserId())
                // 设置当前操作的人为负责人
                .setLevel(CrmPermissionLevelEnum.OWNER.getLevel()));

        // 4. 更新关联的回款计划
        if (createReqVO.getPlanId() != null) {
            receivablePlanService.updateReceivablePlanReceivableId(receivable.getPlanId(), receivable.getId());
        }

        // 5. 记录操作日志上下文
        LogRecordContext.putVariable("receivable", receivable);
        LogRecordContext.putVariable("period", getReceivablePeriod(receivable.getPlanId()));
        return receivable.getId();
    }

    /**
     * 通过合同 Id 查询回款数量
     *
     * @param contractId 合同 Id
     * @return 回款数量
     */
    @Override
    public Long getReceivableCountByContractId(Long contractId) {
        return receivableMapper.selectCountByContractId(contractId);
    }

    /**
     * 获取合同已回款金额 Map
     *
     * @param contractIds 合同 Ids
     * @return 回款金额 Map
     */
    @Override
    public Map<Long, BigDecimal> getReceivablePriceMapByContractId(Collection<Long> contractIds) {
        return receivableMapper.selectReceivablePriceMapByContractId(contractIds);
    }

    /**
     * 校验可回款金额超过上限
     *
     * @param reqVO 回款请求
     */
    private void validateReceivablePriceExceedsLimit(ReceivableSaveReqVO reqVO) {
        // 1. 计算剩余可退款金额，不包括 reqVO 自身
        ContractDO contract = contractService.validateContract(reqVO.getContractId());
        List<ReceivableDO> receivables = receivableMapper.selectListByContractIdAndStatus(reqVO.getContractId(),
                Arrays.asList(CrmAuditStatusEnum.APPROVE.getStatus(), CrmAuditStatusEnum.PROCESS.getStatus()));
        if (reqVO.getId() != null) {
            receivables.removeIf(receivable -> ObjectUtil.equal(receivable.getId(), reqVO.getId()));
        }
        BigDecimal notReceivablePrice = contract.getTotalPrice().subtract(CollectionUtils.getSumValue(receivables, ReceivableDO::getPrice, BigDecimal::add, BigDecimal.ZERO));
        // 2. 校验金额是否超过
        if (reqVO.getPrice().compareTo(notReceivablePrice) > 0) {
            throw exception(RECEIVABLE_CREATE_FAIL_PRICE_EXCEEDS_LIMIT, notReceivablePrice);
        }
    }

    /**
     * 校验关联数据是否存在
     *
     * @param reqVO 回款请求
     */
    private void validateRelationDataExists(ReceivableSaveReqVO reqVO) {
        if (reqVO.getOwnerUserId() != null) {
            // 校验负责人存在
            adminUserApi.validateUser(reqVO.getOwnerUserId());
        }
        if (reqVO.getContractId() != null) {
            ContractDO contract = contractService.validateContract(reqVO.getContractId());
            if (ObjectUtil.notEqual(contract.getAuditStatus(), CrmAuditStatusEnum.APPROVE.getStatus())) {
                throw exception(RECEIVABLE_CREATE_FAIL_CONTRACT_NOT_APPROVE);
            }
            // 设置客户 Id
            reqVO.setCustomerId(contract.getCustomerId());
        }
        if (reqVO.getPlanId() != null) {
            ReceivablePlanDO receivablePlan = receivablePlanService.getReceivablePlan(reqVO.getPlanId());
            if (receivablePlan == null) {
                throw exception(RECEIVABLE_PLAN_NOT_EXISTS);
            }
            if (receivablePlan.getReceivableId() != null) {
                throw exception(RECEIVABLE_PLAN_EXISTS_RECEIVABLE);
            }
        }
    }

    /**
     * 获取回款期数
     *
     * @param planId 回款计划 Id
     * @return 回款期数
     */
    private Integer getReceivablePeriod(Long planId) {
        if (Objects.isNull(planId)) {
            return null;
        }
        ReceivablePlanDO receivablePlan = receivablePlanService.getReceivablePlan(planId);
        return receivablePlan.getPeriod();
    }
}
