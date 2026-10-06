package com.frank.cloud.module.hrm.service;


import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmPerformanceAssessmentDO;
import com.frank.cloud.module.hrm.entity.HrmPerformanceAssessmentStageDO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformanceArchiveEmployeeRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformanceAssessmentRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformanceProcessRecordRespVO;

import java.util.List;

public interface HrmPerformanceAssessmentQueryService {

    /**
     * 获取员工绩效考核响应
     *
     * @param assessment 员工绩效考核
     * @return 员工绩效考核响应
     */
    HrmPerformanceAssessmentRespVO getPerformanceAssessmentRespVO(HrmPerformanceAssessmentDO assessment);

    /**
     * 获取员工绩效考核分页列表
     *
     * @param pageResult 获取员工绩效考核分页请求
     * @return 员工绩效考核分页列表
     */
    PageResult<HrmPerformanceAssessmentRespVO> getPerformanceAssessmentRespVOPage(PageResult<HrmPerformanceAssessmentDO> pageResult);

    /**
     * 获取员工绩效考核响应列表
     *
     * @param assessments 员工绩效考核列表
     * @return 员工绩效考核响应列表
     */
    List<HrmPerformanceAssessmentRespVO> getPerformanceAssessmentRespVOList(List<HrmPerformanceAssessmentDO> assessments);

    /**
     * 获取当前用户可操作的员工绩效考核响应
     *
     * @param assessment 员工绩效考核
     * @param userId     用户 Id
     * @return 员工绩效考核响应
     */
    HrmPerformanceAssessmentRespVO getPerformanceAssessmentProcessRespVO(HrmPerformanceAssessmentDO assessment, Long userId);

    /**
     * 获取当前用户可操作的员工绩效考核响应列表
     *
     * @param assessments 员工绩效考核列表
     * @param userId      用户 Id
     * @return 员工绩效考核响应列表
     */
    List<HrmPerformanceAssessmentRespVO> getPerformanceAssessmentProcessRespVOList(List<HrmPerformanceAssessmentDO> assessments, Long userId);

    /**
     * 获取绩效任务响应
     *
     * @param assessment 员工绩效考核
     * @param stageId    任务阶段 Id
     * @param userId     用户 Id
     * @return 员工绩效考核响应
     */
    HrmPerformanceAssessmentRespVO getPerformanceAssessmentTaskRespVO(HrmPerformanceAssessmentDO assessment, Long stageId, Long userId);

    /**
     * 获取绩效任务响应列表
     *
     * @param assessments 员工绩效考核列表
     * @param stageIds    任务阶段 Ids
     * @param userId      用户 Id
     * @return 员工绩效考核响应列表
     */
    List<HrmPerformanceAssessmentRespVO> getPerformanceAssessmentTaskRespVOList(List<HrmPerformanceAssessmentDO> assessments, List<Long> stageIds, Long userId);

    /**
     * 获取绩效任务分页响应
     *
     * @param pageResult 绩效阶段任务分页
     * @param userId     用户 Id
     * @return 绩效任务分页响应
     */
    PageResult<HrmPerformanceAssessmentRespVO> getPerformanceAssessmentTaskRespVOPage(PageResult<HrmPerformanceAssessmentStageDO> pageResult, Long userId);

    /**
     * 获取绩效流程记录列表
     *
     * @param assessment 员工绩效考核
     * @return 绩效流程记录列表
     */
    List<HrmPerformanceProcessRecordRespVO> getPerformanceAssessmentProcessRecordList(HrmPerformanceAssessmentDO assessment);

    /**
     * 获取员工端可见的绩效流程记录列表
     *
     * @param assessment 员工绩效考核
     * @param userId     用户 Id
     * @return 绩效流程记录列表
     */
    List<HrmPerformanceProcessRecordRespVO> getPerformanceAssessmentProcessRecordList(HrmPerformanceAssessmentDO assessment, Long userId);

    /**
     * 获取员工绩效档案分页列表
     *
     * @param pageResult 员工绩效档案分页请求
     * @return 员工绩效档案分页列表
     */
    PageResult<HrmPerformanceArchiveEmployeeRespVO> getPerformanceArchiveEmployeeRespVOPage(PageResult<HrmEmployeeDO> pageResult);
}
