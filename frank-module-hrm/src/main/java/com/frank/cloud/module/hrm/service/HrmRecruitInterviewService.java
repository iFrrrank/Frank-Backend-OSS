package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmRecruitInterviewDO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitInterviewResultReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitInterviewSaveReqVO;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface HrmRecruitInterviewService {

    /**
     * 创建招聘面试
     *
     * @param createReqVO 创建招聘面试请求
     * @return 招聘面试 Id
     */
    Long createRecruitInterview(HrmRecruitInterviewSaveReqVO createReqVO);

    /**
     * 更新招聘面试
     *
     * @param updateReqVO 更新招聘面试请求
     */
    void updateRecruitInterview(HrmRecruitInterviewSaveReqVO updateReqVO);

    /**
     * 更新招聘面试结果
     *
     * @param reqVO 更新招聘面试结果请求
     */
    void updateRecruitInterviewResult(HrmRecruitInterviewResultReqVO reqVO);

    /**
     * 删除招聘面试
     *
     * @param id 面试 Id
     */
    void deleteRecruitInterview(Long id);

    /**
     * 获取招聘面试
     *
     * @param id 面试 Id
     * @return 招聘面试详情
     */
    HrmRecruitInterviewDO getRecruitInterview(Long id);

    /**
     * 获取候选人的招聘面试列表
     *
     * @param candidateId 候选人 Id
     * @return 候选人的招聘面试列表
     */
    List<HrmRecruitInterviewDO> getRecruitInterviewListByCandidateId(Long candidateId);

    /**
     * 获取候选人的最新面试 Map
     *
     * @param candidateIds 候选人编号集合
     * @return 候选人编号与最新面试的映射
     */
    default Map<Long, HrmRecruitInterviewDO> getLatestRecruitInterviewMapByCandidateIds(Collection<Long> candidateIds) {
        return convertMap(getRecruitInterviewListByCandidateIds(candidateIds), HrmRecruitInterviewDO::getCandidateId);
    }

    /**
     * 获取候选人的招聘面试列表
     *
     * @param candidateIds 候选人编号集合
     * @return 招聘面试列表
     */
    List<HrmRecruitInterviewDO> getRecruitInterviewListByCandidateIds(Collection<Long> candidateIds);

    /**
     * 获取指定面试时间范围内的招聘面试列表
     *
     * @param interviewTimes 面试时间双闭区间
     * @return 招聘面试列表
     */
    List<HrmRecruitInterviewDO> getRecruitInterviewListByInterviewTimeBetween(LocalDateTime[] interviewTimes);

    /**
     * 删除候选人的面试记录
     *
     * @param candidateId 候选人 Id
     */
    void deleteRecruitInterviewByCandidateId(Long candidateId);

    /**
     * 淘汰候选人时结束当前面试
     *
     * @param candidateId     候选人 Id
     * @param eliminateReason 淘汰原因
     */
    void finishCurrentRecruitInterviewForElimination(Long candidateId, String eliminateReason);
}
