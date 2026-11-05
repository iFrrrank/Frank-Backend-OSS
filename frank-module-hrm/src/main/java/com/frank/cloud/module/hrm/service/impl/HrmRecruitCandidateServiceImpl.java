package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.HrmEmployeeEntryStatusEnum;
import com.frank.cloud.module.enums.HrmRecruitCandidateStatusEnum;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmRecruitCandidateDO;
import com.frank.cloud.module.hrm.entity.HrmRecruitChannelDO;
import com.frank.cloud.module.hrm.entity.HrmRecruitPostDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateEntryReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidatePageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateUpdateChannelReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateUpdateEliminateReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateUpdatePostReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateUpdateStatusReqVO;
import com.frank.cloud.module.hrm.mapper.HrmRecruitCandidateMapper;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.frank.cloud.module.hrm.service.HrmRecruitCandidateService;
import com.frank.cloud.module.hrm.service.HrmRecruitChannelService;
import com.frank.cloud.module.hrm.service.HrmRecruitInterviewService;
import com.frank.cloud.module.hrm.service.HrmRecruitPostService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.object.ObjectUtils.equalsAny;
import static com.frank.cloud.framework.common.util.object.ObjectUtils.notEqualsAny;
import static com.frank.cloud.module.constants.ErrorCodeConstants.EMPLOYEE_CANDIDATE_CONVERTED;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_CANDIDATE_CONVERT_STATUS_INVALID;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_CANDIDATE_DELETE_STATUS_INVALID;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_CANDIDATE_ELIMINATE_STATUS_INVALID;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_CANDIDATE_HAS_EMPLOYEE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_CANDIDATE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.RECRUIT_CANDIDATE_STATUS_TRANSITION_INVALID;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_CONVERT_EMPLOYEE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_CONVERT_EMPLOYEE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_ELIMINATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_ELIMINATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_UPDATE_CHANNEL_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_UPDATE_CHANNEL_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_UPDATE_POST_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_UPDATE_POST_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_UPDATE_STATUS_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_UPDATE_STATUS_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_UPDATE_SUCCESS;

@Service
@Validated
public class HrmRecruitCandidateServiceImpl implements HrmRecruitCandidateService {

    @Resource
    private HrmRecruitCandidateMapper recruitCandidateMapper;

    @Resource
    private HrmRecruitPostService recruitPostService;

    @Resource
    private HrmRecruitChannelService recruitChannelService;

    @Resource
    @Lazy
    private HrmRecruitInterviewService recruitInterviewService;

    @Resource
    private HrmEmployeeService employeeService;

