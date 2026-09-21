package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmEmployeeContractDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeContractSaveReqVO;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;

public interface HrmEmployeeContractService {

    /**
     * 创建员工合同
     *
     * @param reqVO 创建员工合同请求
     * @return 员工合同 Id
     */
    Long createContract(@Valid HrmEmployeeContractSaveReqVO reqVO);

    /**
     * 更新员工合同
     *
     * @param reqVO 更新员工合同请求
     */
    void updateContract(@Valid HrmEmployeeContractSaveReqVO reqVO);

    /**
     * 删除员工合同
     *
     * @param id 员工合同 Id
     */
    void deleteContract(Long id);

    /**
     * 校验员工合同是否存在
     *
     * @param id 合同 Id
     * @return 员工合同
     */
    HrmEmployeeContractDO validateContractExists(Long id);

    /**
     * 获取员工合同列表
     *
     * @param employeeId 员工 Id
     * @return 员工合同列表
     */
    List<HrmEmployeeContractDO> getContractListByEmployeeId(Long employeeId);

    /**
     * 获取指定月份到期合同的员工数量
     *
     * @param endTimes 合同结束时间范围
     * @return 员工数量
     */
    Long getExpireEmployeeCountInMonth(LocalDateTime[] endTimes);
}
