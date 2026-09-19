package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmRecruitChannelDO;

public interface HrmRecruitChannelService {

    /**
     * 校验招聘渠道是否存在
     *
     * @param id 招聘渠道 Id
     * @return 招聘渠道
     */
    HrmRecruitChannelDO validateRecruitChannelExists(Long id);
}
