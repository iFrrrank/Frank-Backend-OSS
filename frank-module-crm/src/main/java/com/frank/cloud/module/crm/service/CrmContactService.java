package com.frank.cloud.module.crm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.CrmContactDO;
import com.frank.cloud.module.crm.entity.vo.CrmContactPageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmContactSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmContactTransferReqVO;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface CrmContactService {

    /**
     * 创建联系人
     *
     * @param createReqVO 创建联系人请求
     * @param userId      用户 Id
     * @return 联系人 Id
     */
    Long createContact(@Valid CrmContactSaveReqVO createReqVO, Long userId);

    /**
     * 更新联系人
     *
     * @param updateReqVO 更新联系人请求
     */
    void updateContact(@Valid CrmContactSaveReqVO updateReqVO);

    /**
     * 删除联系人
     *
     * @param id 联系人 Id
     */
    void deleteContact(Long id);

    /**
     * 获取联系人详情
     *
     * @param id 联系人 Id
     * @return 联系人
     */
    CrmContactDO getContact(Long id);

    /**
     * 校验联系人
     *
     * @param id 联系人 Id
     */
    void validateContact(Long id);

    /**
     * 获取联系人 Map
     *
     * @param ids 联系人 Ids
     * @return 联系人 Map
     */
    default Map<Long, CrmContactDO> getContactMap(Collection<Long> ids) {
        return convertMap(getContactList(ids), CrmContactDO::getId);
    }

    /**
     * 获取联系人列表
     *
     * @param ids 联系人 Ids
     * @return 联系人列表
     */
    List<CrmContactDO> getContactList(Collection<Long> ids);

    /**
     * 获取联系人列表（校验权限）
     *
     * @param userId 用户 Id
     * @return 联系人列表
     */
    List<CrmContactDO> getContactList(Long userId);

    /**
     * 获取联系人分页列表
     *
     * @param pageVO 联系人分页请求
     * @param userId 用户 Id
     * @return 联系人分页列表
     */
    PageResult<CrmContactDO> getContactPage(@Valid CrmContactPageReqVO pageVO, Long userId);

    /**
     * 通过客户获取联系人分页列表
     *
     * @param pageVO 联系人分页请求
     * @return 联系人分页列表
     */
    PageResult<CrmContactDO> getContactPageByCustomerId(@Valid CrmContactPageReqVO pageVO);

    /**
     * 通过商机获取联系人分页列表
     *
     * @param pageVO 联系人分页请求
     * @return 联系人分页列表
     */
    PageResult<CrmContactDO> getContactPageByBusinessId(@Valid CrmContactPageReqVO pageVO);

    /**
     * 联系人转移
     *
     * @param reqVO  联系人转移请求
     * @param userId 用户 Id
     */
    void transferContact(@Valid CrmContactTransferReqVO reqVO, Long userId);

    /**
     * 获取关联客户的联系人数量
     *
     * @param customerId 客户 Id
     * @return 联系人数量
     */
    Long getContactCountByCustomerId(Long customerId);

    /**
     * 获取联系人列表
     *
     * @param customerId 客户 Id
     * @param userId     负责人 Id
     * @return 联系人列表
     */
    List<CrmContactDO> getContactListByCustomerIdOwnerUserId(Long customerId, Long userId);

    /**
     * 更新指定客户的联系人的负责人
     * 数据权限基于 【客户】
     *
     * @param customerId  客户 Id
     * @param ownerUserId 用户 Id
     */
    void updateOwnerUserIdByCustomerId(Long customerId, Long ownerUserId);

    /**
     * 更新联系人相关跟进信息
     *
     * @param id                 联系人 Id
     * @param contactNextTime    下次联系时间
     * @param contactLastContent 最后联系内容
     */
    void updateContactFollowUp(Long id, LocalDateTime contactNextTime, String contactLastContent);

    /**
     * 更新联系人的下次联系时间
     *
     * @param ids             联系人 Ids
     * @param contactNextTime 下次联系时间
     */
    void updateContactContactNextTime(Collection<Long> ids, LocalDateTime contactNextTime);
}
