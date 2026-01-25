package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.ContactBusinessDO;
import com.frank.cloud.module.crm.entity.vo.ContactBusiness2ReqVO;
import com.frank.cloud.module.crm.entity.vo.ContactBusinessReqVO;

import javax.validation.Valid;
import java.util.List;

public interface ContactBusinessService {

    /**
     * 创建联系人与商机的关联【通过联系人，关联商机】
     *
     * @param createReqVO 联系人商机创建请求
     */
    void createContactBusinessList(@Valid ContactBusinessReqVO createReqVO);

    /**
     * 通过联系人 Id 获取联系人与商机的关联列表
     *
     * @param contactId 联系人 Id
     * @return 联系人商机关联
     */
    List<ContactBusinessDO> getContactBusinessListByContactId(Long contactId);

    /**
     * 通过联系人 Id 删除联系人与商机的关联
     *
     * @param contactId 联系人 Id
     */
    void deleteContactBusinessByContactId(Long contactId);

    /**
     * 通过商机 Id 获取联系人与商机的关联列表
     *
     * @param businessId 商机 Id
     * @return 联系人商机关联
     */
    List<ContactBusinessDO> getContactBusinessListByBusinessId(Long businessId);

    /**
     * 创建联系人与商机的关联【通过商机，关联联系人】
     *
     * @param createReqVO 创建联系人与商机的关联请求
     */
    void createContactBusinessList2(@Valid ContactBusiness2ReqVO createReqVO);

    /**
     * 删除联系人与联系人的关联
     *
     * @param deleteReqVO 删除联系人与联系人的关联请求
     */
    void deleteContactBusinessList(@Valid ContactBusinessReqVO deleteReqVO);

    /**
     * 删除联系人与商机的关联【通过商机，取关联系人】
     *
     * @param deleteReqVO 删除联系人与联系人的关联请求
     */
    void deleteContactBusinessList2(@Valid ContactBusiness2ReqVO deleteReqVO);
}
