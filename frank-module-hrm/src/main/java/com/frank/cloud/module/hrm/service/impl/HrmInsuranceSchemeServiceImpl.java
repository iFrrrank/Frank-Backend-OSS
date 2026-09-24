package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.ip.enums.AreaTypeEnum;
import com.frank.cloud.framework.ip.utils.AreaUtils;
import com.frank.cloud.module.hrm.entity.HrmInsuranceSchemeDO;
import com.frank.cloud.module.hrm.entity.HrmInsuranceSchemeProjectDO;
import com.frank.cloud.module.hrm.mapper.HrmInsuranceSchemeMapper;
import com.frank.cloud.module.hrm.mapper.HrmInsuranceSchemeProjectMapper;
import com.frank.cloud.module.hrm.service.HrmInsuranceSchemeService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMultiMap;
import static com.frank.cloud.module.constants.ErrorCodeConstants.INSURANCE_SCHEME_NOT_EXISTS;

@Service
@Validated
public class HrmInsuranceSchemeServiceImpl implements HrmInsuranceSchemeService {

    @Resource
    private HrmInsuranceSchemeMapper insuranceSchemeMapper;

    @Resource
    private HrmInsuranceSchemeProjectMapper insuranceSchemeProjectMapper;

    /**
     * 根据名称获取社保方案
     *
     * @param name 方案名称
     * @return 社保方案
     */
    @Override
    public HrmInsuranceSchemeDO getSchemeByName(String name) {
        return insuranceSchemeMapper.selectByName(name);
    }

    /**
     * 校验社保方案是否存在
     *
     * @param id 社保方案 Id
     * @return 社保方案
     */
    @Override
    public HrmInsuranceSchemeDO validateSchemeExists(Long id) {
        HrmInsuranceSchemeDO scheme = insuranceSchemeMapper.selectById(id);
        if (scheme == null) {
            throw exception(INSURANCE_SCHEME_NOT_EXISTS);
        }
        return scheme;
    }

    /**
     * 获取社保方案
     *
     * @param id 社保方案 Id
     * @return 社保方案
     */
    @Override
    public HrmInsuranceSchemeDO getScheme(Long id) {
        return insuranceSchemeMapper.selectById(id);
    }

    /**
     * 获取指定 Id 的社保方案列表
     *
     * @param ids 社保方案 Ids
     * @return 社保方案列表
     */
    @Override
    public List<HrmInsuranceSchemeDO> getSchemeListByIds(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return insuranceSchemeMapper.selectByIds(ids);
    }

    /**
     * 获取指定方案的项目 Map
     *
     * @param schemeIds 社保方案 Ids
     * @return 社保方案 Id 与项目列表的映射
     */
    @Override
    public Map<Long, List<HrmInsuranceSchemeProjectDO>> getSchemeProjectListMap(Collection<Long> schemeIds) {
        if (CollUtil.isEmpty(schemeIds)) {
            return Collections.emptyMap();
        }
        return convertMultiMap(insuranceSchemeProjectMapper.selectListBySchemeIds(schemeIds), HrmInsuranceSchemeProjectDO::getSchemeId);
    }

    /**
     * 获取指定地区的社保方案列表
     *
     * @param areaId 地区 Id
     * @return 社保方案列表
     */
    @Override
    public List<HrmInsuranceSchemeDO> getSchemeListByAreaId(Integer areaId) {
        Integer cityAreaId = AreaUtils.getParentIdByType(areaId, AreaTypeEnum.CITY);
        return cityAreaId == null ? Collections.emptyList()
                : insuranceSchemeMapper.selectListByAreaId(cityAreaId);
    }

    /**
     * 获取社保方案项目列表
     *
     * @param schemeId 社保方案 Id
     * @return 社保方案项目列表
     */
    @Override
    public List<HrmInsuranceSchemeProjectDO> getSchemeProjectList(Long schemeId) {
        return insuranceSchemeProjectMapper.selectListBySchemeId(schemeId);
    }
}
