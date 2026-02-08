package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.frank.cloud.framework.common.exception.ServiceException;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.crm.entity.CrmBusinessDO;
import com.frank.cloud.module.crm.entity.CrmContactDO;
import com.frank.cloud.module.crm.entity.CrmContractDO;
import com.frank.cloud.module.crm.entity.CrmCustomerDO;
import com.frank.cloud.module.crm.entity.CrmCustomerLimitConfigDO;
import com.frank.cloud.module.crm.entity.CrmCustomerPoolConfigDO;
import com.frank.cloud.module.crm.entity.bo.CrmCustomerCreateReqBO;
import com.frank.cloud.module.crm.entity.bo.CrmPermissionCreateReqBO;
import com.frank.cloud.module.crm.entity.bo.CrmPermissionTransferReqBO;
import com.frank.cloud.module.crm.entity.vo.CrmBusinessTransferReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmContactTransferReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmContractTransferReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmCustomerImportExcelVO;
import com.frank.cloud.module.crm.entity.vo.CrmCustomerImportReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmCustomerImportRespVO;
import com.frank.cloud.module.crm.entity.vo.CrmCustomerLockReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmCustomerPageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmCustomerSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmCustomerTransferReqVO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
import com.frank.cloud.module.crm.mapper.CrmCustomerMapper;
import com.frank.cloud.module.crm.service.CrmBusinessService;
import com.frank.cloud.module.crm.service.CrmContactService;
import com.frank.cloud.module.crm.service.CrmContractService;
import com.frank.cloud.module.crm.service.CrmCustomerLimitConfigService;
import com.frank.cloud.module.crm.service.CrmCustomerPoolConfigService;
import com.frank.cloud.module.crm.service.CrmCustomerService;
import com.frank.cloud.module.crm.service.CrmPermissionService;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import com.frank.cloud.module.enums.CrmSceneTypeEnum;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.filterList;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_ALREADY_DEAL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_CREATE_NAME_NOT_NULL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_DELETE_FAIL_HAVE_REFERENCE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_IMPORT_LIST_IS_EMPTY;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_IN_POOL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_LOCKED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_LOCKED_PUT_POOL_FAIL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_LOCK_EXCEED_LIMIT;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_LOCK_FAIL_IS_LOCK;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_NAME_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_OWNER_EXCEED_LIMIT;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_OWNER_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_UNLOCK_FAIL_IS_UNLOCK;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_UPDATE_DEAL_STATUS_FAIL;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CUSTOMER_UPDATE_OWNER_USER_FAIL;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_FOLLOW_UP_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_FOLLOW_UP_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_IMPORT_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_IMPORT_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_LOCK_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_LOCK_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_POOL_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_POOL_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_RECEIVE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_RECEIVE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_TRANSFER_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_TRANSFER_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_UPDATE_DEAL_STATUS_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_UPDATE_DEAL_STATUS_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_UPDATE_SUCCESS;
import static com.frank.cloud.module.enums.CrmCustomerLimitConfigTypeEnum.CUSTOMER_LOCK_LIMIT;
import static com.frank.cloud.module.enums.CrmCustomerLimitConfigTypeEnum.CUSTOMER_OWNER_LIMIT;
import static java.util.Collections.singletonList;

@Service
public class CrmCustomerServiceImpl implements CrmCustomerService {

    @Resource
    private CrmCustomerMapper customerMapper;

    @Resource
    private CrmPermissionService permissionService;

    @Resource
    private CrmCustomerLimitConfigService customerLimitConfigService;

    @Resource
    @Lazy
    private CrmCustomerPoolConfigService customerPoolConfigService;

    @Resource
    @Lazy
    private CrmContactService contactService;

    @Resource
    @Lazy
    private CrmBusinessService businessService;

    @Resource
    @Lazy
    private CrmContractService contractService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 初始化客户的通用字段
     *
     * @param customer    客户信息
     * @param ownerUserId 负责人 Id
     * @return 客户
     */
    private static CrmCustomerDO initCustomer(Object customer, Long ownerUserId) {
        return BeanUtils.toBean(customer, CrmCustomerDO.class).setOwnerUserId(ownerUserId).setOwnerTime(LocalDateTime.now());
    }

