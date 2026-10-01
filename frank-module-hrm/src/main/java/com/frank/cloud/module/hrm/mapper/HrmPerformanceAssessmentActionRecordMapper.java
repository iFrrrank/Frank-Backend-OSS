package com.frank.cloud.module.hrm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.hrm.entity.HrmPerformanceAssessmentActionRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface HrmPerformanceAssessmentActionRecordMapper extends BaseMapperX<HrmPerformanceAssessmentActionRecordDO> {

    default List<HrmPerformanceAssessmentActionRecordDO> selectListByAssessmentId(Long assessmentId) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentActionRecordDO>()
                .eq(HrmPerformanceAssessmentActionRecordDO::getAssessmentId, assessmentId)
                .orderByAsc(HrmPerformanceAssessmentActionRecordDO::getCreateTime)
                .orderByAsc(HrmPerformanceAssessmentActionRecordDO::getId));
    }

    default void deleteByAssessmentIds(Collection<Long> assessmentIds) {
        delete(new LambdaQueryWrapperX<HrmPerformanceAssessmentActionRecordDO>().in(HrmPerformanceAssessmentActionRecordDO::getAssessmentId, assessmentIds));
    }
}
