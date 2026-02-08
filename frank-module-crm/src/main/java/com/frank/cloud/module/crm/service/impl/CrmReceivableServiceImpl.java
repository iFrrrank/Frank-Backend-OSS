package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ObjectUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.common.util.object.ObjectUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.BpmProcessInstanceApi;
import com.frank.cloud.module.api.dto.BpmProcessInstanceCreateReqDTO;
import com.frank.cloud.module.crm.entity.CrmContractDO;
import com.frank.cloud.module.crm.entity.CrmCustomerDO;
import com.frank.cloud.module.crm.entity.CrmReceivableDO;
import com.frank.cloud.module.crm.entity.CrmReceivablePlanDO;
import com.frank.cloud.module.crm.entity.bo.CrmPermissionCreateReqBO;
import com.frank.cloud.module.crm.entity.vo.CrmReceivablePageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmReceivableSaveReqVO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
import com.frank.cloud.module.crm.framework.redis.no.CrmNoRedisDAO;
import com.frank.cloud.module.crm.mapper.CrmReceivableMapper;
import com.frank.cloud.module.crm.service.CrmContractService;
import com.frank.cloud.module.crm.service.CrmPermissionService;
import com.frank.cloud.module.crm.service.CrmReceivablePlanService;
import com.frank.cloud.module.crm.service.CrmReceivableService;
import com.frank.cloud.module.enums.CrmAuditStatusEnum;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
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
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_CREATE_FAIL_CONTRACT_NOT_APPROVE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_CREATE_FAIL_PRICE_EXCEEDS_LIMIT;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_DELETE_FAIL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_DELETE_FAIL_IS_APPROVE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_NO_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_PLAN_EXISTS_RECEIVABLE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_PLAN_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_SUBMIT_FAIL_NOT_DRAFT;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECEIVABLE_UPDATE_FAIL_EDITING_PROHIBITED;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_RECEIVABLE_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_RECEIVABLE_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_RECEIVABLE_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_RECEIVABLE_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_RECEIVABLE_SUBMIT_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_RECEIVABLE_SUBMIT_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_RECEIVABLE_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_RECEIVABLE_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_RECEIVABLE_UPDATE_SUCCESS;

@Service
public class CrmReceivableServiceImpl implements CrmReceivableService {

    /**
     * BPM 合同审批流程标识
     */
    public static final String BPM_PROCESS_DEFINITION_KEY = "crm-receivable-audit";

    @Resource
    private CrmReceivableMapper receivableMapper;

    @Resource
    private CrmNoRedisDAO noRedisDAO;

    @Resource
    private CrmContractService contractService;

    @Resource
    @Lazy
    private CrmReceivablePlanService receivablePlanService;

