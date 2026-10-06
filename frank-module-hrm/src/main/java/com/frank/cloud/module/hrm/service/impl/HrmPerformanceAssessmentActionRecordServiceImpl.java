package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.module.enums.HrmPerformanceAssessmentActionTypeEnum;
import com.frank.cloud.module.hrm.entity.HrmPerformanceAssessmentActionRecordDO;
import com.frank.cloud.module.hrm.mapper.HrmPerformanceAssessmentActionRecordMapper;
import com.frank.cloud.module.hrm.service.HrmPerformanceAssessmentActionRecordService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Service
public class HrmPerformanceAssessmentActionRecordServiceImpl implements HrmPerformanceAssessmentActionRecordService {

    @Resource
    private HrmPerformanceAssessmentActionRecordMapper assessmentActionRecordMapper;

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
    @Override
    public void createPerformanceAssessmentActionRecord(Long employeeId, Long assessmentId, Long stageId, HrmPerformanceAssessmentActionTypeEnum actionType,
                                                        List<String> fileUrls, Integer status, Object... contentArgs) {
        assessmentActionRecordMapper.insert(new HrmPerformanceAssessmentActionRecordDO()
                .setAssessmentId(assessmentId).setStageId(stageId)
                .setEmployeeId(employeeId).setType(actionType.getType())
                .setTitle(actionType.getTitle()).setContent(actionType.formatContent(contentArgs))
                .setFileUrls(CollUtil.isEmpty(fileUrls) ? null : fileUrls).setStatus(status));
    }

    /**
     * 获取员工绩效考核动作记录列表
     *
     * @param assessmentId 员工绩效考核 Id
     * @return 动作记录列表
     */
    @Override
    public List<HrmPerformanceAssessmentActionRecordDO> getPerformanceAssessmentActionRecordList(Long assessmentId) {
        return assessmentId == null ? Collections.emptyList() : assessmentActionRecordMapper.selectListByAssessmentId(assessmentId);
    }

    /**
     * 删除员工绩效考核动作记录
     *
     * @param assessmentIds 员工绩效考核 Ids
     */
    @Override
    public void deletePerformanceAssessmentActionRecordList(Collection<Long> assessmentIds) {
        if (CollUtil.isEmpty(assessmentIds)) {
            return;
        }
        assessmentActionRecordMapper.deleteByAssessmentIds(assessmentIds);
    }
}