    /**
     * 创建客户
     *
     * @param createReqVO 创建客户请求
     * @param userId      用户 Id
     * @return 客户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CUSTOMER_TYPE, subType = CRM_CUSTOMER_CREATE_SUB_TYPE, bizNo = "{{#customer.id}}", success = CRM_CUSTOMER_CREATE_SUCCESS)
    public Long createCustomer(CrmCustomerSaveReqVO createReqVO, Long userId) {
        createReqVO.setId(null);
        // 1. 校验拥有客户是否到达上限
        validateCustomerExceedOwnerLimit(createReqVO.getOwnerUserId(), 1);

        // 2. 插入客户
        CrmCustomerDO customer = initCustomer(createReqVO, userId);
        customerMapper.insert(customer);

        // 3. 创建数据权限
        permissionService.createPermission(new CrmPermissionCreateReqBO().setBizType(CrmBizTypeEnum.CRM_CUSTOMER.getType())
                .setBizId(customer.getId()).setUserId(userId).setLevel(CrmPermissionLevelEnum.OWNER.getLevel())); // 设置当前操作的人为负责人

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("customer", customer);
        return customer.getId();
    }

    /**
     * 创建客户
     *
     * @param customerCreateReq 创建客户请求
     * @param userId            用户 Id
     * @return 客户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CUSTOMER_TYPE, subType = CRM_CUSTOMER_CREATE_SUB_TYPE, bizNo = "{{#customer.id}}", success = CRM_CUSTOMER_CREATE_SUCCESS)
    public Long createCustomer(CrmCustomerCreateReqBO customerCreateReq, Long userId) {
        // 1. 插入客户
        CrmCustomerDO customer = initCustomer(customerCreateReq, userId);
        customerMapper.insert(customer);

        // 2. 创建数据权限
        permissionService.createPermission(new CrmPermissionCreateReqBO().setBizType(CrmBizTypeEnum.CRM_CUSTOMER.getType())
                .setBizId(customer.getId()).setUserId(userId).setLevel(CrmPermissionLevelEnum.OWNER.getLevel()));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("customer", customer);
        return customer.getId();
    }

    /**
     * 更新客户
     *
     * @param updateReqVO 更新客户请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CUSTOMER_TYPE, subType = CRM_CUSTOMER_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = CRM_CUSTOMER_UPDATE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CUSTOMER, bizId = "#updateReqVO.id", level = CrmPermissionLevelEnum.WRITE)
    public void updateCustomer(CrmCustomerSaveReqVO updateReqVO) {
        Assert.notNull(updateReqVO.getId(), "客户 Id 不能为空");
        // 更新的时候，要把 updateReqVO 负责人设置为空，避免修改
        updateReqVO.setOwnerUserId(null);
        // 1. 校验存在
        CrmCustomerDO oldCustomer = validateCustomerExists(updateReqVO.getId());

        // 2. 更新客户
        CrmCustomerDO updateObj = BeanUtils.toBean(updateReqVO, CrmCustomerDO.class);
        customerMapper.updateById(updateObj);

        // 3. 记录操作日志上下文
        // 避免操作日志出现“删除负责人”的情况
        updateReqVO.setOwnerUserId(oldCustomer.getOwnerUserId());
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(oldCustomer, CrmCustomerSaveReqVO.class));
        LogRecordContext.putVariable("customerName", oldCustomer.getName());
    }

    /**
     * 更新客户的成交状态
     *
     * @param id         客户 Id
     * @param dealStatus 成交状态
     */
    @Override
    @LogRecord(type = CRM_CUSTOMER_TYPE, subType = CRM_CUSTOMER_UPDATE_DEAL_STATUS_SUB_TYPE, bizNo = "{{#id}}", success = CRM_CUSTOMER_UPDATE_DEAL_STATUS_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CUSTOMER, bizId = "#id", level = CrmPermissionLevelEnum.WRITE)
    public void updateCustomerDealStatus(Long id, Boolean dealStatus) {
        // 1.1 校验存在
        CrmCustomerDO customer = validateCustomerExists(id);
        // 1.2 校验是否重复操作
        if (Objects.equals(customer.getDealStatus(), dealStatus)) {
            throw exception(CUSTOMER_UPDATE_DEAL_STATUS_FAIL);
        }

        // 2. 更新客户的成交状态
        customerMapper.updateById(new CrmCustomerDO().setId(id).setDealStatus(dealStatus));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("customerName", customer.getName());
        LogRecordContext.putVariable("dealStatus", dealStatus);
    }

