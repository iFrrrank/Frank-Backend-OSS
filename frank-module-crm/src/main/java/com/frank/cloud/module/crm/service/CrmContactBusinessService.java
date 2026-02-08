package com.frank.cloud.module.crm.service;

import com.frank.cloud.module.crm.entity.CrmContactBusinessDO;
import com.frank.cloud.module.crm.entity.vo.CrmContactBusiness2ReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmContactBusinessReqVO;

import javax.validation.Valid;
import java.util.List;

public interface CrmContactBusinessService {

    /**
     * 创建联系人与商机的关联【通过联系人，关联商机】
     *
     * @param createReqVO 联系人商机创建请求
     */
    void createContactBusinessList(@Valid CrmContactBusinessReqVO createReqVO);

    /**
     * 通过联系人 Id 获取联系人与商机的关联列表
     *
     * @param contactId 联系人 Id
     * @return 联系人商机关联
     */
    List<CrmContactBusinessDO> getContactBusinessListByContactId(Long contactId);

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
    List<CrmContactBusinessDO> getContactBusinessListByBusinessId(Long businessId);

    /**
     * 创建联系人与商机的关联【通过商机，关联联系人】
     *
     * @param createReqVO 创建联系人与商机的关联请求
     */
    void createContactBusinessList2(@Valid CrmContactBusiness2ReqVO createReqVO);

    /**
     * 删除联系人与联系人的关联
     *
     * @param deleteReqVO 删除联系人与联系人的关联请求
     */
    void deleteContactBusinessList(@Valid CrmContactBusinessReqVO deleteReqVO);

    /**
     * 删除联系人与商机的关联【通过商机，取关联系人】
     *
     * @param deleteReqVO 删除联系人与联系人的关联请求
     */
    void deleteContactBusinessList2(@Valid CrmContactBusiness2ReqVO deleteReqVO);
}
