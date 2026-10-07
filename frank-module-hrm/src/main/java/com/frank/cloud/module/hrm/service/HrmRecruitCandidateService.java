package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmRecruitCandidateDO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateEntryReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidatePageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateUpdateChannelReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateUpdateEliminateReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateUpdatePostReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateUpdateStatusReqVO;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface HrmRecruitCandidateService {

    /**
     * 创建招聘候选人
     *
     * @param createReqVO 创建招聘候选人请求
     * @return 招聘候选人 Id
     */
    Long createRecruitCandidate(HrmRecruitCandidateSaveReqVO createReqVO);

    /**
     * 更新招聘候选人
     *
     * @param updateReqVO 更新招聘候选人请求
     */
    void updateRecruitCandidate(HrmRecruitCandidateSaveReqVO updateReqVO);

    /**
     * 更新招聘候选人状态
     *
     * @param reqVO 更新招聘候选人状态请求
     */
    void updateRecruitCandidateStatus(HrmRecruitCandidateUpdateStatusReqVO reqVO);

    /**
     * 更新招聘候选人应聘职位
     *
     * @param reqVO 更新招聘候选人应聘职位请求
     */
    void updateRecruitCandidatePost(HrmRecruitCandidateUpdatePostReqVO reqVO);

    /**
     * 更新招聘候选人渠道
     *
     * @param reqVO 更新招聘候选人渠道请求
     */
    void updateRecruitCandidateChannel(HrmRecruitCandidateUpdateChannelReqVO reqVO);

    /**
     * 淘汰招聘候选人
     *
     * @param reqVO 淘汰招聘候选人请求
     */
    void eliminateRecruitCandidate(HrmRecruitCandidateUpdateEliminateReqVO reqVO);

    /**
     * 将招聘候选人转为员工
     *
     * @param reqVO 候选人入职信息
     * @return 员工 Id
     */
    Long convertRecruitCandidateToEmployee(HrmRecruitCandidateEntryReqVO reqVO);

    /**
     * 删除招聘候选人
     *
     * @param id 候选人 Id
     */
    void deleteRecruitCandidate(Long id);

    /**
     * 获取招聘候选人
     *
     * @param id 候选人 Id
     * @return 招聘候选人详情
     */
    HrmRecruitCandidateDO getRecruitCandidate(Long id);

    /**
     * 获取招聘候选人分页列表
     *
     * @param pageReqVO 招聘候选人分页请求
     * @return 招聘候选人分页列表
     */
    PageResult<HrmRecruitCandidateDO> getRecruitCandidatePage(HrmRecruitCandidatePageReqVO pageReqVO);

    /**
     * 获取招聘候选人列表
     *
     * @param statuses         候选人状态集合
     * @param statusUpdateTime 状态更新时间上限
     * @return 招聘候选人列表
     */
    List<HrmRecruitCandidateDO> getRecruitCandidateList(Collection<Integer> statuses, LocalDateTime statusUpdateTime);

    /**
     * 获取招聘候选人状态统计列表
     *
     * @param pageReqVO 招聘候选人分页请求
     * @return 状态与数量的映射
     */
    Map<Integer, Long> getRecruitCandidateStatusCount(HrmRecruitCandidatePageReqVO pageReqVO);

    /**
     * 校验招聘候选人是否存在
     *
     * @param id 候选人 Id
     * @return 招聘候选人
     */
    HrmRecruitCandidateDO validateRecruitCandidateExists(Long id);

    /**
     * 确认招聘候选人入职
     *
     * @param id        候选人 Id
     * @param entryTime 实际入职时间
     */
    void confirmRecruitCandidateEntry(Long id, LocalDateTime entryTime);

    /**
     * 锁定并校验招聘候选人是否存在
     *
     * @param id 候选人 Id
     * @return 候选人
     */
    HrmRecruitCandidateDO validateRecruitCandidateExistsForUpdate(Long id);

    /**
     * 将指定招聘渠道的候选人迁移到新渠道
     *
     * @param channelId    原招聘渠道编号
     * @param newChannelId 新招聘渠道编号
     */
    void updateRecruitCandidateChannelByChannelId(Long channelId, Long newChannelId);

    /**
     * 更新招聘候选人的面试状态和轮次
     *
     * @param id          候选人 Id
     * @param stageNumber 面试轮次
     */
    void updateRecruitCandidateInterview(Long id, Integer stageNumber);

    /**
     * 根据面试结果更新招聘候选人状态
     *
     * @param id     候选人 Id
     * @param status 候选人状态
     */
    void updateRecruitCandidateStatusByInterviewResult(Long id, Integer status);

    /**
     * 修复删除面试后的候选人状态和轮次
     *
     * @param id          候选人 Id
     * @param status      候选人状态
     * @param stageNumber 面试轮次
     */
    void updateRecruitCandidateInterviewState(Long id, Integer status, Integer stageNumber);

    /**
     * 获取招聘职位的已入职候选人数
     *
     * @param postIds 招聘职位编号集合
     * @return 招聘职位编号与已入职候选人数的映射
     */
    Map<Long, Long> getJoinedCandidateCountMap(Collection<Long> postIds);
}
