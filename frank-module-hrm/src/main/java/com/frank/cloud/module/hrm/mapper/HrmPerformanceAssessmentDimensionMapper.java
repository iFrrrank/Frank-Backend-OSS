package com.frank.cloud.module.hrm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.hrm.entity.HrmPerformanceAssessmentDimensionDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface HrmPerformanceAssessmentDimensionMapper extends BaseMapperX<HrmPerformanceAssessmentDimensionDO> {

    default List<HrmPerformanceAssessmentDimensionDO> selectListByAssessmentId(Long assessmentId) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentDimensionDO>()
                .eq(HrmPerformanceAssessmentDimensionDO::getAssessmentId, assessmentId)
                .orderByAsc(HrmPerformanceAssessmentDimensionDO::getSort)
                .orderByAsc(HrmPerformanceAssessmentDimensionDO::getId));
    }

    default List<HrmPerformanceAssessmentDimensionDO> selectListByAssessmentIds(Collection<Long> assessmentIds) {
        return selectList(new LambdaQueryWrapperX<HrmPerformanceAssessmentDimensionDO>()
                .in(HrmPerformanceAssessmentDimensionDO::getAssessmentId, assessmentIds)
                .orderByAsc(HrmPerformanceAssessmentDimensionDO::getAssessmentId)
                .orderByAsc(HrmPerformanceAssessmentDimensionDO::getSort)
                .orderByAsc(HrmPerformanceAssessmentDimensionDO::getId));
    }

    default void deleteByAssessmentId(Long assessmentId) {
        delete(HrmPerformanceAssessmentDimensionDO::getAssessmentId, assessmentId);
    }

    default void deleteByAssessmentIds(Collection<Long> assessmentIds) {
        delete(new LambdaQueryWrapperX<HrmPerformanceAssessmentDimensionDO>()
                .in(HrmPerformanceAssessmentDimensionDO::getAssessmentId, assessmentIds));
    }
}
