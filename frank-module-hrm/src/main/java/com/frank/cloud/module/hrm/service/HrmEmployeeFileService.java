package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmEmployeeFileDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeFileSaveReqVO;

import java.util.List;

public interface HrmEmployeeFileService {

    /**
     * 保存员工材料附件
     *
     * @param reqVO 保存员工材料附件请求
     */
    void saveEmployeeFiles(HrmEmployeeFileSaveReqVO reqVO);

    /**
     * 获取员工材料附件列表
     *
     * @param employeeId 员工 Id
     * @return 员工材料附件列表
     */
    List<HrmEmployeeFileDO> getEmployeeFileList(Long employeeId);
}
