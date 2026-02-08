package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.number.MoneyUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.common.util.object.ObjectUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.BpmProcessInstanceApi;
import com.frank.cloud.module.api.dto.BpmProcessInstanceCreateReqDTO;
import com.frank.cloud.module.crm.entity.CrmBusinessDO;
import com.frank.cloud.module.crm.entity.CrmContractConfigDO;
import com.frank.cloud.module.crm.entity.CrmContractDO;
import com.frank.cloud.module.crm.entity.CrmContractProductDO;
import com.frank.cloud.module.crm.entity.CrmCustomerDO;
import com.frank.cloud.module.crm.entity.bo.CrmPermissionCreateReqBO;
import com.frank.cloud.module.crm.entity.bo.CrmPermissionTransferReqBO;
import com.frank.cloud.module.crm.entity.vo.CrmContractPageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmContractSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmContractTransferReqVO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
import com.frank.cloud.module.crm.framework.redis.no.CrmNoRedisDAO;
import com.frank.cloud.module.crm.mapper.CrmContractMapper;
import com.frank.cloud.module.crm.mapper.CrmContractProductMapper;
import com.frank.cloud.module.crm.service.CrmBusinessService;
import com.frank.cloud.module.crm.service.CrmContactService;
import com.frank.cloud.module.crm.service.CrmContractConfigService;
import com.frank.cloud.module.crm.service.CrmContractService;
import com.frank.cloud.module.crm.service.CrmCustomerService;
import com.frank.cloud.module.crm.service.CrmPermissionService;
import com.frank.cloud.module.crm.service.CrmProductService;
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
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.diffList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getSumValue;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CONTRACT_DELETE_FAIL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CONTRACT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CONTRACT_NO_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CONTRACT_SUBMIT_FAIL_NOT_DRAFT;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CONTRACT_UPDATE_FAIL_NOT_DRAFT;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_FOLLOW_UP_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_FOLLOW_UP_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_SUBMIT_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_SUBMIT_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_TRANSFER_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_TRANSFER_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_UPDATE_SUCCESS;

@Service
public class CrmContractServiceImpl implements CrmContractService {

    /**
     * BPM 合同审批流程标识
     */
    public static final String BPM_PROCESS_DEFINITION_KEY = "crm-contract-audit";

    @Resource
    private CrmContractMapper contractMapper;

    @Resource
    private CrmContractProductMapper contractProductMapper;

    @Resource
    private CrmPermissionService permissionService;

    @Resource
    private CrmProductService productService;

    @Resource
    private CrmCustomerService customerService;

    @Resource
    private CrmBusinessService businessService;

    @Resource
    private CrmContactService contactService;

    @Resource
    private CrmContractConfigService contractConfigService;

    @Resource
    @Lazy
    private CrmReceivableService receivableService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Resource
    private CrmNoRedisDAO noRedisDAO;

