package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.module.crm.entity.CrmBusinessDO;
import com.frank.cloud.module.crm.entity.CrmContactBusinessDO;
import com.frank.cloud.module.crm.entity.CrmContactDO;
import com.frank.cloud.module.crm.entity.vo.CrmContactBusiness2ReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmContactBusinessReqVO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
import com.frank.cloud.module.crm.mapper.CrmContactBusinessMapper;
import com.frank.cloud.module.crm.service.CrmBusinessService;
import com.frank.cloud.module.crm.service.CrmContactBusinessService;
import com.frank.cloud.module.crm.service.CrmContactService;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BUSINESS_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CONTACT_NOT_EXISTS;

@Service
public class CrmContactBusinessServiceImpl implements CrmContactBusinessService {

    @Resource
    private CrmContactBusinessMapper contactBusinessMapper;

    @Resource
    @Lazy
    private CrmBusinessService businessService;

    @Resource
    @Lazy
    private CrmContactService contactService;

    /**
     * 创建联系人与商机的关联【通过联系人，关联商机】
     *
     * @param createReqVO 联系人商机创建请求
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTACT, bizId = "#createReqVO.contactId", level = CrmPermissionLevelEnum.WRITE)
    public void createContactBusinessList(CrmContactBusinessReqVO createReqVO) {
        CrmContactDO contact = contactService.getContact(createReqVO.getContactId());
        if (contact == null) {
            throw exception(CONTACT_NOT_EXISTS);
        }
        // 遍历处理，考虑到一般数量不会太多，代码处理简单
        List<CrmContactBusinessDO> saveDoList = new ArrayList<>();
        createReqVO.getBusinessIds().forEach(businessId -> {
            CrmBusinessDO business = businessService.getBusiness(businessId);
            if (business == null) {
                throw exception(BUSINESS_NOT_EXISTS);
            }
            // 关联判重
            if (contactBusinessMapper.selectByContactIdAndBusinessId(createReqVO.getContactId(), businessId) != null) {
                return;
            }
            saveDoList.add(new CrmContactBusinessDO(null, createReqVO.getContactId(), businessId));
        });
        // 批量插入
        if (CollUtil.isNotEmpty(saveDoList)) {
            contactBusinessMapper.insertBatch(saveDoList);
        }
    }

    /**
     * 通过联系人 Id 获取联系人与商机的关联列表
     *
     * @param contactId 联系人 Id
     * @return 联系人商机关联
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTACT, bizId = "#contactId", level = CrmPermissionLevelEnum.READ)
    public List<CrmContactBusinessDO> getContactBusinessListByContactId(Long contactId) {
        return contactBusinessMapper.selectListByContactId(contactId);
    }

    /**
     * 通过联系人 Id 删除联系人与商机的关联
     *
     * @param contactId 联系人 Id
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTACT, bizId = "#contactId", level = CrmPermissionLevelEnum.WRITE)
    public void deleteContactBusinessByContactId(Long contactId) {
        contactBusinessMapper.delete(CrmContactBusinessDO::getContactId, contactId);
    }

    /**
     * 通过商机 Id 获取联系人与商机的关联列表
     *
     * @param businessId 商机 Id
     * @return 联系人商机关联
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_BUSINESS, bizId = "#businessId", level = CrmPermissionLevelEnum.READ)
    public List<CrmContactBusinessDO> getContactBusinessListByBusinessId(Long businessId) {
        return contactBusinessMapper.selectListByBusinessId(businessId);
    }

    /**
     * 创建联系人与商机的关联【通过商机，关联联系人】
     *
     * @param createReqVO 创建联系人与商机的关联请求
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_BUSINESS, bizId = "#createReqVO.businessId", level = CrmPermissionLevelEnum.WRITE)
    public void createContactBusinessList2(CrmContactBusiness2ReqVO createReqVO) {
        CrmBusinessDO business = businessService.getBusiness(createReqVO.getBusinessId());
        if (business == null) {
            throw exception(BUSINESS_NOT_EXISTS);
        }
        List<CrmContactBusinessDO> saveDoList = new ArrayList<>();
        createReqVO.getContactIds().forEach(contactId -> {
            CrmContactDO contact = contactService.getContact(contactId);
            if (contact == null) {
                throw exception(CONTACT_NOT_EXISTS);
            }
            // 关联判重
            if (contactBusinessMapper.selectByContactIdAndBusinessId(contactId, createReqVO.getBusinessId()) != null) {
                return;
            }
            saveDoList.add(new CrmContactBusinessDO(null, contactId, createReqVO.getBusinessId()));
        });
        // 批量插入
        if (CollUtil.isNotEmpty(saveDoList)) {
            contactBusinessMapper.insertBatch(saveDoList);
        }
    }

    /**
     * 删除联系人与联系人的关联
     *
     * @param deleteReqVO 删除联系人与联系人的关联请求
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTACT, bizId = "#deleteReqVO.contactId", level = CrmPermissionLevelEnum.WRITE)
    public void deleteContactBusinessList(CrmContactBusinessReqVO deleteReqVO) {
        CrmContactDO contact = contactService.getContact(deleteReqVO.getContactId());
        if (contact == null) {
            throw exception(CONTACT_NOT_EXISTS);
        }
        // 直接删除
        contactBusinessMapper.deleteByContactIdAndBusinessId(deleteReqVO.getContactId(), deleteReqVO.getBusinessIds());
    }

    /**
     * 删除联系人与商机的关联【通过商机，取关联系人】
     *
     * @param deleteReqVO 删除联系人与联系人的关联请求
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_BUSINESS, bizId = "#deleteReqVO.businessId", level = CrmPermissionLevelEnum.WRITE)
    public void deleteContactBusinessList2(CrmContactBusiness2ReqVO deleteReqVO) {
        CrmBusinessDO business = businessService.getBusiness(deleteReqVO.getBusinessId());
        if (business == null) {
            throw exception(BUSINESS_NOT_EXISTS);
        }
        // 直接删除
        contactBusinessMapper.deleteByBusinessIdAndContactId(deleteReqVO.getBusinessId(), deleteReqVO.getContactIds());
    }
}
