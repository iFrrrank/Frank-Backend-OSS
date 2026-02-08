package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.crm.entity.ContactBusinessDO;
import com.frank.cloud.module.crm.entity.ContactDO;
import com.frank.cloud.module.crm.entity.bo.PermissionCreateReqBO;
import com.frank.cloud.module.crm.entity.bo.PermissionTransferReqBO;
import com.frank.cloud.module.crm.entity.vo.ContactBusinessReqVO;
import com.frank.cloud.module.crm.entity.vo.ContactPageReqVO;
import com.frank.cloud.module.crm.entity.vo.ContactSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.ContactTransferReqVO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
import com.frank.cloud.module.crm.mapper.ContactMapper;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.ContactBusinessService;
import com.frank.cloud.module.crm.service.ContactService;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.CustomerService;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.pojo.PageParam.PAGE_SIZE_NONE;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BUSINESS_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CONTACT_DELETE_FAIL_CONTRACT_LINK_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CONTACT_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CONTACT_UPDATE_OWNER_USER_FAIL;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTACT_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTACT_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTACT_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTACT_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTACT_FOLLOW_UP_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTACT_FOLLOW_UP_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTACT_TRANSFER_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTACT_TRANSFER_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTACT_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTACT_UPDATE_OWNER_USER_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTACT_UPDATE_OWNER_USER_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTACT_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTACT_UPDATE_SUCCESS;
import static java.util.Collections.singletonList;

@Service
public class ContactServiceImpl implements ContactService {

    @Resource
    private ContactMapper contactMapper;

    @Resource
    private CustomerService customerService;

    @Resource
    private PermissionService permissionService;
    @Resource
    @Lazy
    private ContractService contractService;

    @Resource
    private ContactBusinessService contactBusinessService;

