package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmPerformancePlanDO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformanceAssessmentBatchReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformancePlanPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformancePlanSaveReqVO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface HrmPerformancePlanService {

    /**
     * 创建绩效计划
     *
     * @param reqVO 创建绩效计划请求
     * @return 绩效计划 Id
     */
    Long createPerformancePlan(@Valid HrmPerformancePlanSaveReqVO reqVO);

    /**
     * 更新绩效计划
     *
     * @param reqVO 更新绩效计划请求
     */
    void updatePerformancePlan(@Valid HrmPerformancePlanSaveReqVO reqVO);

    /**
     * 删除绩效计划
     *
     * @param id 绩效计划 Id
     */
    void deletePerformancePlan(Long id);

    /**
     * 获取绩效计划
     *
     * @param id 绩效计划 Id
     * @return 绩效计划
     */
    HrmPerformancePlanDO getPerformancePlan(Long id);

    /**
     * 获取绩效计划分页列表
     *
     * @param reqVO 绩效计划分页请求
     * @return 绩效计划分页列表
     */
    PageResult<HrmPerformancePlanDO> getPerformancePlanPage(HrmPerformancePlanPageReqVO reqVO);

    /**
     * 获取绩效计划列表
     *
     * @param ids 绩效计划 Ids
     * @return 绩效计划列表
     */
    List<HrmPerformancePlanDO> getPerformancePlanList(Collection<Long> ids);

    /**
     * 获取绩效计划 Map
     *
     * @param ids 计划编号集合
     * @return 绩效计划 Map
     */
    default Map<Long, HrmPerformancePlanDO> getPerformancePlanMap(Collection<Long> ids) {
        return convertMap(getPerformancePlanList(ids), HrmPerformancePlanDO::getId);
    }

    /**
     * 添加参评员工
     *
     * @param reqVO 批量操作参数
     */
    void addPerformancePlanEmployees(HrmPerformanceAssessmentBatchReqVO reqVO);

    /**
     * 删除参评员工
     *
     * @param reqVO 批量操作参数
     */
    void removePerformancePlanEmployees(HrmPerformanceAssessmentBatchReqVO reqVO);

    /**
     * 启动绩效计划
     *
     * @param id 绩效计划 Id
     */
    void startPerformancePlan(Long id);

    /**
     * 开启绩效评分
     *
     * @param id 绩效计划 Id
     */
    void openPerformancePlanScoring(Long id);

    /**
     * 发起绩效面谈
     *
     * @param id 绩效计划 Id
     */
    void startPerformancePlanInterview(Long id);

    /**
     * 归档绩效计划
     *
     * @param id 绩效计划 Id
     */
    void archivePerformancePlan(Long id);

    /**
     * 终止绩效计划
     *
     * @param userId 后台用户 Id
     * @param id     绩效计划 Id
     */
    void terminatePerformancePlan(Long userId, Long id);

    /**
     * 获取绩效计划状态统计
     *
     * @param reqVO 绩效计划分页请求
     * @return 状态数量 Map
     */
    Map<Integer, Long> getPerformancePlanStatusCount(HrmPerformancePlanPageReqVO reqVO);

    /**
     * 获取使用指定考核模板的绩效计划数量
     *
     * @param assessmentTemplateId 考核模板 Id
     * @return 绩效计划数量
     */
    long getPerformancePlanCountByAssessmentTemplateId(Long assessmentTemplateId);

    /**
     * 获取使用指定结果模板的绩效计划数量
     *
     * @param resultTemplateId 结果模板 Id
     * @return 绩效计划数量
     */
    long getPerformancePlanCountByResultTemplateId(Long resultTemplateId);

    /**
     * 获取指定计薪月份的绩效计划列表
     *
     * @param paidForMonth 计薪月份
     * @return 绩效计划列表
     */
    List<HrmPerformancePlanDO> getPerformancePlanListByPaidForMonth(String paidForMonth);

    /**
     * 校验绩效计划是否存在
     *
     * @param id 绩效计划 Id
     * @return 绩效计划
     */
    HrmPerformancePlanDO validatePerformancePlanExists(Long id);

    /**
     * 更新绩效计划阶段和可执行操作
     *
     * @param id            绩效计划 Id
     * @param stageType     阶段类型
     * @param operationType 可执行操作
     */
    void updatePerformancePlanStageTypeAndOperationType(Long id, Integer stageType, Integer operationType);

}