    /**
     * 创建合同
     *
     * @param createReqVO 创建合同请求
     * @param userId      用户 Id
     * @return 合同 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CONTRACT_TYPE, subType = CRM_CONTRACT_CREATE_SUB_TYPE, bizNo = "{{#contract.id}}", success = CRM_CONTRACT_CREATE_SUCCESS)
    public Long createContract(CrmContractSaveReqVO createReqVO, Long userId) {
        // 1.1 校验产品项的有效性
        List<CrmContractProductDO> contractProducts = validateContractProducts(createReqVO.getProducts());
        // 1.2 校验关联字段
        validateRelationDataExists(createReqVO);
        // 1.3 生成序号
        String no = noRedisDAO.generate(CrmNoRedisDAO.CONTRACT_NO_PREFIX);
        if (contractMapper.selectByNo(no) != null) {
            throw exception(CONTRACT_NO_EXISTS);
        }

        // 2.1 插入合同
        CrmContractDO contract = BeanUtils.toBean(createReqVO, CrmContractDO.class).setNo(no);
        calculateTotalPrice(contract, contractProducts);
        contractMapper.insert(contract);
        // 2.2 插入合同关联商品
        if (CollUtil.isNotEmpty(contractProducts)) {
            contractProducts.forEach(item -> item.setContractId(contract.getId()));
            contractProductMapper.insertBatch(contractProducts);
        }

        // 3. 创建数据权限
        permissionService.createPermission(new CrmPermissionCreateReqBO().setUserId(contract.getOwnerUserId())
                .setBizType(CrmBizTypeEnum.CRM_CONTRACT.getType()).setBizId(contract.getId())
                .setLevel(CrmPermissionLevelEnum.OWNER.getLevel()));

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("contract", contract);
        return contract.getId();
    }

    /**
     * 更新合同
     *
     * @param updateReqVO 更新合同请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CONTRACT_TYPE, subType = CRM_CONTRACT_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = CRM_CONTRACT_UPDATE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTRACT, bizId = "#updateReqVO.id", level = CrmPermissionLevelEnum.WRITE)
    public void updateContract(CrmContractSaveReqVO updateReqVO) {
        Assert.notNull(updateReqVO.getId(), "合同 Id 不能为空");
        // 不允许更新的字段
        updateReqVO.setOwnerUserId(null);
        // 1.1 校验存在
        CrmContractDO oldContract = validateContractExists(updateReqVO.getId());
        // 1.2 只有草稿、审批中，可以编辑；
        if (!ObjectUtils.equalsAny(oldContract.getAuditStatus(), CrmAuditStatusEnum.DRAFT.getStatus(), CrmAuditStatusEnum.PROCESS.getStatus())) {
            throw exception(CONTRACT_UPDATE_FAIL_NOT_DRAFT);
        }
        // 1.3 校验产品项的有效性
        List<CrmContractProductDO> contractProducts = validateContractProducts(updateReqVO.getProducts());
        // 1.4 校验关联字段
        validateRelationDataExists(updateReqVO);

        // 2.1 更新合同
        CrmContractDO updateObj = BeanUtils.toBean(updateReqVO, CrmContractDO.class);
        calculateTotalPrice(updateObj, contractProducts);
        contractMapper.updateById(updateObj);
        // 2.2 更新合同关联商品
        updateContractProduct(updateReqVO.getId(), contractProducts);

        // 3. 记录操作日志上下文
        // 避免操作日志出现“删除负责人”的情况
        updateReqVO.setOwnerUserId(oldContract.getOwnerUserId());
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(oldContract, CrmContractSaveReqVO.class));
        LogRecordContext.putVariable("contractName", oldContract.getName());
    }

    /**
     * 删除合同
     *
     * @param id 合同 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CONTRACT_TYPE, subType = CRM_CONTRACT_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = CRM_CONTRACT_DELETE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTRACT, bizId = "#id", level = CrmPermissionLevelEnum.OWNER)
    public void deleteContract(Long id) {
        // 1.1 校验存在
        CrmContractDO contract = validateContractExists(id);
        // 1.2 如果被 CrmReceivableDO 所使用，则不允许删除
        if (receivableService.getReceivableCountByContractId(contract.getId()) > 0) {
            throw exception(CONTRACT_DELETE_FAIL);
        }

        // 2.1 删除合同
        contractMapper.deleteById(id);
        // 2.2 删除数据权限
        permissionService.deletePermission(CrmBizTypeEnum.CRM_CONTRACT.getType(), id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("contractName", contract.getName());
    }

    /**
     * 获取合同
     *
     * @param id 合同 Id
     * @return 合同
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTRACT, bizId = "#id", level = CrmPermissionLevelEnum.READ)
    public CrmContractDO getContract(Long id) {
        return contractMapper.selectById(id);
    }

    /**
     * 获取合同分页列表
     * 数据权限：基于 {@link CrmContractDO} 读取
     *
     * @param pageReqVO 合同分页请求
     * @param userId    用户 Id
     * @return 合同分页列表
     */
    @Override
    public PageResult<CrmContractDO> getContractPage(CrmContractPageReqVO pageReqVO, Long userId) {
        // 1. 即将到期，需要查询合同配置
        CrmContractConfigDO config = null;
        if (CrmContractPageReqVO.EXPIRY_TYPE_ABOUT_TO_EXPIRE.equals(pageReqVO.getExpiryType())) {
            config = contractConfigService.getContractConfig();
            if (config != null && Boolean.FALSE.equals(config.getNotifyEnabled())) {
                config = null;
            }
            if (config == null) {
                return PageResult.empty();
            }
        }
        // 2. 查询分页
        return contractMapper.selectPage(pageReqVO, userId, config);
    }

    /**
     * 通过商机 Id 获取关联客户的合同数量
     *
     * @param businessId 商机 Id
     * @return 合同数量
     */
    @Override
    public Long getContractCountByBusinessId(Long businessId) {
        return contractMapper.selectCountByBusinessId(businessId);
    }

    /**
     * 查询属于某个联系人的合同数量
     *
     * @param contactId 联系人 Id
     * @return 合同数量
     */
    @Override
    public Long getContractCountByContactId(Long contactId) {
        return contractMapper.selectCountByContactId(contactId);
    }

    /**
     * 通过合同 Id 获取合同的产品列表
     *
     * @param contactId 合同 Id
     * @return 产品列表
     */
    @Override
    public List<CrmContractProductDO> getContractProductListByContractId(Long contactId) {
        return contractProductMapper.selectListByContractId(contactId);
    }