    @Resource
    private BusinessService businessService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 创建联系人
     *
     * @param createReqVO 创建联系人请求
     * @param userId      用户 Id
     * @return 联系人 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CONTACT_TYPE, subType = CRM_CONTACT_CREATE_SUB_TYPE, bizNo = "{{#contact.id}}", success = CRM_CONTACT_CREATE_SUCCESS)
    public Long createContact(ContactSaveReqVO createReqVO, Long userId) {
        createReqVO.setId(null);
        // 1. 校验关联数据
        validateRelationDataExists(createReqVO);

        // 2. 插入联系人
        ContactDO contact = BeanUtils.toBean(createReqVO, ContactDO.class);
        contactMapper.insert(contact);

        // 3. 创建数据权限
        permissionService.createPermission(new PermissionCreateReqBO().setUserId(userId).setBizType(CrmBizTypeEnum.CRM_CONTACT.getType())
                .setBizId(contact.getId()).setLevel(CrmPermissionLevelEnum.OWNER.getLevel()));

        // 4. 如果有关联商机，则需要创建关联
        if (createReqVO.getBusinessId() != null) {
            contactBusinessService.createContactBusinessList(new ContactBusinessReqVO().setContactId(contact.getId()).setBusinessIds(singletonList(createReqVO.getBusinessId())));
        }

        // 5. 记录操作日志
        LogRecordContext.putVariable("contact", contact);
        return contact.getId();
    }

    /**
     * 更新联系人
     *
     * @param updateReqVO 更新联系人请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CONTACT_TYPE, subType = CRM_CONTACT_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = CRM_CONTACT_UPDATE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTACT, bizId = "#updateReqVO.id", level = CrmPermissionLevelEnum.WRITE)
    public void updateContact(ContactSaveReqVO updateReqVO) {
        // 1.1 校验存在
        ContactDO oldContact = validateContactExists(updateReqVO.getId());
        // 1.2 校验关联数据
        validateRelationDataExists(updateReqVO);

        // 2. 更新联系人
        ContactDO updateObj = BeanUtils.toBean(updateReqVO, ContactDO.class);
        contactMapper.updateById(updateObj);

        // 3. 记录操作日志
        // 避免操作日志出现“删除负责人”的情况
        updateReqVO.setOwnerUserId(oldContact.getOwnerUserId());
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(oldContact, ContactSaveReqVO.class));
        LogRecordContext.putVariable("contactName", oldContact.getName());
    }

    /**
     * 删除联系人
     *
     * @param id 联系人 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CONTACT_TYPE, subType = CRM_CONTACT_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = CRM_CONTACT_DELETE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTACT, bizId = "#id", level = CrmPermissionLevelEnum.OWNER)
    public void deleteContact(Long id) {
        // 1.1 校验联系人是否存在
        ContactDO contact = validateContactExists(id);
        // 1.2 校验是否关联合同
        if (contractService.getContractCountByContactId(id) > 0) {
            throw exception(CONTACT_DELETE_FAIL_CONTRACT_LINK_EXISTS);
        }

        // 2. 删除联系人
        contactMapper.deleteById(id);

        // 4.1 删除商机关联
        contactBusinessService.deleteContactBusinessByContactId(id);
        // 4.2 删除数据权限
        permissionService.deletePermission(CrmBizTypeEnum.CRM_CONTACT.getType(), id);

        // 记录操作日志上下文
        LogRecordContext.putVariable("contactName", contact.getName());
    }

    /**
     * 获取联系人详情
     *
     * @param id 联系人 Id
     * @return 联系人
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTACT, bizId = "#id", level = CrmPermissionLevelEnum.READ)
    public ContactDO getContact(Long id) {
        return contactMapper.selectById(id);
    }

    /**
     * 校验联系人
     *
     * @param id 联系人 Id
     */
    @Override
    public void validateContact(Long id) {
        validateContactExists(id);
    }

    /**
     * 获取联系人列表
     *
     * @param ids 联系人 Ids
     * @return 联系人列表
     */
    @Override
    public List<ContactDO> getContactList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return contactMapper.selectByIds(ids);
    }

    /**
     * 获取联系人列表（校验权限）
     *
     * @param userId 用户 Id
     * @return 联系人列表
     */
    @Override
    public List<ContactDO> getContactList(Long userId) {
        ContactPageReqVO reqVO = new ContactPageReqVO();
        // 不分页
        reqVO.setPageSize(PAGE_SIZE_NONE);
        return contactMapper.selectPage(reqVO, userId).getList();
    }

    /**
     * 获取联系人分页列表
     *
     * @param pageVO 联系人分页请求
     * @param userId 用户 Id
     * @return 联系人分页列表
     */
    @Override
    public PageResult<ContactDO> getContactPage(ContactPageReqVO pageVO, Long userId) {
        return contactMapper.selectPage(pageVO, userId);
    }

    /**
     * 通过客户获取联系人分页列表
     *
     * @param pageVO 联系人分页请求
     * @return 联系人分页列表
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CUSTOMER, bizId = "#pageVO.customerId", level = CrmPermissionLevelEnum.READ)
    public PageResult<ContactDO> getContactPageByCustomerId(ContactPageReqVO pageVO) {
        return contactMapper.selectPageByCustomerId(pageVO);
    }

    /**
     * 通过商机获取联系人分页列表
     *
     * @param pageVO 联系人分页请求
     * @return 联系人分页列表
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_BUSINESS, bizId = "#pageVO.businessId", level = CrmPermissionLevelEnum.READ)
    public PageResult<ContactDO> getContactPageByBusinessId(ContactPageReqVO pageVO) {
        List<ContactBusinessDO> contactBusinessList = contactBusinessService.getContactBusinessListByBusinessId(pageVO.getBusinessId());
        if (CollUtil.isEmpty(contactBusinessList)) {
            return PageResult.empty();
        }
        return contactMapper.selectPageByBusinessId(pageVO, convertSet(contactBusinessList, ContactBusinessDO::getContactId));
    }

    /**
     * 联系人转移
     *
     * @param reqVO  联系人转移请求
     * @param userId 用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CONTACT_TYPE, subType = CRM_CONTACT_TRANSFER_SUB_TYPE, bizNo = "{{#reqVO.id}}", success = CRM_CONTACT_TRANSFER_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTACT, bizId = "#reqVO.id", level = CrmPermissionLevelEnum.OWNER)
    public void transferContact(ContactTransferReqVO reqVO, Long userId) {
        // 1 校验联系人是否存在
        ContactDO contact = validateContactExists(reqVO.getId());

        // 2.1 数据权限转移
        permissionService.transferPermission(new PermissionTransferReqBO(userId, CrmBizTypeEnum.CRM_CONTACT.getType(), reqVO.getId(), reqVO.getNewOwnerUserId(), reqVO.getOldOwnerPermissionLevel()));
        // 2.2 设置新的负责人
        contactMapper.updateById(new ContactDO().setId(reqVO.getId()).setOwnerUserId(reqVO.getNewOwnerUserId()));

        // 3. 记录转移日志
        LogRecordContext.putVariable("contact", contact);
    }

    /**
     * 获取关联客户的联系人数量
     *
     * @param customerId 客户 Id
     * @return 联系人数量
     */
    @Override
    public Long getContactCountByCustomerId(Long customerId) {
        return contactMapper.selectCount(ContactDO::getCustomerId, customerId);
    }

    /**
     * 获取联系人列表
     *
     * @param customerId 客户 Id
     * @param userId     负责人 Id
     * @return 联系人列表
     */
    @Override
    public List<ContactDO> getContactListByCustomerIdOwnerUserId(Long customerId, Long userId) {
        return contactMapper.selectListByCustomerIdOwnerUserId(customerId, userId);
    }

    /**
     * 更新指定客户的联系人的负责人
     * 数据权限基于 【客户】
     *
     * @param customerId  客户 Id
     * @param ownerUserId 用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CUSTOMER, bizId = "#customerId", level = CrmPermissionLevelEnum.OWNER)
    public void updateOwnerUserIdByCustomerId(Long customerId, Long ownerUserId) {
        // 1. 校验存在
        List<ContactDO> contacts = contactMapper.selectListByCustomerId(customerId);
        if (CollUtil.isEmpty(contacts)) {
            return;
        }
        int count = contactMapper.updateOwnerUserIdByCustomerId(customerId, ownerUserId);
        if (count == 0) {
            throw exception(CONTACT_UPDATE_OWNER_USER_FAIL);
        }

        // 2. 记录操作日志
        for (ContactDO contact : contacts) {
            receiveContactLog(contact, ownerUserId);
        }
    }

    /**
     * 更新联系人相关跟进信息
     *
     * @param id                 联系人 Id
     * @param contactNextTime    下次联系时间
     * @param contactLastContent 最后联系内容
     */
    @Override
    @LogRecord(type = CRM_CONTACT_TYPE, subType = CRM_CONTACT_FOLLOW_UP_SUB_TYPE, bizNo = "{{#id}}", success = CRM_CONTACT_FOLLOW_UP_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTACT, bizId = "#id", level = CrmPermissionLevelEnum.WRITE)
    public void updateContactFollowUp(Long id, LocalDateTime contactNextTime, String contactLastContent) {
        // 1. 校验存在
        ContactDO contact = validateContactExists(id);

        // 2. 更新联系人的跟进信息
        contactMapper.updateById(new ContactDO().setId(id).setContactNextTime(contactNextTime)
                .setContactLastTime(LocalDateTime.now()).setContactLastContent(contactLastContent));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("contactName", contact.getName());
    }

    /**
     * 更新联系人的下次联系时间
     *
     * @param ids             联系人 Ids
     * @param contactNextTime 下次联系时间
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTACT, bizId = "#ids", level = CrmPermissionLevelEnum.WRITE)
    public void updateContactContactNextTime(Collection<Long> ids, LocalDateTime contactNextTime) {
        contactMapper.updateBatch(convertList(ids, id -> new ContactDO().setId(id).setContactNextTime(contactNextTime)));
    }

    /**
     * 校验联系人是否存在
     *
     * @param id 联系人 Id
     * @return 联系人
     */
    private ContactDO validateContactExists(Long id) {
        ContactDO contact = contactMapper.selectById(id);
        if (contact == null) {
            throw exception(CONTACT_NOT_EXISTS);
        }
        return contact;
    }

    /**
     * 校验关联的数据是否都存在
     *
     * @param saveReqVO 联系人创建请求
     */
    private void validateRelationDataExists(ContactSaveReqVO saveReqVO) {
        // 1. 校验客户
        if (saveReqVO.getCustomerId() != null && customerService.getCustomer(saveReqVO.getCustomerId()) == null) {
            customerService.validateCustomer(saveReqVO.getCustomerId());
        }
        // 2. 校验负责人
        if (saveReqVO.getOwnerUserId() != null) {
            adminUserApi.validateUser(saveReqVO.getOwnerUserId());
        }
        // 3. 直属上级
        if (saveReqVO.getParentId() != null) {
            validateContactExists(saveReqVO.getParentId());
        }
        // 4. 如果有关联商机，则需要校验存在
        if (saveReqVO.getBusinessId() != null && businessService.getBusiness(saveReqVO.getBusinessId()) == null) {
            throw exception(BUSINESS_NOT_EXISTS);
        }
    }

    /**
     * 记录操作日志上下文
     *
     * @param contact     联系人
     * @param ownerUserId 用户 Id
     */
    @LogRecord(type = CRM_CONTACT_TYPE, subType = CRM_CONTACT_UPDATE_OWNER_USER_SUB_TYPE, bizNo = "{{#contact.id}}", success = CRM_CONTACT_UPDATE_OWNER_USER_SUCCESS)
    public void receiveContactLog(ContactDO contact, Long ownerUserId) {
        // 记录操作日志上下文
        LogRecordContext.putVariable("contact", contact);
        LogRecordContext.putVariable("ownerUserId", ownerUserId);
    }
}
