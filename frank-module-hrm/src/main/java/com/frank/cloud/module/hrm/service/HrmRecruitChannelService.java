package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmRecruitChannelDO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitChannelDeleteReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitChannelPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitChannelSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitChannelStatusReqVO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface HrmRecruitChannelService {

    /**
     * 创建招聘渠道
     *
     * @param createReqVO 创建招聘渠道请求
     * @return 招聘渠道 Id
     */
    Long createRecruitChannel(HrmRecruitChannelSaveReqVO createReqVO);

    /**
     * 更新招聘渠道
     *
     * @param updateReqVO 更新招聘渠道请求
     */
    void updateRecruitChannel(HrmRecruitChannelSaveReqVO updateReqVO);

    /**
     * 更新招聘渠道状态
     *
     * @param statusReqVO 更新招聘渠道状态请求
     */
    void updateRecruitChannelStatus(HrmRecruitChannelStatusReqVO statusReqVO);

    /**
     * 删除招聘渠道，并迁移关联的员工和候选人
     *
     * @param deleteReqVO 删除招聘渠道请求
     */
    void deleteRecruitChannel(HrmRecruitChannelDeleteReqVO deleteReqVO);

    /**
     * 获取招聘渠道
     *
     * @param id 招聘渠道 Id
     * @return 招聘渠道详情
     */
    HrmRecruitChannelDO getRecruitChannel(Long id);

    /**
     * 获取招聘渠道分页列表
     *
     * @param pageReqVO 招聘渠道分页请求
     * @return 招聘渠道分页列表
     */
    PageResult<HrmRecruitChannelDO> getRecruitChannelPage(HrmRecruitChannelPageReqVO pageReqVO);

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
