package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmEmployeeContactDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeContactSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface HrmEmployeeContactService {

    /**
     * 创建员工联系人
     *
     * @param reqVO 创建员工联系人请求
     * @return 员工联系人 Id
     */
    Long createContact(@Valid HrmEmployeeContactSaveReqVO reqVO);

    /**
     * 更新员工联系人
     *
     * @param reqVO 更新员工联系人请求
     */
    void updateContact(@Valid HrmEmployeeContactSaveReqVO reqVO);

    /**
     * 删除员工联系人
     *
     * @param id 联系人 Id
     */
    void deleteContact(Long id);

    /**
     * 校验员工联系人是否存在
     *
     * @param id 联系人 Id
     * @return 联系人
     */
    HrmEmployeeContactDO validateContactExists(Long id);

    /**
     * 获取员工联系人列表
     *
     * @param employeeId 员工 Id
     * @return 联系人列表
     */
    List<HrmEmployeeContactDO> getContactListByEmployeeId(Long employeeId);
}