    @Resource
    private CrmPermissionService permissionService;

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
    public Long createReceivable(CrmReceivableSaveReqVO createReqVO) {
        // 1.1 校验可回款金额超过上限
        validateReceivablePriceExceedsLimit(createReqVO);
        // 1.2 校验关联数据存在
        validateRelationDataExists(createReqVO);
        // 1.3 生成回款 Id
        String no = noRedisDAO.generate(CrmNoRedisDAO.RECEIVABLE_PREFIX);
        if (receivableMapper.selectByNo(no) != null) {
            throw exception(RECEIVABLE_NO_EXISTS);
        }

        // 2.1 插入回款
        CrmReceivableDO receivable = BeanUtils.toBean(createReqVO, CrmReceivableDO.class).setNo(no).setAuditStatus(CrmAuditStatusEnum.DRAFT.getStatus());
        receivableMapper.insert(receivable);
        // 2.2

        // 3. 创建数据权限
        permissionService.createPermission(new CrmPermissionCreateReqBO().setBizType(CrmBizTypeEnum.CRM_RECEIVABLE.getType())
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
     * 更新回款
     *
     * @param updateReqVO 更新回款请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_RECEIVABLE_TYPE, subType = CRM_RECEIVABLE_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = CRM_RECEIVABLE_UPDATE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_RECEIVABLE, bizId = "#updateReqVO.id", level = CrmPermissionLevelEnum.WRITE)
    public void updateReceivable(CrmReceivableSaveReqVO updateReqVO) {
        Assert.notNull(updateReqVO.getId(), "回款 Id 不能为空");
        // 不允许修改的字段
        updateReqVO.setOwnerUserId(null).setCustomerId(null).setContractId(null).setPlanId(null);
        // 1.1 校验存在
        CrmReceivableDO oldReceivable = validateReceivableExists(updateReqVO.getId());
        updateReqVO.setOwnerUserId(oldReceivable.getOwnerUserId()).setCustomerId(oldReceivable.getCustomerId()).setContractId(oldReceivable.getContractId()).setPlanId(oldReceivable.getPlanId());
        // 1.2 校验可回款金额超过上限
        validateReceivablePriceExceedsLimit(updateReqVO);

        // 1.3 只有草稿、审批中，可以编辑；
        if (!ObjectUtils.equalsAny(oldReceivable.getAuditStatus(), CrmAuditStatusEnum.DRAFT.getStatus(), CrmAuditStatusEnum.PROCESS.getStatus())) {
            throw exception(RECEIVABLE_UPDATE_FAIL_EDITING_PROHIBITED);
        }

        // 2. 更新回款
        CrmReceivableDO updateObj = BeanUtils.toBean(updateReqVO, CrmReceivableDO.class);
        receivableMapper.updateById(updateObj);

        // 3. 记录操作日志上下文
        // 避免操作日志出现“删除负责人”的情况
        updateReqVO.setOwnerUserId(oldReceivable.getOwnerUserId());
        LogRecordContext.putVariable("oldReceivable", oldReceivable);
        LogRecordContext.putVariable("period", getReceivablePeriod(oldReceivable.getPlanId()));
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(oldReceivable, CrmReceivableSaveReqVO.class));
    }

    /**
     * 删除回款
     *
     * @param id 回款 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_RECEIVABLE_TYPE, subType = CRM_RECEIVABLE_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = CRM_RECEIVABLE_DELETE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_RECEIVABLE, bizId = "#id", level = CrmPermissionLevelEnum.OWNER)
    public void deleteReceivable(Long id) {
        // 1.1 校验存在
        CrmReceivableDO receivable = validateReceivableExists(id);
        // 1.2 如果被 CrmReceivablePlanDO 所使用，则不允许删除
        if (receivable.getPlanId() != null && receivablePlanService.getReceivablePlan(receivable.getPlanId()) != null) {
            throw exception(RECEIVABLE_DELETE_FAIL);
        }
        // 1.3 审批通过时，不允许删除
        if (ObjUtil.equal(receivable.getAuditStatus(), CrmAuditStatusEnum.APPROVE.getStatus())) {
            throw exception(RECEIVABLE_DELETE_FAIL_IS_APPROVE);
        }

        // 2.1 删除回款
        receivableMapper.deleteById(id);
        // 2.2 删除数据权限
        permissionService.deletePermission(CrmBizTypeEnum.CRM_RECEIVABLE.getType(), id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("receivable", receivable);
        LogRecordContext.putVariable("period", getReceivablePeriod(receivable.getPlanId()));
    }

    /**
     * 获取回款
     *
     * @param id 回款 Id
     * @return 回款
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_RECEIVABLE, bizId = "#id", level = CrmPermissionLevelEnum.READ)
    public CrmReceivableDO getReceivable(Long id) {
        return receivableMapper.selectById(id);
    }

    /**
     * 获取回款分页列表
     *
     * @param pageReqVO 回款分页请求
     * @param userId    用户 Id
     * @return 回款分页列表
     */
    @Override
    public PageResult<CrmReceivableDO> getReceivablePage(CrmReceivablePageReqVO pageReqVO, Long userId) {
        return receivableMapper.selectPage(pageReqVO, userId);
    }

