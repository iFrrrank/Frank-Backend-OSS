package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.number.MoneyUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.crm.entity.BusinessDO;
import com.frank.cloud.module.crm.entity.BusinessProductDO;
import com.frank.cloud.module.crm.entity.BusinessStatusDO;
import com.frank.cloud.module.crm.entity.ContactBusinessDO;
import com.frank.cloud.module.crm.entity.bo.PermissionCreateReqBO;
import com.frank.cloud.module.crm.entity.bo.PermissionTransferReqBO;
import com.frank.cloud.module.crm.entity.vo.BusinessPageReqVO;
import com.frank.cloud.module.crm.entity.vo.BusinessSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.BusinessTransferReqVO;
import com.frank.cloud.module.crm.entity.vo.BusinessUpdateStatusReqVO;
import com.frank.cloud.module.crm.entity.vo.ContactBusinessReqVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFunnelReqVO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
import com.frank.cloud.module.crm.mapper.BusinessMapper;
import com.frank.cloud.module.crm.mapper.BusinessProductMapper;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.BusinessStatusService;
import com.frank.cloud.module.crm.service.ContactBusinessService;
import com.frank.cloud.module.crm.service.ContactService;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.CustomerService;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.crm.service.ProductService;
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
import java.util.Collections;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.diffList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getSumValue;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BUSINESS_DELETE_FAIL_CONTRACT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BUSINESS_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BUSINESS_UPDATE_STATUS_FAIL_END_STATUS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.BUSINESS_UPDATE_STATUS_FAIL_STATUS_EQUALS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_BUSINESS_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_BUSINESS_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_BUSINESS_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_BUSINESS_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_BUSINESS_FOLLOW_UP_SUB_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_BUSINESS_FOLLOW_UP_SUCCESS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_BUSINESS_TRANSFER_SUB_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_BUSINESS_TRANSFER_SUCCESS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_BUSINESS_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_BUSINESS_UPDATE_STATUS_SUB_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_BUSINESS_UPDATE_STATUS_SUCCESS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_BUSINESS_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_BUSINESS_UPDATE_SUCCESS;

@Service
public class BusinessServiceImpl implements BusinessService {

    @Resource
    private BusinessMapper businessMapper;

    @Resource
    private BusinessProductMapper businessProductMapper;

    @Resource
    private BusinessStatusService businessStatusService;

    @Resource
    @Lazy
    private ContractService contractService;

    @Resource
    private CustomerService customerService;

    @Resource
    @Lazy
    private ContactService contactService;

    @Resource
    private PermissionService permissionService;

    @Resource
    private ContactBusinessService contactBusinessService;

