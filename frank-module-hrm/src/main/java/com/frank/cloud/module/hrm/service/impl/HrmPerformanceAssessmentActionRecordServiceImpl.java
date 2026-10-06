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

    @Override
    public void createPerformanceAssessmentActionRecord(
            Long employeeId, Long assessmentId, Long stageId,
            HrmPerformanceAssessmentActionTypeEnum actionType,
            List<String> fileUrls, Integer status, Object... contentArgs) {
        assessmentActionRecordMapper.insert(new HrmPerformanceAssessmentActionRecordDO()
                .setAssessmentId(assessmentId).setStageId(stageId)
                .setEmployeeId(employeeId).setType(actionType.getType())
                .setTitle(actionType.getTitle()).setContent(actionType.formatContent(contentArgs))
                .setFileUrls(CollUtil.isEmpty(fileUrls) ? null : fileUrls).setStatus(status));
    }

    @Override
    public List<HrmPerformanceAssessmentActionRecordDO> getPerformanceAssessmentActionRecordList(
            Long assessmentId) {
        return assessmentId == null ? Collections.emptyList()
                : assessmentActionRecordMapper.selectListByAssessmentId(assessmentId);
    }

    @Override
    public void deletePerformanceAssessmentActionRecordList(Collection<Long> assessmentIds) {
        if (CollUtil.isEmpty(assessmentIds)) {
            return;
        }
        assessmentActionRecordMapper.deleteByAssessmentIds(assessmentIds);
    }
}