    /**
     * 获取指定客户的合同分页列表
     * 数据权限：基于 {@link CrmCustomerDO} 读取
     *
     * @param pageReqVO 合同分页请求
     * @return 合同分页列表
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CUSTOMER, bizId = "#pageReqVO.customerId", level = CrmPermissionLevelEnum.READ)
    public PageResult<CrmContractDO> getContractPageByCustomerId(CrmContractPageReqVO pageReqVO) {
        return contractMapper.selectPageByCustomerId(pageReqVO);
    }

    /**
     * 获取指定商机的合同分页列表
     * 数据权限：基于 {@link CrmBusinessDO} 读取
     *
     * @param pageReqVO 合同分页请求
     * @return 合同分页列表
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_BUSINESS, bizId = "#pageReqVO.businessId", level = CrmPermissionLevelEnum.READ)
    public PageResult<CrmContractDO> getContractPageByBusinessId(CrmContractPageReqVO pageReqVO) {
        return contractMapper.selectPageByBusinessId(pageReqVO);
    }

    /**
     * 合同转移
     *
     * @param reqVO  合同转移请求
     * @param userId 用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CONTRACT_TYPE, subType = CRM_CONTRACT_TRANSFER_SUB_TYPE, bizNo = "{{#reqVO.id}}", success = CRM_CONTRACT_TRANSFER_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTRACT, bizId = "#reqVO.id", level = CrmPermissionLevelEnum.OWNER)
    public void transferContract(CrmContractTransferReqVO reqVO, Long userId) {
        // 1. 校验合同是否存在
        CrmContractDO contract = validateContractExists(reqVO.getId());

        // 2.1 数据权限转移
        permissionService.transferPermission(new CrmPermissionTransferReqBO(userId, CrmBizTypeEnum.CRM_CONTRACT.getType(),
                reqVO.getId(), reqVO.getNewOwnerUserId(), reqVO.getOldOwnerPermissionLevel()));
        // 2.2 设置负责人
        contractMapper.updateById(new CrmContractDO().setId(reqVO.getId()).setOwnerUserId(reqVO.getNewOwnerUserId()));

        // 3. 记录转移日志
        LogRecordContext.putVariable("contract", contract);
    }

    /**
     * 提交合同审批
     *
     * @param id     合同 Id
     * @param userId 用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CONTRACT_TYPE, subType = CRM_CONTRACT_SUBMIT_SUB_TYPE, bizNo = "{{#id}}", success = CRM_CONTRACT_SUBMIT_SUCCESS)
    public void submitContract(Long id, Long userId) {
        // 1. 校验合同是否在审批
        CrmContractDO contract = validateContractExists(id);
        if (ObjUtil.notEqual(contract.getAuditStatus(), CrmAuditStatusEnum.DRAFT.getStatus())) {
            throw exception(CONTRACT_SUBMIT_FAIL_NOT_DRAFT);
        }

        // 2. 创建合同审批流程实例
        String processInstanceId = bpmProcessInstanceApi.createProcessInstance(userId, new BpmProcessInstanceCreateReqDTO()
                .setProcessDefinitionKey(BPM_PROCESS_DEFINITION_KEY).setBusinessKey(String.valueOf(id))).getCheckedData();

        // 3. 更新合同工作流 Id
        contractMapper.updateById(new CrmContractDO().setId(id).setProcessInstanceId(processInstanceId)
                .setAuditStatus(CrmAuditStatusEnum.PROCESS.getStatus()));

        // 3. 记录日志
        LogRecordContext.putVariable("contractName", contract.getName());
    }

    /**
     * 获取待审核合同数量
     *
     * @param userId 用户 Id
     * @return 待审核合同数量
     */
    @Override
    public Long getAuditContractCount(Long userId) {
        return contractMapper.selectCountByAudit(userId);
    }

    /**
     * 获取即将到期（提醒）的合同数量
     *
     * @param userId 用户 Id
     * @return 即将到期（提醒）的合同数量
     */
    @Override
    public Long getRemindContractCount(Long userId) {
        CrmContractConfigDO config = contractConfigService.getContractConfig();
        if (config == null || Boolean.FALSE.equals(config.getNotifyEnabled())) {
            return 0L;
        }
        return contractMapper.selectCountByRemind(userId, config);
    }

    /**
     * 获取关联客户的合同数量
     *
     * @param customerId 客户 Id
     * @return 合同数量
     */
    @Override
    public Long getContractCountByCustomerId(Long customerId) {
        return contractMapper.selectCount(CrmContractDO::getCustomerId, customerId);
    }

    /**
     * 获取合同列表
     *
     * @param customerId  客户 Id
     * @param ownerUserId 负责人 Id
     * @return 合同列表
     */
    @Override
    public List<CrmContractDO> getContractListByCustomerIdOwnerUserId(Long customerId, Long ownerUserId) {
        return contractMapper.selectListByCustomerIdOwnerUserId(customerId, ownerUserId);
    }

