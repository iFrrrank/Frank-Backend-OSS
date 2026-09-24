package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmInsuranceEmployeeInfoDO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceEmployeeInfoSaveReqVO;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface HrmInsuranceEmployeeInfoService {

    /**
     * 获取员工参保信息
     *
     * @param employeeId 员工 Id
     * @return 员工参保信息
     */
    HrmInsuranceEmployeeInfoDO getInsuranceEmployeeInfoByEmployeeId(Long employeeId);

    /**
     * 更新员工参保方案
     *
     * @param employeeId 员工 Id
     * @param schemeId   参保方案 Id
     */
    void updateEmployeeScheme(Long employeeId, Long schemeId);

    /**
     * 获取全部员工参保信息
     *
     * @return 员工参保信息列表
     */
    List<HrmInsuranceEmployeeInfoDO> getInsuranceEmployeeInfoList();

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

    /**
     * 获取使用指定社保方案的员工数量
     *
     * @param schemeId 社保方案 Id
     * @return 员工数量
     */
    long getInsuranceEmployeeInfoCountBySchemeId(Long schemeId);

    /**
     * 获取各社保方案的使用员工数量
     *
     * @param schemeIds 社保方案 Ids
     * @return 社保方案 Id 与员工数量的映射
     */
    Map<Long, Long> getInsuranceEmployeeInfoCountMapBySchemeIds(Collection<Long> schemeIds);

    /**
     * 将指定社保方案下的员工参保信息迁移到新方案
     *
     * @param schemeId    旧社保方案 Id
     * @param newSchemeId 新社保方案 Id
     */
    void updateInsuranceEmployeeInfoSchemeIdBySchemeId(Long schemeId, Long newSchemeId);

    /**
     * 在员工尚未设置社保起缴月份时进行回填
     *
     * @param employeeId 员工 Id
     * @param startMonth 社保起缴月份
     */
    void updateSocialSecurityStartMonthIfAbsent(Long employeeId, LocalDateTime startMonth);
}
