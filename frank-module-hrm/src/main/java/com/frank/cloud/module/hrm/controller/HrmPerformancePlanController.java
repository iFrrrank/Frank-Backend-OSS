package com.frank.cloud.module.hrm.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.enums.HrmPerformanceAssessmentProcessStatusEnum;
import com.frank.cloud.module.enums.HrmPerformancePlanScopeTypeEnum;
import com.frank.cloud.module.enums.HrmPerformanceStageTypeEnum;
import com.frank.cloud.module.hrm.entity.HrmPerformanceAssessmentDO;
import com.frank.cloud.module.hrm.entity.HrmPerformanceAssessmentStageDO;
import com.frank.cloud.module.hrm.entity.HrmPerformancePlanDO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformancePlanPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformancePlanRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformancePlanResultLevelCountRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformancePlanSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformancePlanStageCountRespVO;
import com.frank.cloud.module.hrm.service.HrmPerformanceAssessmentService;
import com.frank.cloud.module.hrm.service.HrmPerformancePlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertListByFlatMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMultiMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.filterList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getFirst;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getSumValue;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.sum;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;


@Tag(name = "管理后台 - HRM 绩效计划")
@RestController
@RequestMapping("/hrm/performance/plan")
@Validated
public class HrmPerformancePlanController {

    @Resource
    private HrmPerformancePlanService performancePlanService;

    @Resource
    private HrmPerformanceAssessmentService performanceAssessmentService;

    /**
     * 创建绩效计划
     *
     * @param reqVO 创建绩效计划请求
     * @return 绩效计划 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建绩效计划")
    @PreAuthorize("@ss.hasPermission('hrm:performance:plan:create')")
    public CommonResult<Long> createPerformancePlan(@Valid @RequestBody HrmPerformancePlanSaveReqVO reqVO) {
        return success(performancePlanService.createPerformancePlan(reqVO));
    }

    /**
     * 更新绩效计划
     *
     * @param reqVO 更新绩效计划请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新绩效计划")
    @PreAuthorize("@ss.hasPermission('hrm:performance:plan:update')")
    public CommonResult<Boolean> updatePerformancePlan(@Valid @RequestBody HrmPerformancePlanSaveReqVO reqVO) {
        performancePlanService.updatePerformancePlan(reqVO);
        return success(true);
    }

    /**
     * 删除绩效计划
     *
     * @param id 绩效计划 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除绩效计划")
    @Parameter(name = "id", description = "绩效计划 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance:plan:delete')")
    public CommonResult<Boolean> deletePerformancePlan(@RequestParam("id") Long id) {
        performancePlanService.deletePerformancePlan(id);
        return success(true);
    }

    /**
     * 获取绩效计划
     *
     * @param id 绩效计划 Id
     * @return 绩效计划
     */
    @GetMapping("/get")
    @Operation(summary = "获取绩效计划")
    @Parameter(name = "id", description = "绩效计划 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance:plan:query')")
    public CommonResult<HrmPerformancePlanRespVO> getPerformancePlan(@RequestParam("id") Long id) {
        return success(buildPlanRespVO(performancePlanService.getPerformancePlan(id)));
    }

    /**
     * 获取绩效计划分页列表
     *
     * @param reqVO 绩效计划分页请求
     * @return 绩效计划分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取绩效计划分页列表")
    @PreAuthorize("@ss.hasPermission('hrm:performance:plan:query')")
    public CommonResult<PageResult<HrmPerformancePlanRespVO>> getPerformancePlanPage(@Validated HrmPerformancePlanPageReqVO reqVO) {
        PageResult<HrmPerformancePlanDO> pageResult = performancePlanService.getPerformancePlanPage(reqVO);
        return success(new PageResult<>(buildPlanRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 启动绩效计划
     *
     * @param id 绩效计划 Id
     * @return 启动是否成功
     */
    @PostMapping("/start")
    @Operation(summary = "启动绩效计划")
    @Parameter(name = "id", description = "绩效计划 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance:plan:update')")
    public CommonResult<Boolean> startPerformancePlan(@RequestParam("id") Long id) {
        performancePlanService.startPerformancePlan(id);
        return success(true);
    }

