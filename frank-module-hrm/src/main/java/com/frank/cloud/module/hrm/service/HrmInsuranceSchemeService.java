package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmInsuranceSchemeDO;
import com.frank.cloud.module.hrm.entity.HrmInsuranceSchemeProjectDO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceSchemeSaveReqVO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface HrmInsuranceSchemeService {

    /**
     * 创建社保方案
     *
     * @param reqVO 创建社保方案请求
     * @return 社保方案 Id
     */
    Long createScheme(HrmInsuranceSchemeSaveReqVO reqVO);

    /**
     * 更新社保方案
     *
     * @param reqVO 更新社保方案请求
     */
    void updateScheme(HrmInsuranceSchemeSaveReqVO reqVO);

    /**
     * 删除社保方案
     *
     * @param id 社保方案 Id
     */
    void deleteScheme(Long id);

    /**
     * 根据名称获取社保方案
     *
     * @param name 方案名称
     * @return 社保方案
     */
    HrmInsuranceSchemeDO getSchemeByName(String name);

    /**
     * 校验社保方案是否存在
     *
     * @param id 社保方案 Id
     * @return 社保方案
     */
    HrmInsuranceSchemeDO validateSchemeExists(Long id);

    /**
     * 获取社保方案
     *
     * @param id 社保方案 Id
     * @return 社保方案
     */
    HrmInsuranceSchemeDO getScheme(Long id);

    /**
     * 获取社保方案列表
     *
     * @return 社保方案列表
     */
    List<HrmInsuranceSchemeDO> getSchemeList();

    /**
     * 获取指定 Id 的社保方案列表
     *
     * @param ids 社保方案 Ids
     * @return 社保方案列表
     */
    List<HrmInsuranceSchemeDO> getSchemeListByIds(Collection<Long> ids);

    /**
     * 获取指定方案的项目 Map
     *
     * @param schemeIds 社保方案 Ids
     * @return 社保方案 Id 与项目列表的映射
     */
    Map<Long, List<HrmInsuranceSchemeProjectDO>> getSchemeProjectListMap(Collection<Long> schemeIds);

    /**
     * 获取指定地区的社保方案列表
     *
     * @param areaId 地区 Id
     * @return 社保方案列表
     */
    List<HrmInsuranceSchemeDO> getSchemeListByAreaId(Integer areaId);

    /**
     * 获取社保方案项目列表
     *
     * @param schemeId 社保方案 Id
     * @return 社保方案项目列表
     */
    List<HrmInsuranceSchemeProjectDO> getSchemeProjectList(Long schemeId);
}
