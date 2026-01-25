package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.crm.entity.FollowUpRecordDO;
import com.frank.cloud.module.crm.entity.bo.FollowUpCreateReqBO;
import com.frank.cloud.module.crm.entity.vo.FollowUpRecordPageReqVO;
import com.frank.cloud.module.crm.entity.vo.FollowUpRecordSaveReqVO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
import com.frank.cloud.module.crm.mapper.FollowUpRecordMapper;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.ClueService;
import com.frank.cloud.module.crm.service.ContactService;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.CustomerService;
import com.frank.cloud.module.crm.service.FollowUpRecordService;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.FOLLOW_UP_RECORD_DELETE_DENIED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.FOLLOW_UP_RECORD_NOT_EXISTS;

@Service
public class FollowUpRecordServiceImpl implements FollowUpRecordService {

    @Resource
    private FollowUpRecordMapper followUpRecordMapper;

    @Resource
    @Lazy
    private PermissionService permissionService;

    @Resource
    @Lazy
    private BusinessService businessService;

    @Resource
    @Lazy
    private ClueService clueService;

    @Resource
    @Lazy
    private ContactService contactService;

    @Resource
    @Lazy
    private ContractService contractService;

    @Resource
    @Lazy
    private CustomerService customerService;

    /**
     * 创建跟进记录
     *
     * @param createReqVO 创建跟进记录请求
     * @return 跟进记录 Id
     */
    @Override
    @CrmPermission(bizTypeValue = "#createReqVO.bizType", bizId = "#createReqVO.bizId", level = CrmPermissionLevelEnum.WRITE)
    public Long createFollowUpRecord(FollowUpRecordSaveReqVO createReqVO) {
        // 1. 创建更进记录
        FollowUpRecordDO record = BeanUtils.toBean(createReqVO, FollowUpRecordDO.class);
        followUpRecordMapper.insert(record);

        // 2. 更新 bizId 对应的记录
        // 更新客户跟进信息
        if (ObjUtil.equal(CrmBizTypeEnum.CRM_CUSTOMER.getType(), record.getBizType())) {
            customerService.updateCustomerFollowUp(record.getBizId(), record.getNextTime(), record.getContent());
        }
        // 更新商机跟进信息
        if (ObjUtil.equal(CrmBizTypeEnum.CRM_BUSINESS.getType(), record.getBizType())) {
            businessService.updateBusinessFollowUp(record.getBizId(), record.getNextTime(), record.getContent());
        }
        // 更新线索跟进信息
        if (ObjUtil.equal(CrmBizTypeEnum.CRM_CLUE.getType(), record.getBizType())) {
            clueService.updateClueFollowUp(record.getBizId(), record.getNextTime(), record.getContent());
        }
        // 更新联系人跟进信息
        if (ObjUtil.equal(CrmBizTypeEnum.CRM_CONTACT.getType(), record.getBizType())) {
            contactService.updateContactFollowUp(record.getBizId(), record.getNextTime(), record.getContent());
        }
        // 更新合同跟进信息
        if (ObjUtil.equal(CrmBizTypeEnum.CRM_CONTRACT.getType(), record.getBizType())) {
            contractService.updateContractFollowUp(record.getBizId(), record.getNextTime(), record.getContent());
        }

        // 3.1 更新 contactIds 对应的记录，只更新 nextTime
        if (CollUtil.isNotEmpty(createReqVO.getContactIds())) {
            contactService.updateContactContactNextTime(createReqVO.getContactIds(), createReqVO.getNextTime());
        }
        // 3.2 需要更新 businessIds 对应的记录，只更新 nextTime
        if (CollUtil.isNotEmpty(createReqVO.getBusinessIds())) {
            businessService.updateBusinessContactNextTime(createReqVO.getBusinessIds(), createReqVO.getNextTime());
        }
        return record.getId();
    }

    /**
     * 删除跟进记录
     *
     * @param id     跟进记录 Id
     * @param userId 用户 Id
     */
    @Override
    public void deleteFollowUpRecord(Long id, Long userId) {
        // 校验存在
        FollowUpRecordDO followUpRecord = validateFollowUpRecordExists(id);
        // 校验权限
        if (!permissionService.hasPermission(followUpRecord.getBizType(), followUpRecord.getBizId(), userId, CrmPermissionLevelEnum.OWNER)) {
            throw exception(FOLLOW_UP_RECORD_DELETE_DENIED);
        }
        // 删除
        followUpRecordMapper.deleteById(id);
    }

    /**
     * 删除跟进
     *
     * @param bizType 模块类型
     * @param bizId   模块数据 Id
     */
    @Override
    public void deleteFollowUpRecordByBiz(Integer bizType, Long bizId) {
        followUpRecordMapper.deleteByBiz(bizType, bizId);
    }

    /**
     * 获取跟进记录
     *
     * @param id 跟进记录 Id
     * @return 跟进记录
     */
    @Override
    public FollowUpRecordDO getFollowUpRecord(Long id) {
        return followUpRecordMapper.selectById(id);
    }

    /**
     * 获取跟进记录
     *
     * @param bizType 模块类型
     * @param bizIds  模块数据 Id
     * @return 跟进列表
     */
    @Override
    public List<FollowUpRecordDO> getFollowUpRecordByBiz(Integer bizType, Collection<Long> bizIds) {
        return followUpRecordMapper.selectListByBiz(bizType, bizIds);
    }

    /**
     * 创建更进
     *
     * @param list 创建更进请求
     */
    @Override
    public void createFollowUpRecordBatch(List<FollowUpCreateReqBO> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        followUpRecordMapper.insertBatch(BeanUtils.toBean(list, FollowUpRecordDO.class));
    }

    /**
     * 获取跟进记录分页列表（数据权限基于 bizType、 bizId）
     *
     * @param pageReqVO 跟进记录分页请求
     * @return 跟进记录分页列表
     */
    @Override
    @CrmPermission(bizTypeValue = "#pageReqVO.bizType", bizId = "#pageReqVO.bizId", level = CrmPermissionLevelEnum.READ)
    public PageResult<FollowUpRecordDO> getFollowUpRecordPage(FollowUpRecordPageReqVO pageReqVO) {
        return followUpRecordMapper.selectPage(pageReqVO);
    }

    /**
     * 校验跟进记录是否存在
     *
     * @param id 跟进记录 Id
     * @return 跟进记录
     */
    private FollowUpRecordDO validateFollowUpRecordExists(Long id) {
        FollowUpRecordDO followUpRecord = followUpRecordMapper.selectById(id);
        if (followUpRecord == null) {
            throw exception(FOLLOW_UP_RECORD_NOT_EXISTS);
        }
        return followUpRecord;
    }
}
