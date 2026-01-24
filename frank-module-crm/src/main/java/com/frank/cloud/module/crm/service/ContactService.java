package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.ContactDO;

public interface ContactService {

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