    /**
     * 开启绩效评分
     *
     * @param id 绩效计划 Id
     * @return 开启是否成功
     */
    @PostMapping("/open-scoring")
    @Operation(summary = "开启绩效评分")
    @Parameter(name = "id", description = "绩效计划 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance:plan:update')")
    public CommonResult<Boolean> openPerformancePlanScoring(@RequestParam("id") Long id) {
        performancePlanService.openPerformancePlanScoring(id);
        return success(true);
    }

    /**
     * 发起绩效面谈
     *
     * @param id 绩效计划 Id
     * @return 发起绩效面谈是否成功
     */
    @PostMapping("/start-interview")
    @Operation(summary = "发起绩效面谈")
    @Parameter(name = "id", description = "绩效计划 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance:plan:update')")
    public CommonResult<Boolean> startPerformancePlanInterview(@RequestParam("id") Long id) {
        performancePlanService.startPerformancePlanInterview(id);
        return success(true);
    }

    /**
     * 归档绩效计划
     *
     * @param id 绩效计划 Id
     * @return 归档是否成功
     */
    @PostMapping("/archive")
    @Operation(summary = "归档绩效计划")
    @Parameter(name = "id", description = "绩效计划 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance:plan:update')")
    public CommonResult<Boolean> archivePerformancePlan(@RequestParam("id") Long id) {
        performancePlanService.archivePerformancePlan(id);
        return success(true);
    }

    /**
     * 终止绩效计划
     *
     * @param id 绩效计划 Id
     * @return 终止是否成功
     */
    @PostMapping("/terminate")
    @Operation(summary = "终止绩效计划")
    @Parameter(name = "id", description = "绩效计划 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance:plan:update')")
    public CommonResult<Boolean> terminatePerformancePlan(@RequestParam("id") Long id) {
        performancePlanService.terminatePerformancePlan(getLoginUserId(), id);
        return success(true);
    }

    /**
     * 获取绩效计划状态统计
     *
     * @param reqVO 绩效计划分页请求
     * @return 状态数量 Map
     */
    @GetMapping("/status-count")
    @Operation(summary = "获取绩效计划状态统计")
    @PreAuthorize("@ss.hasPermission('hrm:performance:plan:query')")
    public CommonResult<Map<Integer, Long>> getPerformancePlanStatusCount(@Validated HrmPerformancePlanPageReqVO reqVO) {
        return success(performancePlanService.getPerformancePlanStatusCount(reqVO));
    }

    /**
     * 获取绩效计划阶段统计
     *
     * @param planId 绩效计划 Id
     * @return 绩效计划阶段统计
     */
    @GetMapping("/stage-count")
    @Operation(summary = "获取绩效计划阶段统计")
    @Parameter(name = "planId", description = "绩效计划 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance:plan:query')")
    public CommonResult<List<HrmPerformancePlanStageCountRespVO>> getPerformancePlanStageCount(@RequestParam("planId") Long planId) {
        performancePlanService.validatePerformancePlanExists(planId);
        // 1.1 查询绩效计划的员工考核
        List<HrmPerformanceAssessmentDO> assessments = performanceAssessmentService.getPerformanceAssessmentListByPlanId(planId);
        // 1.2 按考核阶段统计
        Map<Integer, Long> countMap = convertMap(filterList(assessments, assessment -> assessment.getStageType() != null),
                HrmPerformanceAssessmentDO::getStageType, assessment -> 1L, Long::sum, LinkedHashMap::new);
        // 2. 转换响应
        return success(convertList(Arrays.asList(HrmPerformanceStageTypeEnum.ARRAYS),
                stageType -> new HrmPerformancePlanStageCountRespVO().setStageType(stageType).setCount(countMap.get(stageType)),
                stageType -> countMap.getOrDefault(stageType, 0L) > 0));
    }

