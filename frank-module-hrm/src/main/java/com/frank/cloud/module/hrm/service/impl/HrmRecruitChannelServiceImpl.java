package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.module.hrm.entity.HrmRecruitChannelDO;
import com.frank.cloud.module.hrm.mapper.HrmRecruitChannelMapper;
import com.frank.cloud.module.hrm.service.HrmRecruitChannelService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_CHANNEL_NOT_EXISTS;

@Service
@Validated
public class HrmRecruitChannelServiceImpl implements HrmRecruitChannelService {

    @Resource
    private HrmRecruitChannelMapper recruitChannelMapper;

    /**
     * 校验招聘渠道是否存在
     *
     * @param id 招聘渠道 Id
     * @return 招聘渠道
     */
    @Override
    public HrmRecruitChannelDO validateRecruitChannelExists(Long id) {
        HrmRecruitChannelDO recruitChannel = recruitChannelMapper.selectById(id);
        if (recruitChannel == null) {
            throw exception(RECRUIT_CHANNEL_NOT_EXISTS);
        }
        return recruitChannel;
    }
}
