package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmInsuranceEmployeeInfoDO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceEmployeeInfoSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface HrmInsuranceEmployeeInfoService {

    /**
     * 获取员工参保信息 Map
     *
     * @param employeeIds 员工 Ids
     * @return 员工 Id 与参保信息的映射
     */
    default Map<Long, HrmInsuranceEmployeeInfoDO> getInsuranceEmployeeInfoMap(Collection<Long> employeeIds) {
        return convertMap(getInsuranceEmployeeInfoList(employeeIds), HrmInsuranceEmployeeInfoDO::getEmployeeId);
    }

    /**
     * 获取员工参保信息列表
     *
     * @param employeeIds 员工 Ids
     * @return 员工参保信息列表
     */
    List<HrmInsuranceEmployeeInfoDO> getInsuranceEmployeeInfoList(Collection<Long> employeeIds);

    /**
     * 保存员工参保信息
     *
     * @param reqVO 员工参保信息
     * @return 员工参保信息 Id
     */
    Long saveInsuranceEmployeeInfo(@Valid HrmInsuranceEmployeeInfoSaveReqVO reqVO);

    /**
     * 校验员工参保信息是否存在
     *
     * @param id 员工参保信息 Id
     * @return 员工参保信息
     */
    HrmInsuranceEmployeeInfoDO validateInsuranceEmployeeInfoExists(Long id);
}
