package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.crm.entity.CrmFollowUpRecordDO;
import com.frank.cloud.module.crm.entity.bo.CrmFollowUpCreateReqBO;
import com.frank.cloud.module.crm.entity.vo.CrmFollowUpRecordPageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmFollowUpRecordSaveReqVO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
import com.frank.cloud.module.crm.mapper.CrmFollowUpRecordMapper;
import com.frank.cloud.module.crm.service.CrmBusinessService;
import com.frank.cloud.module.crm.service.CrmClueService;
import com.frank.cloud.module.crm.service.CrmContactService;
import com.frank.cloud.module.crm.service.CrmContractService;
import com.frank.cloud.module.crm.service.CrmCustomerService;
import com.frank.cloud.module.crm.service.CrmFollowUpRecordService;
import com.frank.cloud.module.crm.service.CrmPermissionService;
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
public class CrmFollowUpRecordServiceImpl implements CrmFollowUpRecordService {

    @Resource
    private CrmFollowUpRecordMapper followUpRecordMapper;

    @Resource
    @Lazy
    private CrmPermissionService permissionService;

    @Resource
    @Lazy
    private CrmBusinessService businessService;

    @Resource
    @Lazy
    private CrmClueService clueService;

    @Resource
    @Lazy
    private CrmContactService contactService;

    @Resource
    @Lazy
    private CrmContractService contractService;

    @Resource
    @Lazy
    private CrmCustomerService customerService;

    /**
     * 创建跟进记录
     *
     * @param createReqVO 创建跟进记录请求
     * @return 跟进记录 Id
     */
    @Override
    @CrmPermission(bizTypeValue = "#createReqVO.bizType", bizId = "#createReqVO.bizId", level = CrmPermissionLevelEnum.WRITE)
    public Long createFollowUpRecord(CrmFollowUpRecordSaveReqVO createReqVO) {
        // 1. 创建更进记录
        CrmFollowUpRecordDO record = BeanUtils.toBean(createReqVO, CrmFollowUpRecordDO.class);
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
        CrmFollowUpRecordDO followUpRecord = validateFollowUpRecordExists(id);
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
    public CrmFollowUpRecordDO getFollowUpRecord(Long id) {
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
    public List<CrmFollowUpRecordDO> getFollowUpRecordByBiz(Integer bizType, Collection<Long> bizIds) {
        return followUpRecordMapper.selectListByBiz(bizType, bizIds);
    }

    /**
     * 创建更进
     *
     * @param list 创建更进请求
     */
    @Override
    public void createFollowUpRecordBatch(List<CrmFollowUpCreateReqBO> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        followUpRecordMapper.insertBatch(BeanUtils.toBean(list, CrmFollowUpRecordDO.class));
    }

    /**
     * 获取跟进记录分页列表（数据权限基于 bizType、 bizId）
     *
     * @param pageReqVO 跟进记录分页请求
     * @return 跟进记录分页列表
     */
    @Override
    @CrmPermission(bizTypeValue = "#pageReqVO.bizType", bizId = "#pageReqVO.bizId", level = CrmPermissionLevelEnum.READ)
    public PageResult<CrmFollowUpRecordDO> getFollowUpRecordPage(CrmFollowUpRecordPageReqVO pageReqVO) {
        return followUpRecordMapper.selectPage(pageReqVO);
    }

    /**
     * 校验跟进记录是否存在
     *
     * @param id 跟进记录 Id
     * @return 跟进记录
     */
    private CrmFollowUpRecordDO validateFollowUpRecordExists(Long id) {
        CrmFollowUpRecordDO followUpRecord = followUpRecordMapper.selectById(id);
        if (followUpRecord == null) {
            throw exception(FOLLOW_UP_RECORD_NOT_EXISTS);
        }
        return followUpRecord;
    }
}