    /**
     * 基于指定客户获取回款分页列表
     * 数据权限：基于 {@link CrmCustomerDO} 读取
     *
     * @param pageReqVO 回款分页请求
     * @return 回款分页列表
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CUSTOMER, bizId = "#pageReqVO.customerId", level = CrmPermissionLevelEnum.READ)
    public PageResult<CrmReceivableDO> getReceivablePageByCustomerId(CrmReceivablePageReqVO pageReqVO) {
        return receivableMapper.selectPageByCustomerId(pageReqVO);
    }

    /**
     * 提交回款审批
     *
     * @param id     回款 Id
     * @param userId 用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_RECEIVABLE_TYPE, subType = CRM_RECEIVABLE_SUBMIT_SUB_TYPE, bizNo = "{{#id}}", success = CRM_RECEIVABLE_SUBMIT_SUCCESS)
    public void submitReceivable(Long id, Long userId) {
        // 1. 校验回款是否在审批
        CrmReceivableDO receivable = validateReceivableExists(id);
        if (ObjUtil.notEqual(receivable.getAuditStatus(), CrmAuditStatusEnum.DRAFT.getStatus())) {
            throw exception(RECEIVABLE_SUBMIT_FAIL_NOT_DRAFT);
        }

        // 2. 创建回款审批流程实例
        String processInstanceId = bpmProcessInstanceApi.createProcessInstance(userId, new BpmProcessInstanceCreateReqDTO()
                .setProcessDefinitionKey(BPM_PROCESS_DEFINITION_KEY).setBusinessKey(String.valueOf(id))).getCheckedData();

        // 3. 更新回款工作流 Id
        receivableMapper.updateById(new CrmReceivableDO().setId(id).setProcessInstanceId(processInstanceId).setAuditStatus(CrmAuditStatusEnum.PROCESS.getStatus()));

        // 4. 记录日志
        LogRecordContext.putVariable("receivableNo", receivable.getNo());
    }

    /**
     * 获取待审核回款数量
     *
     * @param userId 用户 Id
     * @return 待审核回款数量
     */
    @Override
    public Long getAuditReceivableCount(Long userId) {
        return receivableMapper.selectCountByAudit(userId);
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
     * 获取回款列表
     *
     * @param ids 回款 Ids
     * @return 回款列表
     */
    @Override
    public List<CrmReceivableDO> getReceivableList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return receivableMapper.selectByIds(ids);
    }

    /**
     * 校验可回款金额超过上限
     *
     * @param reqVO 回款请求
     */
    private void validateReceivablePriceExceedsLimit(CrmReceivableSaveReqVO reqVO) {
        // 1. 计算剩余可退款金额，不包括 reqVO 自身
        CrmContractDO contract = contractService.validateContract(reqVO.getContractId());
        List<CrmReceivableDO> receivables = receivableMapper.selectListByContractIdAndStatus(reqVO.getContractId(),
                Arrays.asList(CrmAuditStatusEnum.APPROVE.getStatus(), CrmAuditStatusEnum.PROCESS.getStatus()));
        if (reqVO.getId() != null) {
            receivables.removeIf(receivable -> ObjectUtil.equal(receivable.getId(), reqVO.getId()));
        }
        BigDecimal notReceivablePrice = contract.getTotalPrice().subtract(CollectionUtils.getSumValue(receivables, CrmReceivableDO::getPrice, BigDecimal::add, BigDecimal.ZERO));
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
    private void validateRelationDataExists(CrmReceivableSaveReqVO reqVO) {
        if (reqVO.getOwnerUserId() != null) {
            // 校验负责人存在
            adminUserApi.validateUser(reqVO.getOwnerUserId());
        }
        if (reqVO.getContractId() != null) {
            CrmContractDO contract = contractService.validateContract(reqVO.getContractId());
            if (ObjectUtil.notEqual(contract.getAuditStatus(), CrmAuditStatusEnum.APPROVE.getStatus())) {
                throw exception(RECEIVABLE_CREATE_FAIL_CONTRACT_NOT_APPROVE);
            }
            // 设置客户 Id
            reqVO.setCustomerId(contract.getCustomerId());
        }
        if (reqVO.getPlanId() != null) {
            CrmReceivablePlanDO receivablePlan = receivablePlanService.getReceivablePlan(reqVO.getPlanId());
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
        CrmReceivablePlanDO receivablePlan = receivablePlanService.getReceivablePlan(planId);
        return receivablePlan.getPeriod();
    }

    /**
     * 校验回款是否存在
     *
     * @param id 回款 Id
     * @return 回款
     */
    private CrmReceivableDO validateReceivableExists(Long id) {
        CrmReceivableDO receivable = receivableMapper.selectById(id);
        if (receivable == null) {
            throw exception(RECEIVABLE_NOT_EXISTS);
        }
        return receivable;
    }
}