    /**
     * 删除客户
     *
     * @param id 客户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CUSTOMER_TYPE, subType = CRM_CUSTOMER_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = CRM_CUSTOMER_DELETE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CUSTOMER, bizId = "#id", level = CrmPermissionLevelEnum.OWNER)
    public void deleteCustomer(Long id) {
        // 1.1 校验存在
        CrmCustomerDO customer = validateCustomerExists(id);
        // 1.2 检查引用
        validateCustomerReference(id);

        // 2. 删除客户
        customerMapper.deleteById(id);
        // 3. 删除数据权限
        permissionService.deletePermission(CrmBizTypeEnum.CRM_CUSTOMER.getType(), id);

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("customerName", customer.getName());
    }

    /**
     * 获取客户详情
     *
     * @param id 客户 Id
     * @return 客户
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CUSTOMER, bizId = "#id", level = CrmPermissionLevelEnum.READ)
    public CrmCustomerDO getCustomer(Long id) {
        return customerMapper.selectById(id);
    }

    /**
     * 校验客户是否存在
     *
     * @param id 客户 Id
     */
    @Override
    public void validateCustomer(Long id) {
        validateCustomerExists(id);
    }

    /**
     * 获取客户列表
     *
     * @param ids 客户 Ids
     * @return 客户列表
     */
    @Override
    public List<CrmCustomerDO> getCustomerList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return customerMapper.selectByIds(ids);
    }

    /**
     * 获取客户分页列表
     *
     * @param pageReqVO 客户分页请求
     * @param userId    用户 Id
     * @return 客户分页列表
     */
    @Override
    public PageResult<CrmCustomerDO> getCustomerPage(CrmCustomerPageReqVO pageReqVO, Long userId) {
        return customerMapper.selectPage(pageReqVO, userId);
    }

    /**
     * 获取待进入公海客户分页列表
     *
     * @param pageVO 客户分页请求
     * @param userId 用户 Id
     * @return 客户分页列表
     */
    @Override
    public PageResult<CrmCustomerDO> getPutPoolRemindCustomerPage(CrmCustomerPageReqVO pageVO, Long userId) {
        CrmCustomerPoolConfigDO poolConfig = customerPoolConfigService.getCustomerPoolConfig();
        if (ObjUtil.isNull(poolConfig) || Boolean.FALSE.equals(poolConfig.getEnabled()) || Boolean.FALSE.equals(poolConfig.getNotifyEnabled())) {
            return PageResult.empty();
        }
        return customerMapper.selectPutPoolRemindCustomerPage(pageVO, poolConfig, userId);
    }

    /**
     * 获取待进入公海客户数量
     *
     * @param userId 用户 Id
     * @return 客户数量
     */
    @Override
    public Long getPutPoolRemindCustomerCount(Long userId) {
        CrmCustomerPoolConfigDO poolConfig = customerPoolConfigService.getCustomerPoolConfig();
        if (ObjUtil.isNull(poolConfig) || Boolean.FALSE.equals(poolConfig.getEnabled()) || Boolean.FALSE.equals(poolConfig.getNotifyEnabled())) {
            return 0L;
        }
        CrmCustomerPageReqVO pageVO = new CrmCustomerPageReqVO().setPool(null)
                .setContactStatus(CrmCustomerPageReqVO.CONTACT_TODAY).setSceneType(CrmSceneTypeEnum.OWNER.getType());
        return customerMapper.selectPutPoolRemindCustomerCount(pageVO, poolConfig, userId);
    }

    /**
     * 获取今日需联系客户数量
     *
     * @param userId 用户 Id
     * @return 客户数量
     */
    @Override
    public Long getTodayContactCustomerCount(Long userId) {
        return customerMapper.selectCountByTodayContact(userId);
    }

    /**
     * 获取分配给我、待跟进的线索数量的客户数量
     *
     * @param userId 用户 Id
     * @return 提醒数量
     */
    @Override
    public Long getFollowCustomerCount(Long userId) {
        return customerMapper.selectCountByFollow(userId);
    }

    /**
     * 批量导入客户
     *
     * @param importCustomers 导入客户列表
     * @param importReqVO     导入客户请求
     * @return 导入客户结果
     */
    @Override
    public CrmCustomerImportRespVO importCustomerList(List<CrmCustomerImportExcelVO> importCustomers, CrmCustomerImportReqVO importReqVO) {
        // 校验非空
        importCustomers = filterList(importCustomers, item -> Objects.nonNull(item.getName()));
        if (CollUtil.isEmpty(importCustomers)) {
            throw exception(CUSTOMER_IMPORT_LIST_IS_EMPTY);
        }

        // 逐条处理
        CrmCustomerImportRespVO respVO = CrmCustomerImportRespVO.builder().createCustomerNames(
                new ArrayList<>()).updateCustomerNames(new ArrayList<>()).failureCustomerNames(new LinkedHashMap<>()).build();
        importCustomers.forEach(importCustomer -> {
            // 校验，判断是否有不符合的原因
            try {
                validateCustomerForCreate(importCustomer);
            } catch (ServiceException ex) {
                respVO.getFailureCustomerNames().put(importCustomer.getName(), ex.getMessage());
                return;
            }
            // 情况一：判断如果不存在，在进行插入
            CrmCustomerDO existCustomer = customerMapper.selectByCustomerName(importCustomer.getName());
            if (existCustomer == null) {
                // 1.1 插入客户信息
                CrmCustomerDO customer = initCustomer(importCustomer, importReqVO.getOwnerUserId());
                customerMapper.insert(customer);
                respVO.getCreateCustomerNames().add(importCustomer.getName());
                // 1.2 创建数据权限
                if (importReqVO.getOwnerUserId() != null) {
                    permissionService.createPermission(new CrmPermissionCreateReqBO().setBizType(CrmBizTypeEnum.CRM_CUSTOMER.getType())
                            .setBizId(customer.getId()).setUserId(importReqVO.getOwnerUserId()).setLevel(CrmPermissionLevelEnum.OWNER.getLevel()));
                }
                // 1.3 记录操作日志
                getSelf().importCustomerLog(customer, false);
                return;
            }

            // 情况二：如果存在，判断是否允许更新
            if (!importReqVO.getUpdateSupport()) {
                respVO.getFailureCustomerNames().put(importCustomer.getName(), StrUtil.format(CUSTOMER_NAME_EXISTS.getMsg(), importCustomer.getName()));
                return;
            }
            // 2.1 更新客户信息
            CrmCustomerDO updateCustomer = BeanUtils.toBean(importCustomer, CrmCustomerDO.class).setId(existCustomer.getId());
            customerMapper.updateById(updateCustomer);
            respVO.getUpdateCustomerNames().add(importCustomer.getName());
            // 2.2 记录操作日志
            getSelf().importCustomerLog(updateCustomer, true);
        });
        return respVO;
    }

    /**
     * 转移客户
     *
     * @param reqVO  转移客户请求
     * @param userId 用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CUSTOMER_TYPE, subType = CRM_CUSTOMER_TRANSFER_SUB_TYPE, bizNo = "{{#reqVO.id}}", success = CRM_CUSTOMER_TRANSFER_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CUSTOMER, bizId = "#reqVO.id", level = CrmPermissionLevelEnum.OWNER)
    public void transferCustomer(CrmCustomerTransferReqVO reqVO, Long userId) {
        // 1.1 校验客户是否存在
        CrmCustomerDO customer = validateCustomerExists(reqVO.getId());
        // 1.2 校验拥有客户是否到达上限
        validateCustomerExceedOwnerLimit(reqVO.getNewOwnerUserId(), 1);
        // 2.1 数据权限转移
        permissionService.transferPermission(new CrmPermissionTransferReqBO(userId, CrmBizTypeEnum.CRM_CUSTOMER.getType(),
                reqVO.getId(), reqVO.getNewOwnerUserId(), reqVO.getOldOwnerPermissionLevel()));
        // 2.2 转移后重新设置负责人
        customerMapper.updateById(new CrmCustomerDO().setId(reqVO.getId()).setOwnerUserId(reqVO.getNewOwnerUserId()).setOwnerTime(LocalDateTime.now()));

        // 2.3 同时转移
        if (CollUtil.isNotEmpty(reqVO.getToBizTypes())) {
            transfer(reqVO, userId);
        }

        // 3. 记录转移日志
        LogRecordContext.putVariable("customer", customer);
    }

    /**
     * 锁定/解锁客户
     *
     * @param lockReqVO 锁定/解锁客户请求
     * @param userId    用户 Id
     */
    @Override
    @LogRecord(type = CRM_CUSTOMER_TYPE, subType = CRM_CUSTOMER_LOCK_SUB_TYPE, bizNo = "{{#lockReqVO.id}}", success = CRM_CUSTOMER_LOCK_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CUSTOMER, bizId = "#lockReqVO.id", level = CrmPermissionLevelEnum.OWNER)
    public void lockCustomer(CrmCustomerLockReqVO lockReqVO, Long userId) {
        // 1.1 校验当前客户是否存在
        CrmCustomerDO customer = validateCustomerExists(lockReqVO.getId());
        // 1.2 校验当前是否重复操作锁定/解锁状态
        if (customer.getLockStatus().equals(lockReqVO.getLockStatus())) {
            throw exception(customer.getLockStatus() ? CUSTOMER_LOCK_FAIL_IS_LOCK : CUSTOMER_UNLOCK_FAIL_IS_UNLOCK);
        }
        // 1.3 校验锁定上限
        if (lockReqVO.getLockStatus()) {
            validateCustomerExceedLockLimit(userId);
        }

        // 2. 更新锁定状态
        customerMapper.updateById(BeanUtils.toBean(lockReqVO, CrmCustomerDO.class));

        // 3. 记录操作日志上下文
        // tips: 因为这里使用的是老的状态所以记录时反着记录，也就是 lockStatus 为 true 那么就是解锁反之为锁定
        LogRecordContext.putVariable("customer", customer);
    }

    /**
     * 数据放入公海
     *
     * @param id 客户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CUSTOMER_TYPE, subType = CRM_CUSTOMER_POOL_SUB_TYPE, bizNo = "{{#id}}", success = CRM_CUSTOMER_POOL_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CUSTOMER, bizId = "#id", level = CrmPermissionLevelEnum.OWNER)
    public void putCustomerPool(Long id) {
        // 1. 校验存在
        CrmCustomerDO customer = customerMapper.selectById(id);
        if (customer == null) {
            throw exception(CUSTOMER_NOT_EXISTS);
        }
        // 1.2. 校验是否为公海数据
        validateCustomerOwnerExists(customer, true);
        // 1.3. 校验客户是否锁定
        validateCustomerIsLocked(customer, true);

        // 2. 客户放入公海
        putCustomerPool(customer);

        // 记录操作日志上下文
        LogRecordContext.putVariable("customerName", customer.getName());
    }

    /**
     * 数据放入公海
     *
     * @param customer 客户
     */
    @Transactional(rollbackFor = Exception.class)
    public void putCustomerPool(CrmCustomerDO customer) {
        // 1. 设置负责人为 NULL
        int updateOwnerUserIncr = customerMapper.updateOwnerUserIdById(customer.getId(), null);
        if (updateOwnerUserIncr == 0) {
            throw exception(CUSTOMER_UPDATE_OWNER_USER_FAIL);
        }

        // 2. 联系人的负责人，也要设置为 null。因为：因为领取后，负责人也要关联过来，这块和 receiveCustomer 是对应的
        contactService.updateOwnerUserIdByCustomerId(customer.getId(), null);

        // 3. 删除负责人数据权限
        // 注意：需要放在 contactService 后面，不然【客户】数据权限已经被删除，无法操作！
        permissionService.deletePermission(CrmBizTypeEnum.CRM_CUSTOMER.getType(), customer.getId(), CrmPermissionLevelEnum.OWNER.getLevel());
    }

    /**
     * 领取公海客户
     *
     * @param ids         要领取的客户 Ids
     * @param ownerUserId 负责人 Id
     * @param isReceive   是否领取
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void receiveCustomer(List<Long> ids, Long ownerUserId, Boolean isReceive) {
        // 1.1 校验存在
        List<CrmCustomerDO> customers = customerMapper.selectByIds(ids);
        if (customers.size() != ids.size()) {
            throw exception(CUSTOMER_NOT_EXISTS);
        }
        // 1.2 校验负责人是否存在
        adminUserApi.validateUserList(singletonList(ownerUserId)).checkError();
        // 1.3 校验状态
        customers.forEach(customer -> {
            // 校验是否已有负责人
            validateCustomerOwnerExists(customer, false);
            // 校验是否锁定
            validateCustomerIsLocked(customer, false);
            // 校验成交状态
            validateCustomerDeal(customer);
        });
        // 1.4  校验负责人是否到达上限
        validateCustomerExceedOwnerLimit(ownerUserId, customers.size());

        // 2. 领取公海数据
        List<CrmCustomerDO> updateCustomers = new ArrayList<>();
        List<CrmPermissionCreateReqBO> createPermissions = new ArrayList<>();
        customers.forEach(customer -> {
            // 2.1. 设置负责人
            updateCustomers.add(new CrmCustomerDO().setId(customer.getId()).setOwnerUserId(ownerUserId).setOwnerTime(LocalDateTime.now()));
            // 2.2. 创建负责人数据权限
            createPermissions.add(new CrmPermissionCreateReqBO().setBizType(CrmBizTypeEnum.CRM_CUSTOMER.getType())
                    .setBizId(customer.getId()).setUserId(ownerUserId).setLevel(CrmPermissionLevelEnum.OWNER.getLevel()));
        });
        // 2.2 更新客户负责人
        customerMapper.updateBatch(updateCustomers);
        // 2.3 创建负责人数据权限
        permissionService.createPermissionBatch(createPermissions);

        // 3. 记录操作日志
        AdminUserRespDTO user = null;
        if (!isReceive) {
            user = adminUserApi.getUser(ownerUserId).getCheckedData();
        }
        for (CrmCustomerDO customer : customers) {
            getSelf().receiveCustomerLog(customer, user == null ? null : user.getNickname());
        }
    }

    /**
     * 更新客户相关的跟进信息
     *
     * @param id                 客户 Id
     * @param contactNextTime    下次联系时间
     * @param contactLastContent 最后联系内容
     */
    @Override
    @LogRecord(type = CRM_CUSTOMER_TYPE, subType = CRM_CUSTOMER_FOLLOW_UP_SUB_TYPE, bizNo = "{{#id}}", success = CRM_CUSTOMER_FOLLOW_UP_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CUSTOMER, bizId = "#id", level = CrmPermissionLevelEnum.WRITE)
    public void updateCustomerFollowUp(Long id, LocalDateTime contactNextTime, String contactLastContent) {
        // 1.1 校验存在
        CrmCustomerDO customer = validateCustomerExists(id);

        // 2. 更新客户的跟进信息
        customerMapper.updateById(new CrmCustomerDO().setId(id).setFollowUpStatus(true).setContactNextTime(contactNextTime)
                .setContactLastTime(LocalDateTime.now()).setContactLastContent(contactLastContent));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("customerName", customer.getName());
    }

    /**
     * 记录导入客户时的操作日志
     *
     * @param customer 客户信息
     * @param isUpdate 客户信息是否更新成功
     */
    @LogRecord(type = CRM_CUSTOMER_TYPE, subType = CRM_CUSTOMER_IMPORT_SUB_TYPE, bizNo = "{{#customer.id}}", success = CRM_CUSTOMER_IMPORT_SUCCESS)
    public void importCustomerLog(CrmCustomerDO customer, boolean isUpdate) {
        LogRecordContext.putVariable("customer", customer);
        LogRecordContext.putVariable("isUpdate", isUpdate);
    }

    /**
     * 校验客户是否存在
     *
     * @param id 客户 Id
     * @return 客户
     */
    private CrmCustomerDO validateCustomerExists(Long id) {
        CrmCustomerDO customerDO = customerMapper.selectById(id);
        if (customerDO == null) {
            throw exception(CUSTOMER_NOT_EXISTS);
        }
        return customerDO;
    }

    /**
     * 校验用户拥有的客户数量是否到达上限
     *
     * @param userId   用户 Id
     * @param newCount 附加数量
     */
    private void validateCustomerExceedOwnerLimit(Long userId, int newCount) {
        List<CrmCustomerLimitConfigDO> limitConfigs = customerLimitConfigService.getCustomerLimitConfigListByUserId(CUSTOMER_OWNER_LIMIT.getType(), userId);
        if (CollUtil.isEmpty(limitConfigs)) {
            return;
        }
        Long ownerCount = customerMapper.selectCountByDealStatusAndOwnerUserId(null, userId);
        Long dealOwnerCount = customerMapper.selectCountByDealStatusAndOwnerUserId(true, userId);
        limitConfigs.forEach(limitConfig -> {
            long nowCount = limitConfig.getDealCountEnabled() ? ownerCount : ownerCount - dealOwnerCount;
            if (nowCount + newCount > limitConfig.getMaxCount()) {
                throw exception(CUSTOMER_OWNER_EXCEED_LIMIT);
            }
        });
    }

    /**
     * 校验客户是否被引用
     *
     * @param id 客户 Id
     */
    private void validateCustomerReference(Long id) {
        if (contactService.getContactCountByCustomerId(id) > 0) {
            throw exception(CUSTOMER_DELETE_FAIL_HAVE_REFERENCE, CrmBizTypeEnum.CRM_CONTACT.getName());
        }
        if (businessService.getBusinessCountByCustomerId(id) > 0) {
            throw exception(CUSTOMER_DELETE_FAIL_HAVE_REFERENCE, CrmBizTypeEnum.CRM_BUSINESS.getName());
        }
        if (contractService.getContractCountByCustomerId(id) > 0) {
            throw exception(CUSTOMER_DELETE_FAIL_HAVE_REFERENCE, CrmBizTypeEnum.CRM_CONTRACT.getName());
        }
    }

    /**
     * 校验客户是否用于创建
     *
     * @param importCustomer 导入客户请求
     */
    private void validateCustomerForCreate(CrmCustomerImportExcelVO importCustomer) {
        // 校验客户名称不能为空
        if (StrUtil.isEmptyIfStr(importCustomer.getName())) {
            throw exception(CUSTOMER_CREATE_NAME_NOT_NULL);
        }
    }

    /**
     * 转移客户时，需要额外有【联系人】【商机】【合同】
     *
     * @param reqVO  转移客户请求
     * @param userId 用户 Id
     */
    private void transfer(CrmCustomerTransferReqVO reqVO, Long userId) {
        if (reqVO.getToBizTypes().contains(CrmBizTypeEnum.CRM_CONTACT.getType())) {
            List<CrmContactDO> contactList = contactService.getContactListByCustomerIdOwnerUserId(reqVO.getId(), userId);
            contactList.forEach(item -> contactService.transferContact(new CrmContactTransferReqVO(item.getId(),
                    reqVO.getNewOwnerUserId(), reqVO.getOldOwnerPermissionLevel()), userId));
        }
        if (reqVO.getToBizTypes().contains(CrmBizTypeEnum.CRM_BUSINESS.getType())) {
            List<CrmBusinessDO> businessList = businessService.getBusinessListByCustomerIdOwnerUserId(reqVO.getId(), userId);
            businessList.forEach(item -> businessService.transferBusiness(new CrmBusinessTransferReqVO(item.getId(),
                    reqVO.getNewOwnerUserId(), reqVO.getOldOwnerPermissionLevel()), userId));
        }
        if (reqVO.getToBizTypes().contains(CrmBizTypeEnum.CRM_CONTRACT.getType())) {
            List<CrmContractDO> contractList = contractService.getContractListByCustomerIdOwnerUserId(reqVO.getId(), userId);
            contractList.forEach(item -> contractService.transferContract(new CrmContractTransferReqVO(item.getId(),
                    reqVO.getNewOwnerUserId(), reqVO.getOldOwnerPermissionLevel()), userId));
        }
    }

    /**
     * 校验用户锁定的客户数量是否到达上限
     *
     * @param userId 用户 Id
     */
    private void validateCustomerExceedLockLimit(Long userId) {
        List<CrmCustomerLimitConfigDO> limitConfigs = customerLimitConfigService.getCustomerLimitConfigListByUserId(CUSTOMER_LOCK_LIMIT.getType(), userId);
        if (CollUtil.isEmpty(limitConfigs)) {
            return;
        }
        Long lockCount = customerMapper.selectCountByLockStatusAndOwnerUserId(true, userId);
        Integer maxCount = CollectionUtils.getMaxValue(limitConfigs, CrmCustomerLimitConfigDO::getMaxCount);
        assert maxCount != null;
        if (lockCount >= maxCount) {
            throw exception(CUSTOMER_LOCK_EXCEED_LIMIT);
        }
    }

    /**
     * 校验是否为公海数据
     *
     * @param customer 客户
     * @param pool     是否公海数据
     */
    private void validateCustomerOwnerExists(CrmCustomerDO customer, Boolean pool) {
        if (customer == null) {
            throw exception(CUSTOMER_NOT_EXISTS);
        }
        // 校验是否为公海数据
        if (pool && customer.getOwnerUserId() == null) {
            throw exception(CUSTOMER_IN_POOL, customer.getName());
        }
        // 负责人已存在
        if (!pool && customer.getOwnerUserId() != null) {
            throw exception(CUSTOMER_OWNER_EXISTS, customer.getName());
        }
    }

    /**
     * 校验客户是否被锁定
     *
     * @param customer 客户
     * @param pool     是否被锁定
     */
    private void validateCustomerIsLocked(CrmCustomerDO customer, Boolean pool) {
        if (customer.getLockStatus()) {
            throw exception(pool ? CUSTOMER_LOCKED_PUT_POOL_FAIL : CUSTOMER_LOCKED, customer.getName());
        }
    }

    /**
     * 校验成交状态
     *
     * @param customer 客户
     */
    private void validateCustomerDeal(CrmCustomerDO customer) {
        if (customer.getDealStatus()) {
            throw exception(CUSTOMER_ALREADY_DEAL);
        }
    }

    /**
     * 记录操作日志上下文
     *
     * @param customer      客户
     * @param ownerUserName 负责人名称
     */
    @LogRecord(type = CRM_CUSTOMER_TYPE, subType = CRM_CUSTOMER_RECEIVE_SUB_TYPE, bizNo = "{{#customer.id}}", success = CRM_CUSTOMER_RECEIVE_SUCCESS)
    public void receiveCustomerLog(CrmCustomerDO customer, String ownerUserName) {
        // 记录操作日志上下文
        LogRecordContext.putVariable("customer", customer);
        LogRecordContext.putVariable("ownerUserName", ownerUserName);
    }

    /**
     * 获取自身的代理对象，解决 AOP 生效问题
     *
     * @return 自己
     */
    private CrmCustomerServiceImpl getSelf() {
        return SpringUtil.getBean(getClass());
    }
}
