package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.ContactDO;
import com.frank.cloud.module.crm.entity.vo.ContactSaveReqVO;

import javax.validation.Valid;

public interface ContactService {

    /**
     * 创建联系人
     *
     * @param createReqVO 创建联系人请求
     * @param userId      用户 Id
     * @return 联系人 Id
     */
    Long createContact(@Valid ContactSaveReqVO createReqVO, Long userId);

    /**
     * 更新联系人
     *
     * @param updateReqVO 更新联系人请求
     */
    void updateContact(@Valid ContactSaveReqVO updateReqVO);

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
    ContactDO getContact(Long id);

    /**
     * 校验联系人
     *
     * @param id 联系人 Id
     */
    void validateContact(Long id);
}