    @Resource
    private ProductService productService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 创建商机
     *
     * @param createReqVO 创建商机请求
     * @param userId      用户 Id
     * @return 商机 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_BUSINESS_TYPE, subType = CRM_BUSINESS_CREATE_SUB_TYPE, bizNo = "{{#business.id}}", success = CRM_BUSINESS_CREATE_SUCCESS)
    public Long createBusiness(BusinessSaveReqVO createReqVO, Long userId) {
        // 1.1 校验产品项的有效性
        List<BusinessProductDO> businessProducts = validateBusinessProducts(createReqVO.getProducts());
        // 1.2 校验关联字段
        validateRelationDataExists(createReqVO);

        // 2.1 插入商机
        BusinessDO business = BeanUtils.toBean(createReqVO, BusinessDO.class);
        // 默认状态
        business.setStatusId(businessStatusService.getBusinessStatusListByTypeId(createReqVO.getStatusTypeId()).get(0).getId());
        calculateTotalPrice(business, businessProducts);
        businessMapper.insert(business);
        // 2.2 插入商机关联商品
        if (CollUtil.isNotEmpty(businessProducts)) {
            businessProducts.forEach(item -> item.setBusinessId(business.getId()));
            businessProductMapper.insertBatch(businessProducts);
        }

        // 3. 创建数据权限
        permissionService.createPermission(new PermissionCreateReqBO().setUserId(business.getOwnerUserId())
                .setBizType(CrmBizTypeEnum.CRM_BUSINESS.getType()).setBizId(business.getId())
                .setLevel(CrmPermissionLevelEnum.OWNER.getLevel()));

        // 4. 在联系人的详情页，如果直接【新建商机】，则需要关联下
        if (createReqVO.getContactId() != null) {
            contactBusinessService.createContactBusinessList(new ContactBusinessReqVO().setContactId(createReqVO.getContactId())
                    .setBusinessIds(Collections.singletonList(business.getId())));
        }

        // 5. 记录操作日志上下文
        LogRecordContext.putVariable("business", business);
        return business.getId();
    }

    /**
     * 更新商机
     *
     * @param updateReqVO 更新商机请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_BUSINESS_TYPE, subType = CRM_BUSINESS_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = CRM_BUSINESS_UPDATE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_BUSINESS, bizId = "#updateReqVO.id", level = CrmPermissionLevelEnum.WRITE)
    public void updateBusiness(BusinessSaveReqVO updateReqVO) {
        // 不允许更新的字段
        updateReqVO.setOwnerUserId(null).setStatusTypeId(null);
        // 1.1 校验商机是否存在
        BusinessDO oldBusiness = validateBusinessExists(updateReqVO.getId());
        // 1.2 校验产品项的有效性
        List<BusinessProductDO> businessProducts = validateBusinessProducts(updateReqVO.getProducts());
        // 1.3 校验关联字段
        validateRelationDataExists(updateReqVO);

        // 2.1 更新商机
        BusinessDO updateObj = BeanUtils.toBean(updateReqVO, BusinessDO.class);
        calculateTotalPrice(updateObj, businessProducts);
        businessMapper.updateById(updateObj);
        // 2.2 更新商机关联商品
        updateBusinessProduct(updateObj.getId(), businessProducts);

        // 3. 记录操作日志上下文
        updateReqVO.setOwnerUserId(oldBusiness.getOwnerUserId()); // 避免操作日志出现“删除负责人”的情况
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(oldBusiness, BusinessSaveReqVO.class));
        LogRecordContext.putVariable("businessName", oldBusiness.getName());
    }

    /**
     * 更新商机状态
     *
     * @param updateStatusReqVO 更新商机状态请求
     */
    @Override
    @LogRecord(type = CRM_BUSINESS_TYPE, subType = CRM_BUSINESS_UPDATE_STATUS_SUB_TYPE, bizNo = "{{#reqVO.id}}", success = CRM_BUSINESS_UPDATE_STATUS_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_BUSINESS, bizId = "#reqVO.id", level = CrmPermissionLevelEnum.WRITE)
    public void updateBusinessStatus(BusinessUpdateStatusReqVO updateStatusReqVO) {
        // 1.1 校验存在
        BusinessDO business = validateBusinessExists(updateStatusReqVO.getId());
        // 1.2 校验商机未结束
        if (business.getEndStatus() != null) {
            throw exception(BUSINESS_UPDATE_STATUS_FAIL_END_STATUS);
        }
        // 1.3 校验商机状态
        BusinessStatusDO status = null;
        if (updateStatusReqVO.getStatusId() != null) {
            status = businessStatusService.validateBusinessStatus(business.getStatusTypeId(), updateStatusReqVO.getStatusId());
        }
        // 1.4 校验是不是状态没变更
        if ((updateStatusReqVO.getStatusId() != null && updateStatusReqVO.getStatusId().equals(business.getStatusId()))
                || (updateStatusReqVO.getEndStatus() != null && updateStatusReqVO.getEndStatus().equals(business.getEndStatus()))) {
            throw exception(BUSINESS_UPDATE_STATUS_FAIL_STATUS_EQUALS);
        }

        // 2. 更新商机状态
        businessMapper.updateById(new BusinessDO().setId(updateStatusReqVO.getId()).setStatusId(updateStatusReqVO.getStatusId()).setEndStatus(updateStatusReqVO.getEndStatus()));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("businessName", business.getName());
        LogRecordContext.putVariable("oldStatusName", getBusinessStatusName(business.getEndStatus(), businessStatusService.getBusinessStatus(business.getStatusId())));
        LogRecordContext.putVariable("newStatusName", getBusinessStatusName(updateStatusReqVO.getEndStatus(), status));
    }

    /**
     * 删除商机
     *
     * @param id 商机 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_BUSINESS_TYPE, subType = CRM_BUSINESS_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = CRM_BUSINESS_DELETE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_BUSINESS, bizId = "#id", level = CrmPermissionLevelEnum.OWNER)
    public void deleteBusiness(Long id) {
        // 1.1 校验存在
        BusinessDO business = validateBusinessExists(id);
        // 1.2 校验是否关联合同
        validateContractExists(id);

        // 删除商机
        businessMapper.deleteById(id);
        // 删除数据权限
        permissionService.deletePermission(CrmBizTypeEnum.CRM_BUSINESS.getType(), id);

        // 记录操作日志上下文
        LogRecordContext.putVariable("businessName", business.getName());
    }

    /**
     * 获取商机详情
     *
     * @param id 商机 Id
     * @return 商机详情
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_BUSINESS, bizId = "#id", level = CrmPermissionLevelEnum.READ)
    public BusinessDO getBusiness(Long id) {
        return businessMapper.selectById(id);
    }

    /**
     * 通过商机 Id 获取商机产品列表
     *
     * @param businessId 商机 Id
     * @return 商机产品列表
     */
    @Override
    public List<BusinessProductDO> getBusinessProductListByBusinessId(Long businessId) {
        return businessProductMapper.selectListByBusinessId(businessId);
    }

    /**
     * 获取商机分页列表
     * 数据权限：基于 {@link BusinessDO}
     *
     * @param pageReqVO 商机分页请求
     * @param userId    用户 Id
     * @return 商机分页列表
     */
    @Override
    public PageResult<BusinessDO> getBusinessPage(BusinessPageReqVO pageReqVO, Long userId) {
        return businessMapper.selectPage(pageReqVO, userId);
    }

    /**
     * 基于指定客户获取商机分页列表
     *
     * @param pageReqVO 商机分页请求
     * @return 商机分页列表
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CUSTOMER, bizId = "#pageReqVO.customerId", level = CrmPermissionLevelEnum.READ)
    public PageResult<BusinessDO> getBusinessPageByCustomerId(BusinessPageReqVO pageReqVO) {
        return businessMapper.selectPageByCustomerId(pageReqVO);
    }

    /**
     * 获取联系人的商机分页列表
     *
     * @param pageReqVO 商机分页请求
     * @return 商机分页列表
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_CONTACT, bizId = "#pageReqVO.contactId", level = CrmPermissionLevelEnum.READ)
    public PageResult<BusinessDO> getBusinessPageByContact(BusinessPageReqVO pageReqVO) {
        // 1. 查询关联的商机 Id
        List<ContactBusinessDO> contactBusinessList = contactBusinessService.getContactBusinessListByContactId(pageReqVO.getContactId());
        if (CollUtil.isEmpty(contactBusinessList)) {
            return PageResult.empty();
        }
        // 2. 查询商机分页列表
        return businessMapper.selectPageByContactId(pageReqVO, convertSet(contactBusinessList, ContactBusinessDO::getBusinessId));
    }

    /**
     * 商机转移
     *
     * @param reqVO  商机转移请求
     * @param userId 用户 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_BUSINESS_TYPE, subType = CRM_BUSINESS_TRANSFER_SUB_TYPE, bizNo = "{{#reqVO.id}}", success = CRM_BUSINESS_TRANSFER_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_BUSINESS, bizId = "#reqVO.id", level = CrmPermissionLevelEnum.OWNER)
    public void transferBusiness(BusinessTransferReqVO reqVO, Long userId) {
        // 1. 校验商机是否存在
        BusinessDO business = validateBusinessExists(reqVO.getId());

        // 2.1 数据权限转移
        permissionService.transferPermission(new PermissionTransferReqBO(userId, CrmBizTypeEnum.CRM_BUSINESS.getType(), reqVO.getId(), reqVO.getNewOwnerUserId(), reqVO.getOldOwnerPermissionLevel()));
        // 2.2 设置新的负责人
        businessMapper.updateOwnerUserIdById(reqVO.getId(), reqVO.getNewOwnerUserId());

        // 记录操作日志上下文
        LogRecordContext.putVariable("business", business);
    }

    /**
     * 获取使用指定商机状态组的商机数量
     *
     * @param statusTypeId 商机状态组 Id
     * @return 商机数量
     */
    @Override
    public Long getBusinessCountByStatusTypeId(Long statusTypeId) {
        return businessMapper.selectCountByStatusTypeId(statusTypeId);
    }

    /**
     * 校验商机是否有效
     *
     * @param id 商机 Id
     * @return 商机
     */
    @Override
    public BusinessDO validateBusiness(Long id) {
        return validateBusinessExists(id);
    }

    /**
     * 获取商机列表
     *
     * @param ids 商机 Ids
     * @return 商机列表
     */
    @Override
    public List<BusinessDO> getBusinessList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return businessMapper.selectByIds(ids);
    }

    /**
     * 获取关联客户的商机数量
     *
     * @param customerId 客户 Id
     * @return 商机数量
     */
    @Override
    public Long getBusinessCountByCustomerId(Long customerId) {
        return businessMapper.selectCount(BusinessDO::getCustomerId, customerId);
    }

    /**
     * 获取商机列表
     *
     * @param customerId  客户 Id
     * @param ownerUserId 负责人 Id
     * @return 商机列表
     */
    @Override
    public List<BusinessDO> getBusinessListByCustomerIdOwnerUserId(Long customerId, Long ownerUserId) {
        return businessMapper.selectListByCustomerIdOwnerUserId(customerId, ownerUserId);
    }

    /**
     * 更新商机相关跟进信息
     *
     * @param id                 商机 Id
     * @param contactNextTime    下次联系时间
     * @param contactLastContent 最后联系内容
     */
    @Override
    @LogRecord(type = CRM_BUSINESS_TYPE, subType = CRM_BUSINESS_FOLLOW_UP_SUB_TYPE, bizNo = "{{#id}}", success = CRM_BUSINESS_FOLLOW_UP_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_BUSINESS, bizId = "#id", level = CrmPermissionLevelEnum.WRITE)
    public void updateBusinessFollowUp(Long id, LocalDateTime contactNextTime, String contactLastContent) {
        // 1. 校验存在
        BusinessDO business = validateBusinessExists(id);

        // 2. 更新联系人的跟进信息
        businessMapper.updateById(new BusinessDO().setId(id).setFollowUpStatus(true).setContactNextTime(contactNextTime)
                .setContactLastTime(LocalDateTime.now()));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("businessName", business.getName());
    }

    /**
     * 更新商机的下次联系时间
     *
     * @param ids             商机 Ids
     * @param contactNextTime 下次联系时间
     */
    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_BUSINESS, bizId = "#ids", level = CrmPermissionLevelEnum.WRITE)
    public void updateBusinessContactNextTime(Collection<Long> ids, LocalDateTime contactNextTime) {
        businessMapper.updateBatch(convertList(ids, id -> new BusinessDO().setId(id).setContactNextTime(contactNextTime)));
    }

    /**
     * 获取商机分页列表，目前用于【数据统计】
     *
     * @param pageVO 商机分页请求
     * @return 商机分页列表
     */
    @Override
    public PageResult<BusinessDO> getBusinessPageByDate(StatisticsFunnelReqVO pageVO) {
        return businessMapper.selectPage(pageVO);
    }

    /**
     * 校验产品项的有效性
     *
     * @param list 产品列表
     * @return 产品详情列表
     */
    private List<BusinessProductDO> validateBusinessProducts(List<BusinessSaveReqVO.BusinessProduct> list) {
        // 1. 校验产品存在
        productService.validProductList(convertSet(list, BusinessSaveReqVO.BusinessProduct::getProductId));
        // 2. 转化为 BusinessProductDO 列表
        return convertList(list, o -> BeanUtils.toBean(o, BusinessProductDO.class, item -> item.setTotalPrice(MoneyUtils.priceMultiply(item.getBusinessPrice(), item.getCount()))));
    }

    /**
     * 校验产品关联字段
     *
     * @param saveReqVO 商机产品请求
     */
    private void validateRelationDataExists(BusinessSaveReqVO saveReqVO) {
        // 校验商机状态
        if (saveReqVO.getStatusTypeId() != null) {
            businessStatusService.validateBusinessStatusType(saveReqVO.getStatusTypeId());
        }
        // 校验客户
        if (saveReqVO.getCustomerId() != null) {
            customerService.validateCustomer(saveReqVO.getCustomerId());
        }
        // 校验联系人
        if (saveReqVO.getContactId() != null) {
            contactService.validateContact(saveReqVO.getContactId());
        }
        // 校验负责人
        if (saveReqVO.getOwnerUserId() != null) {
            adminUserApi.validateUser(saveReqVO.getOwnerUserId());
        }
    }

    /**
     * 计算产品总价
     *
     * @param business         商机
     * @param businessProducts 商机产品列表
     */
    private void calculateTotalPrice(BusinessDO business, List<BusinessProductDO> businessProducts) {
        business.setTotalProductPrice(getSumValue(businessProducts, BusinessProductDO::getTotalPrice, BigDecimal::add, BigDecimal.ZERO));
        BigDecimal discountPrice = MoneyUtils.priceMultiplyPercent(business.getTotalProductPrice(), business.getDiscountPercent());
        business.setTotalPrice(business.getTotalProductPrice().subtract(discountPrice));
    }

    /**
     * 校验商机是否存在
     *
     * @param id 商机 Id
     * @return 商机
     */
    private BusinessDO validateBusinessExists(Long id) {
        BusinessDO crmBusiness = businessMapper.selectById(id);
        if (crmBusiness == null) {
            throw exception(BUSINESS_NOT_EXISTS);
        }
        return crmBusiness;
    }

    /**
     * 更新商机产品
     *
     * @param id      商机产品 Id
     * @param newList 新的商机产品列表
     */
    private void updateBusinessProduct(Long id, List<BusinessProductDO> newList) {
        List<BusinessProductDO> oldList = businessProductMapper.selectListByBusinessId(id);
        // id 不同，就认为是不同的记录
        List<List<BusinessProductDO>> diffList = diffList(oldList, newList, (oldVal, newVal) -> oldVal.getId().equals(newVal.getId()));
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            diffList.get(0).forEach(o -> o.setBusinessId(id));
            businessProductMapper.insertBatch(diffList.get(0));
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            businessProductMapper.updateBatch(diffList.get(1));
        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            businessProductMapper.deleteByIds(convertSet(diffList.get(2), BusinessProductDO::getId));
        }
    }

    /**
     * 校验是否关联合同
     *
     * @param businessId 商机 Id
     */
    private void validateContractExists(Long businessId) {
        if (contractService.getContractCountByBusinessId(businessId) > 0) {
            throw exception(BUSINESS_DELETE_FAIL_CONTRACT_EXISTS);
        }
    }
}
