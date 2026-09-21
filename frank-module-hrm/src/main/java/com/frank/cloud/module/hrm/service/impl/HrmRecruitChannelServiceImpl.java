package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.module.hrm.entity.HrmRecruitChannelDO;
import com.frank.cloud.module.hrm.mapper.HrmRecruitChannelMapper;
import com.frank.cloud.module.hrm.service.HrmRecruitChannelService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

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

    /**
     * 获取招聘渠道列表
     *
     * @param ids 招聘渠道 Ids
     * @return 招聘渠道列表
     */
    @Override
    public List<HrmRecruitChannelDO> getRecruitChannelList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return recruitChannelMapper.selectByIds(ids);
    }

    /**
     * 获取招聘渠道精简列表
     *
     * @return 招聘渠道精简列表
     */
    @Override
    public List<HrmRecruitChannelDO> getRecruitChannelSimpleList() {
        return recruitChannelMapper.selectListByStatus(CommonStatusEnum.ENABLE.getStatus());
    }
}
