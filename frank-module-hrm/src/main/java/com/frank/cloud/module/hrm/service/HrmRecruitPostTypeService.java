package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmRecruitPostTypeDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface HrmRecruitPostTypeService {

    /**
     * 获取指定编号的招聘职位类型 Map
     *
     * @param ids 招聘职位类型编号集合
     * @return 招聘职位类型 Map
     */
    default Map<Long, HrmRecruitPostTypeDO> getRecruitPostTypeMap(Collection<Long> ids) {
        return convertMap(getRecruitPostTypeListByIds(ids), HrmRecruitPostTypeDO::getId);
    }

    /**
     * 获取指定编号的招聘职位类型列表
     *
     * @param ids 招聘职位类型编号集合
     * @return 招聘职位类型列表
     */
    List<HrmRecruitPostTypeDO> getRecruitPostTypeListByIds(Collection<Long> ids);

    /**
     * 校验招聘职位类型是否存在
     *
     * @param id 招聘职位类型 Id
     */
    void validateRecruitPostTypeExists(Long id);

    /**
     * 获取招聘职位类型列表
     *
     * @param status 招聘职位状态
     * @return 招聘职位类型列表
     */
    List<HrmRecruitPostTypeDO> getRecruitPostTypeList(Integer status);
}