    /**
     * 创建招聘候选人
     *
     * @param createReqVO 创建招聘候选人请求
     * @return 招聘候选人 Id
     */
    @Override
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_CREATE_SUB_TYPE, bizNo = "{{#recruitCandidate.id}}", success = HRM_RECRUIT_CANDIDATE_CREATE_SUCCESS)
    public Long createRecruitCandidate(HrmRecruitCandidateSaveReqVO createReqVO) {
        // 1.1 校验招聘职位是否存在
        recruitPostService.validateRecruitPostExists(createReqVO.getPostId());
        // 1.2 校验招聘渠道是否存在
        if (createReqVO.getChannelId() != null) {
            recruitChannelService.validateRecruitChannelExists(createReqVO.getChannelId());
        }

        // 2. 创建候选人，初始状态由后端统一设置
        HrmRecruitCandidateDO recruitCandidate = BeanUtils.toBean(createReqVO, HrmRecruitCandidateDO.class)
                .setStatus(HrmRecruitCandidateStatusEnum.NEW.getStatus()).setStageNumber(0)
                .setStatusUpdateTime(LocalDateTime.now());
        recruitCandidateMapper.insert(recruitCandidate);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
        return recruitCandidate.getId();
    }

    /**
     * 更新招聘候选人
     *
     * @param updateReqVO 更新招聘候选人请求
     */
    @Override
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = HRM_RECRUIT_CANDIDATE_UPDATE_SUCCESS)
    public void updateRecruitCandidate(HrmRecruitCandidateSaveReqVO updateReqVO) {
        // 1.1 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(updateReqVO.getId());
        // 1.2 校验招聘职位是否存在
        recruitPostService.validateRecruitPostExists(updateReqVO.getPostId());
        // 1.3 校验招聘渠道是否存在
        if (updateReqVO.getChannelId() != null) {
            recruitChannelService.validateRecruitChannelExists(updateReqVO.getChannelId());
        }

        // 2. 更新候选人
        recruitCandidateMapper.updateForEdit(BeanUtils.toBean(updateReqVO, HrmRecruitCandidateDO.class));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(recruitCandidate, HrmRecruitCandidateSaveReqVO.class));
    }

    /**
     * 更新招聘候选人状态
     *
     * @param reqVO 更新招聘候选人状态请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_UPDATE_STATUS_SUB_TYPE, bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_CANDIDATE_UPDATE_STATUS_SUCCESS)
    public void updateRecruitCandidateStatus(HrmRecruitCandidateUpdateStatusReqVO reqVO) {
        // 1. 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExistsForUpdate(reqVO.getId());
        if (Objects.equals(recruitCandidate.getStatus(), reqVO.getStatus())) {
            LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
            return;
        }
        if (!isStatusTransitionAllowed(recruitCandidate.getStatus(), reqVO.getStatus())) {
            HrmRecruitCandidateStatusEnum targetStatus = HrmRecruitCandidateStatusEnum.valueOf(reqVO.getStatus());
            throw exception(RECRUIT_CANDIDATE_STATUS_TRANSITION_INVALID, targetStatus == null ? reqVO.getStatus() : targetStatus.getName());
        }

        // 2. 更新候选人状态
        LocalDateTime currentTime = LocalDateTime.now();
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO().setId(recruitCandidate.getId()).setStatus(reqVO.getStatus()).setStatusUpdateTime(currentTime));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
    }

    /**
     * 更新招聘候选人应聘职位
     *
     * @param reqVO 更新招聘候选人应聘职位请求
     */
    @Override
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_UPDATE_POST_SUB_TYPE, bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_CANDIDATE_UPDATE_POST_SUCCESS)
    public void updateRecruitCandidatePost(HrmRecruitCandidateUpdatePostReqVO reqVO) {
        // 1.1 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(reqVO.getId());
        // 1.2 校验招聘职位是否存在
        HrmRecruitPostDO recruitPost = recruitPostService.validateRecruitPostExists(reqVO.getPostId());

        // 2. 更新候选人的招聘职位
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO().setId(reqVO.getId()).setPostId(reqVO.getPostId()));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
        LogRecordContext.putVariable("recruitPost", recruitPost);
    }

    /**
     * 更新招聘候选人渠道
     *
     * @param reqVO 更新招聘候选人渠道请求
     */
    @Override
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_UPDATE_CHANNEL_SUB_TYPE, bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_CANDIDATE_UPDATE_CHANNEL_SUCCESS)
    public void updateRecruitCandidateChannel(HrmRecruitCandidateUpdateChannelReqVO reqVO) {
        // 1.1 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(reqVO.getId());
        // 1.2 校验招聘渠道是否存在
        HrmRecruitChannelDO recruitChannel = recruitChannelService.validateRecruitChannelExists(reqVO.getChannelId());

        // 2. 更新候选人的招聘渠道
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO().setId(reqVO.getId()).setChannelId(reqVO.getChannelId()));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
        LogRecordContext.putVariable("recruitChannel", recruitChannel);
    }

    /**
     * 淘汰招聘候选人
     *
     * @param reqVO 淘汰招聘候选人请求
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_ELIMINATE_SUB_TYPE, bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_CANDIDATE_ELIMINATE_SUCCESS)
    public void eliminateRecruitCandidate(HrmRecruitCandidateUpdateEliminateReqVO reqVO) {
        // 1. 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExistsForUpdate(reqVO.getId());
        if (!HrmRecruitCandidateStatusEnum.ELIMINATE_STATUSES.contains(recruitCandidate.getStatus())) {
            throw exception(RECRUIT_CANDIDATE_ELIMINATE_STATUS_INVALID);
        }

        // 2. 正在面试时同步结束当前面试，避免候选人状态与面试结果矛盾
        if (Objects.equals(recruitCandidate.getStatus(), HrmRecruitCandidateStatusEnum.INTERVIEW.getStatus())) {
            recruitInterviewService.finishCurrentRecruitInterviewForElimination(recruitCandidate.getId(), reqVO.getEliminate());
        }

        // 3.1 查询已生成的员工档案
        HrmEmployeeDO employee = employeeService.getEmployeeByCandidateId(recruitCandidate.getId());
        // 3.2 删除已生成的员工档案
        if (employee != null) {
            employeeService.deleteEmployee(employee.getId());
        }
        // 4. 淘汰候选人
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO()
                .setId(recruitCandidate.getId()).setEliminate(reqVO.getEliminate()).setRemark(reqVO.getRemark())
                .setStatus(HrmRecruitCandidateStatusEnum.ELIMINATED.getStatus())
                .setStatusUpdateTime(LocalDateTime.now()));

        // 5. 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
    }

    /**
     * 将招聘候选人转为员工
     *
     * @param reqVO 候选人入职信息
     * @return 员工 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_CONVERT_EMPLOYEE_SUB_TYPE, bizNo = "{{#reqVO.candidateId}}", success = HRM_RECRUIT_CANDIDATE_CONVERT_EMPLOYEE_SUCCESS)
    public Long convertRecruitCandidateToEmployee(HrmRecruitCandidateEntryReqVO reqVO) {
        // 1.1 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExistsForUpdate(reqVO.getCandidateId());
        if (!HrmRecruitCandidateStatusEnum.CONVERT_EMPLOYEE_STATUSES.contains(recruitCandidate.getStatus())) {
            throw exception(RECRUIT_CANDIDATE_CONVERT_STATUS_INVALID);
        }
        // 1.2 校验候选人是否已转为员工
        if (employeeService.getEmployeeByCandidateId(recruitCandidate.getId()) != null) {
            throw exception(EMPLOYEE_CANDIDATE_CONVERTED);
        }
        // 1.3 校验招聘职位是否存在
        recruitPostService.validateRecruitPostExists(recruitCandidate.getPostId());

        // 2. 创建员工
        HrmEmployeeSaveReqVO employeeReqVO = BeanUtils.toBean(reqVO, HrmEmployeeSaveReqVO.class)
                .setId(null).setCandidateId(recruitCandidate.getId())
                .setChannelId(recruitCandidate.getChannelId());
        Long employeeId = employeeService.createEmployee(employeeReqVO);

        // 3. 更新候选人的入职状态
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO()
                .setId(recruitCandidate.getId())
                .setStatus(HrmEmployeeEntryStatusEnum.ACTIVE.getStatus().equals(employeeReqVO.getEntryStatus())
                        ? HrmRecruitCandidateStatusEnum.JOINED.getStatus() : HrmRecruitCandidateStatusEnum.PENDING_ENTRY.getStatus())
                .setEntryTime(reqVO.getEntryTime()).setStatusUpdateTime(LocalDateTime.now()));

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
        LogRecordContext.putVariable("employeeId", employeeId);
        return employeeId;
    }

    /**
     * 删除招聘候选人
     *
     * @param id 候选人 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = HRM_RECRUIT_CANDIDATE_DELETE_SUCCESS)
    public void deleteRecruitCandidate(Long id) {
        // 1. 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExistsForUpdate(id);
        if (notEqualsAny(recruitCandidate.getStatus(), HrmRecruitCandidateStatusEnum.NEW.getStatus(),
                HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus(),
                HrmRecruitCandidateStatusEnum.INTERVIEW.getStatus(),
                HrmRecruitCandidateStatusEnum.INTERVIEW_PASS.getStatus(),
                HrmRecruitCandidateStatusEnum.ELIMINATED.getStatus())) {
            throw exception(RECRUIT_CANDIDATE_DELETE_STATUS_INVALID);
        }
        if (employeeService.getEmployeeByCandidateId(id) != null) {
            throw exception(RECRUIT_CANDIDATE_HAS_EMPLOYEE);
        }

        // 2.1 删除候选人的面试记录
        recruitInterviewService.deleteRecruitInterviewByCandidateId(id);
        // 2.2 删除候选人
        recruitCandidateMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
    }

    /**
     * 获取招聘候选人
     *
     * @param id 候选人 Id
     * @return 招聘候选人详情
     */
    @Override
    public HrmRecruitCandidateDO getRecruitCandidate(Long id) {
        return recruitCandidateMapper.selectById(id);
    }

    /**
     * 获取招聘候选人分页列表
     *
     * @param pageReqVO 招聘候选人分页请求
     * @return 招聘候选人分页列表
     */
    @Override
    public PageResult<HrmRecruitCandidateDO> getRecruitCandidatePage(HrmRecruitCandidatePageReqVO pageReqVO) {
        return recruitCandidateMapper.selectPage(pageReqVO);
    }

    /**
     * 获取招聘候选人列表
     *
     * @param statuses         候选人状态集合
     * @param statusUpdateTime 状态更新时间上限
     * @return 招聘候选人列表
     */
    @Override
    public List<HrmRecruitCandidateDO> getRecruitCandidateList(Collection<Integer> statuses, LocalDateTime statusUpdateTime) {
        if (CollUtil.isEmpty(statuses)) {
            return Collections.emptyList();
        }
        return recruitCandidateMapper.selectListByStatusesAndStatusUpdateTimeBefore(statuses, statusUpdateTime);
    }

    /**
     * 获取招聘候选人状态统计列表
     *
     * @param pageReqVO 招聘候选人分页请求
     * @return 状态与数量的映射
     */
    @Override
    public Map<Integer, Long> getRecruitCandidateStatusCount(HrmRecruitCandidatePageReqVO pageReqVO) {
        return recruitCandidateMapper.selectCountMapByStatus(pageReqVO);
    }

    /**
     * 校验招聘候选人是否存在
     *
     * @param id 候选人 Id
     * @return 招聘候选人
     */
    @Override
    public HrmRecruitCandidateDO validateRecruitCandidateExists(Long id) {
        HrmRecruitCandidateDO recruitCandidate = recruitCandidateMapper.selectById(id);
        if (recruitCandidate == null) {
            throw exception(RECRUIT_CANDIDATE_NOT_EXISTS);
        }
        return recruitCandidate;
    }

    /**
     * 确认招聘候选人入职
     *
     * @param id        候选人 Id
     * @param entryTime 实际入职时间
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void confirmRecruitCandidateEntry(Long id, LocalDateTime entryTime) {
        // 1. 校验候选人处于待入职状态
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExistsForUpdate(id);
        if (ObjUtil.notEqual(recruitCandidate.getStatus(), HrmRecruitCandidateStatusEnum.PENDING_ENTRY.getStatus())) {
            throw exception(RECRUIT_CANDIDATE_STATUS_TRANSITION_INVALID, HrmRecruitCandidateStatusEnum.JOINED.getName());
        }

        // 2. 确认候选人已入职
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO().setId(id)
                .setStatus(HrmRecruitCandidateStatusEnum.JOINED.getStatus()).setEntryTime(entryTime)
                .setStatusUpdateTime(LocalDateTime.now()));
    }

    /**
     * 锁定并校验招聘候选人是否存在
     *
     * @param id 候选人 Id
     * @return 候选人
     */
    @Override
    public HrmRecruitCandidateDO validateRecruitCandidateExistsForUpdate(Long id) {
        HrmRecruitCandidateDO recruitCandidate = recruitCandidateMapper.selectByIdForUpdate(id);
        if (recruitCandidate == null) {
            throw exception(RECRUIT_CANDIDATE_NOT_EXISTS);
        }
        return recruitCandidate;
    }

    /**
     * 将指定招聘渠道的候选人迁移到新渠道
     *
     * @param channelId    原招聘渠道编号
     * @param newChannelId 新招聘渠道编号
     */
    @Override
    public void updateRecruitCandidateChannelByChannelId(Long channelId, Long newChannelId) {
        recruitCandidateMapper.updateChannelIdByChannelId(channelId, newChannelId);
    }

    /**
     * 更新招聘候选人的面试状态和轮次
     *
     * @param id          候选人 Id
     * @param stageNumber 面试轮次
     */
    @Override
    public void updateRecruitCandidateInterview(Long id, Integer stageNumber) {
        // 1. 校验候选人是否存在
        validateRecruitCandidateExists(id);

        // 2. 更新候选人的面试状态和轮次
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO()
                .setId(id).setStatus(HrmRecruitCandidateStatusEnum.INTERVIEW.getStatus())
                .setStageNumber(stageNumber).setStatusUpdateTime(LocalDateTime.now()));
    }

    /**
     * 根据面试结果更新招聘候选人状态
     *
     * @param id     候选人 Id
     * @param status 候选人状态
     */
    @Override
    public void updateRecruitCandidateStatusByInterviewResult(Long id, Integer status) {
        // 1. 校验候选人是否存在
        validateRecruitCandidateExists(id);

        // 2. 更新候选人状态
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO().setId(id).setStatus(status).setStatusUpdateTime(LocalDateTime.now()));
    }

    /**
     * 修复删除面试后的候选人状态和轮次
     *
     * @param id          候选人 Id
     * @param status      候选人状态
     * @param stageNumber 面试轮次
     */
    @Override
    public void updateRecruitCandidateInterviewState(Long id, Integer status, Integer stageNumber) {
        validateRecruitCandidateExists(id);
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO().setId(id).setStatus(status).setStageNumber(stageNumber).setStatusUpdateTime(LocalDateTime.now()));
    }

    /**
     * 获取招聘职位的已入职候选人数
     *
     * @param postIds 招聘职位编号集合
     * @return 招聘职位编号与已入职候选人数的映射
     */
    @Override
    public Map<Long, Long> getJoinedCandidateCountMap(Collection<Long> postIds) {
        if (CollUtil.isEmpty(postIds)) {
            return Collections.emptyMap();
        }
        return recruitCandidateMapper.selectCountMapByPostIdsAndStatus(postIds, HrmRecruitCandidateStatusEnum.JOINED.getStatus());
    }

    /**
     * 判断候选人是否允许从来源状态直接流转到目标状态
     * 面试中、待入职和已入职等聚合动作必须走专用业务接口，不允许由通用状态接口跳转。
     *
     * @param sourceStatus 来源状态
     * @param targetStatus 目标状态
     * @return 是否允许流转
     */
    private boolean isStatusTransitionAllowed(Integer sourceStatus, Integer targetStatus) {
        // 新候选人允许通过初选，或不安排面试直接标记为面试通过
        if (Objects.equals(sourceStatus, HrmRecruitCandidateStatusEnum.NEW.getStatus())) {
            return equalsAny(targetStatus, HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus(), HrmRecruitCandidateStatusEnum.INTERVIEW_PASS.getStatus());
        }
        // 初选通过允许退回新候选人，或不安排面试直接标记为面试通过
        if (Objects.equals(sourceStatus, HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus())) {
            return equalsAny(targetStatus, HrmRecruitCandidateStatusEnum.NEW.getStatus(), HrmRecruitCandidateStatusEnum.INTERVIEW_PASS.getStatus());
        }
        // 面试通过允许发送 Offer，或退回到前置筛选状态
        if (Objects.equals(sourceStatus, HrmRecruitCandidateStatusEnum.INTERVIEW_PASS.getStatus())) {
            return equalsAny(targetStatus, HrmRecruitCandidateStatusEnum.OFFER_SENT.getStatus(),
                    HrmRecruitCandidateStatusEnum.NEW.getStatus(), HrmRecruitCandidateStatusEnum.PRIMARY_PASS.getStatus());
        }
        // 已淘汰候选人只允许恢复为新候选人
        return Objects.equals(sourceStatus, HrmRecruitCandidateStatusEnum.ELIMINATED.getStatus()) && Objects.equals(targetStatus, HrmRecruitCandidateStatusEnum.NEW.getStatus());
    }
}
