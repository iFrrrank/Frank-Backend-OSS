package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.vo.ContactBusinessReqVO;

import javax.validation.Valid;

public interface ContactBusinessService {

    /**
     * 创建联系人与商机的关联【通过联系人，关联商机】
     *
     * @param createReqVO 联系人商机创建请求
     */
    void createContactBusinessList(@Valid ContactBusinessReqVO createReqVO);
}