    /**
     * 获取绩效结果等级统计
     *
     * @param planId 绩效计划 Id
     * @return 绩效结果等级统计
     */
    @GetMapping("/level-count")
    @Operation(summary = "获取绩效结果等级统计")
    @Parameter(name = "planId", description = "绩效计划 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance:plan:query')")
    public CommonResult<List<HrmPerformancePlanResultLevelCountRespVO>> getPerformancePlanLevelCount(@RequestParam("planId") Long planId) {
        HrmPerformancePlanDO plan = performancePlanService.getPerformancePlan(planId);
        if (plan == null) {
            return success(Collections.emptyList());
        }
        // 1.1 查询绩效计划的员工考核
        List<HrmPerformanceAssessmentDO> assessments = performanceAssessmentService.getPerformanceAssessmentListByPlanId(planId);
        // 1.2 按结果模板顺序初始化全部等级，再累计实际人数
        Map<String, Long> levelCountMap = new LinkedHashMap<>();
        plan.getResultConfig().getLevels().forEach(level -> levelCountMap.put(level.getName(), 0L));
        filterList(assessments, assessment -> StrUtil.isNotBlank(assessment.getResultLevel()))
                .forEach(assessment -> levelCountMap.merge(assessment.getResultLevel(), 1L, Long::sum));
        // 2. 转换响应
        return success(convertList(levelCountMap.entrySet(), entry -> new HrmPerformancePlanResultLevelCountRespVO()
                .setLevelName(entry.getKey()).setCount(entry.getValue())));
    }

    private HrmPerformancePlanRespVO buildPlanRespVO(HrmPerformancePlanDO plan) {
        return plan == null ? null : CollUtil.getFirst(buildPlanRespVOList(Collections.singletonList(plan)));
    }

    private List<HrmPerformancePlanRespVO> buildPlanRespVOList(List<HrmPerformancePlanDO> plans) {
        // 1. 获取员工考核和阶段信息
        List<HrmPerformanceAssessmentDO> assessments = performanceAssessmentService.getPerformanceAssessmentListByPlanIds(convertList(plans, HrmPerformancePlanDO::getId));
        Map<Long, List<HrmPerformanceAssessmentDO>> assessmentMap = convertMultiMap(assessments, HrmPerformanceAssessmentDO::getPlanId);
        List<HrmPerformanceAssessmentStageDO> stages = performanceAssessmentService.getPerformanceAssessmentStageList(convertSet(assessments, HrmPerformanceAssessmentDO::getId));
        Map<Long, List<HrmPerformanceAssessmentStageDO>> stageMap = convertMultiMap(stages, HrmPerformanceAssessmentStageDO::getAssessmentId);
        // 2. 拼接响应
        Map<Long, HrmPerformancePlanDO> planMap = convertMap(plans, HrmPerformancePlanDO::getId);
        return BeanUtils.toBean(plans, HrmPerformancePlanRespVO.class, respVO -> {
            HrmPerformancePlanDO plan = planMap.get(respVO.getId());
            // 排除员工范围只用于计划内部维护，不返回给前端编辑
            respVO.setScopes(filterList(respVO.getScopes(), scope -> ObjUtil.notEqual(scope.getType(), HrmPerformancePlanScopeTypeEnum.EXCLUDED_EMPLOYEE.getType())));
            if (plan.getAssessmentConfig() != null) {
                respVO.setAssessmentTemplateName(plan.getAssessmentConfig().getName());
            }
            if (plan.getResultConfig() != null) {
                respVO.setResultTemplateName(plan.getResultConfig().getName());
            }
            // 获取当前计划的员工考核和处理阶段，用于统计执行进度并判断后续可操作节点
            List<HrmPerformanceAssessmentDO> planAssessments = assessmentMap.getOrDefault(plan.getId(), Collections.emptyList());
            List<HrmPerformanceAssessmentStageDO> planStages = convertListByFlatMap(planAssessments, assessment -> stageMap.getOrDefault(
                    assessment.getId(), Collections.emptyList()).stream());
            int finishedCount = getSumValue(planAssessments, assessment -> Objects.equals(assessment.getProcessStatus(),
                    HrmPerformanceAssessmentProcessStatusEnum.FINISHED.getStatus()) ? 1 : 0, Integer::sum, 0);
            Map<Integer, Long> stageCountMap = convertMap(filterList(planAssessments, assessment -> assessment.getStageType() != null),
                    HrmPerformanceAssessmentDO::getStageType, assessment -> 1L, Long::sum, LinkedHashMap::new);
            respVO.setEmployeeCount(planAssessments.size()).setFinishedCount(finishedCount)
                    .setStageCountMap(stageCountMap)
                    .setScoringReady(performanceAssessmentService.isPerformanceAssessmentScoringReady(plan, planAssessments))
                    .setInterviewReady(performanceAssessmentService.isPerformanceAssessmentInterviewReady(plan, planAssessments, planStages))
                    .setArchiveReady(performanceAssessmentService.isPerformanceAssessmentArchiveReady(plan, planAssessments));
        });
    }
}
