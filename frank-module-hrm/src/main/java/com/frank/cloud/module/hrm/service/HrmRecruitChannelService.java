package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmRecruitChannelDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface HrmRecruitChannelService {

    /**
     * 校验招聘渠道是否存在
     *
     * @param id 招聘渠道 Id
     * @return 招聘渠道
     */
    HrmRecruitChannelDO validateRecruitChannelExists(Long id);

    /**
     * 获取招聘渠道 Map
     *
     * @param ids 招聘渠道 Ids
     * @return 招聘渠道 Map
     */
    default Map<Long, HrmRecruitChannelDO> getRecruitChannelMap(Collection<Long> ids) {
        return convertMap(getRecruitChannelList(ids), HrmRecruitChannelDO::getId);
    }

    /**
     * 获取招聘渠道列表
     *
     * @param ids 招聘渠道 Ids
     * @return 招聘渠道列表
     */
    List<HrmRecruitChannelDO> getRecruitChannelList(Collection<Long> ids);

    /**
     * 获取招聘渠道精简列表
     *
     * @return 招聘渠道精简列表
     */
    List<HrmRecruitChannelDO> getRecruitChannelSimpleList();
}