    /**
     * 更新合同相关的更进信息
     *
     * @param id                 合同 Id
     * @param contactNextTime    下次联系时间
     * @param contactLastContent 最后联系内容
     */
    @Override
    @LogRecord(type = CRM_CONTRACT_TYPE, subType = CRM_CONTRACT_FOLLOW_UP_SUB_TYPE, bizNo = "{{#id}}", success = CRM_CONTRACT_FOLLOW_UP_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTRACT, bizId = "#id", level = CrmPermissionLevelEnum.WRITE)
    public void updateContractFollowUp(Long id, LocalDateTime contactNextTime, String contactLastContent) {
        // 1. 校验存在
        CrmContractDO contract = validateContractExists(id);

        // 2. 更新联系人的跟进信息
        contractMapper.updateById(new CrmContractDO().setId(id).setContactLastTime(LocalDateTime.now()));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("contractName", contract.getName());
    }

    /**
     * 校验合同是否合法
     *
     * @param contractId 合同 Id
     * @return 合同
     */
    @Override
    public CrmContractDO validateContract(Long contractId) {
        return validateContractExists(contractId);
    }

    /**
     * 获取合同列表
     *
     * @param ids 合同 Ids
     * @return 合同列表
     */
    @Override
    public List<CrmContractDO> getContractList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return contractMapper.selectByIds(ids);
    }

    /**
     * 校验合同产品
     *
     * @param list 合同产品列表
     * @return 合同产品列表
     */
    private List<CrmContractProductDO> validateContractProducts(List<CrmContractSaveReqVO.Product> list) {
        // 1. 校验产品存在
        productService.validProductList(convertSet(list, CrmContractSaveReqVO.Product::getProductId));
        // 2. 转化为 CrmContractProductDO 列表
        return convertList(list, o -> BeanUtils.toBean(o, CrmContractProductDO.class, item -> item.setTotalPrice(MoneyUtils.priceMultiply(item.getContractPrice(), item.getCount()))));
    }

    /**
     * 校验关联数据是否存在
     *
     * @param reqVO 合同更新请求
     */
    private void validateRelationDataExists(CrmContractSaveReqVO reqVO) {
        // 1. 校验客户
        if (reqVO.getCustomerId() != null) {
            customerService.validateCustomer(reqVO.getCustomerId());
        }
        // 2. 校验负责人
        if (reqVO.getOwnerUserId() != null) {
            adminUserApi.validateUser(reqVO.getOwnerUserId());
        }
        // 3. 如果有关联商机，则需要校验存在
        if (reqVO.getBusinessId() != null) {
            businessService.validateBusiness(reqVO.getBusinessId());
        }
        // 4. 校验签约相关字段
        if (reqVO.getSignContactId() != null) {
            contactService.validateContact(reqVO.getSignContactId());
        }
        if (reqVO.getSignUserId() != null) {
            adminUserApi.validateUser(reqVO.getSignUserId());
        }
    }

    /**
     * 计算产品总价
     *
     * @param contract         合同
     * @param contractProducts 合同产品
     */
    private void calculateTotalPrice(CrmContractDO contract, List<CrmContractProductDO> contractProducts) {
        contract.setTotalProductPrice(getSumValue(contractProducts, CrmContractProductDO::getTotalPrice, BigDecimal::add, BigDecimal.ZERO));
        BigDecimal discountPrice = MoneyUtils.priceMultiplyPercent(contract.getTotalProductPrice(), contract.getDiscountPercent());
        contract.setTotalPrice(contract.getTotalProductPrice().subtract(discountPrice));
    }

    /**
     * 校验合同是否存在
     *
     * @param id 合同 Id
     * @return 合同
     */
    private CrmContractDO validateContractExists(Long id) {
        CrmContractDO contract = contractMapper.selectById(id);
        if (contract == null) {
            throw exception(CONTRACT_NOT_EXISTS);
        }
        return contract;
    }

    /**
     * 更新合同产品
     *
     * @param id      合同 Id
     * @param newList 合同产品 Id
     */
    private void updateContractProduct(Long id, List<CrmContractProductDO> newList) {
        List<CrmContractProductDO> oldList = contractProductMapper.selectListByContractId(id);
        // id 不同，就认为是不同的记录
        List<List<CrmContractProductDO>> diffList = diffList(oldList, newList, (oldVal, newVal) -> oldVal.getId().equals(newVal.getId()));
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            diffList.get(0).forEach(o -> o.setContractId(id));
            contractProductMapper.insertBatch(diffList.get(0));
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            contractProductMapper.updateBatch(diffList.get(1));
        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            contractProductMapper.deleteByIds(convertSet(diffList.get(2), CrmContractProductDO::getId));
        }
    }
}
