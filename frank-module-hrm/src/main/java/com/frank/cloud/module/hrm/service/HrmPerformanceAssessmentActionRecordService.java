package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.enums.HrmPerformanceAssessmentActionTypeEnum;
import com.frank.cloud.module.hrm.entity.HrmPerformanceAssessmentActionRecordDO;

import java.util.Collection;
import java.util.List;

public interface HrmPerformanceAssessmentActionRecordService {

    /**
     * 创建员工绩效考核动作记录
     *
     * @param employeeId   操作员工编号；系统自动动作时为空
     * @param assessmentId 员工绩效考核编号
     * @param stageId      员工绩效考核阶段编号
     * @param actionType   动作类型
     * @param fileUrls     附件地址列表
     * @param status       动作完成后的阶段状态
     * @param contentArgs  动作内容参数
     */
    void createPerformanceAssessmentActionRecord(
            Long employeeId, Long assessmentId, Long stageId,
            HrmPerformanceAssessmentActionTypeEnum actionType,
            List<String> fileUrls, Integer status, Object... contentArgs);

    /**
     * 获取员工绩效考核动作记录列表
     *
     * @param assessmentId 员工绩效考核 Id
     * @return 动作记录列表
     */
    List<HrmPerformanceAssessmentActionRecordDO> getPerformanceAssessmentActionRecordList(Long assessmentId);

    /**
     * 删除员工绩效考核动作记录
     *
     * @param assessmentIds 员工绩效考核 Ids
     */
    void deletePerformanceAssessmentActionRecordList(Collection<Long> assessmentIds);
}
