package com.frank.cloud.module.hrm.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmRecruitInterviewDO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitInterviewRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitInterviewResultReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitInterviewSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.frank.cloud.module.hrm.service.HrmRecruitInterviewService;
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
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSetByFlatMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getFirst;

@Tag(name = "管理后台 - HRM 招聘面试")
@RestController
@RequestMapping("/hrm/recruit/interview")
@Validated
public class HrmRecruitInterviewController {

    @Resource
    private HrmRecruitInterviewService recruitInterviewService;

    @Resource
    private HrmEmployeeService employeeService;

    /**
     * 创建招聘面试
     *
     * @param createReqVO 创建招聘面试请求
     * @return 招聘面试 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建招聘面试")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:interview:create')")
    public CommonResult<Long> createRecruitInterview(@Valid @RequestBody HrmRecruitInterviewSaveReqVO createReqVO) {
        return success(recruitInterviewService.createRecruitInterview(createReqVO));
    }

    /**
     * 更新招聘面试
     *
     * @param updateReqVO 更新招聘面试请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新招聘面试")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:interview:update')")
    public CommonResult<Boolean> updateRecruitInterview(@Valid @RequestBody HrmRecruitInterviewSaveReqVO updateReqVO) {
        recruitInterviewService.updateRecruitInterview(updateReqVO);
        return success(true);
    }

    /**
     * 更新招聘面试结果
     *
     * @param reqVO 更新招聘面试结果请求
     * @return 更新是否成功
     */
    @PutMapping("/update-result")
    @Operation(summary = "更新招聘面试结果")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:interview:update')")
    public CommonResult<Boolean> updateRecruitInterviewResult(@Valid @RequestBody HrmRecruitInterviewResultReqVO reqVO) {
        recruitInterviewService.updateRecruitInterviewResult(reqVO);
        return success(true);
    }

    /**
     * 删除招聘面试
     *
     * @param id 面试 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除招聘面试")
    @Parameter(name = "id", description = "面试 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:interview:delete')")
    public CommonResult<Boolean> deleteRecruitInterview(@RequestParam("id") Long id) {
        recruitInterviewService.deleteRecruitInterview(id);
        return success(true);
    }

    /**
     * 获取招聘面试
     *
     * @param id 面试 Id
     * @return 招聘面试详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取招聘面试")
    @Parameter(name = "id", description = "面试 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:interview:query')")
    public CommonResult<HrmRecruitInterviewRespVO> getRecruitInterview(@RequestParam("id") Long id) {
        return success(buildRecruitInterviewRespVO(recruitInterviewService.getRecruitInterview(id)));
    }

    /**
     * 获取候选人的招聘面试列表
     *
     * @param candidateId 候选人 Id
     * @return 候选人的招聘面试列表
     */
    @GetMapping("/list-by-candidate")
    @Operation(summary = "获取候选人的招聘面试列表")
    @Parameter(name = "candidateId", description = "候选人 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:interview:query')")
    public CommonResult<List<HrmRecruitInterviewRespVO>> getRecruitInterviewListByCandidate(@RequestParam("candidateId") Long candidateId) {
        return success(buildRecruitInterviewRespVOList(recruitInterviewService.getRecruitInterviewListByCandidateId(candidateId)));
    }

    private HrmRecruitInterviewRespVO buildRecruitInterviewRespVO(HrmRecruitInterviewDO recruitInterview) {
        if (recruitInterview == null) {
            return null;
        }
        return getFirst(buildRecruitInterviewRespVOList(Collections.singletonList(recruitInterview)));
    }

    private List<HrmRecruitInterviewRespVO> buildRecruitInterviewRespVOList(List<HrmRecruitInterviewDO> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        // 1. 获取面试官信息
        Set<Long> employeeIds = convertSet(list, HrmRecruitInterviewDO::getInterviewEmployeeId);
        employeeIds.addAll(convertSetByFlatMap(list, HrmRecruitInterviewDO::getOtherInterviewEmployeeIds, Collection::stream));
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeIds);

        // 2. 拼接响应
        return BeanUtils.toBean(list, HrmRecruitInterviewRespVO.class, vo -> {
            MapUtils.findAndThen(employeeMap, vo.getInterviewEmployeeId(), employee -> vo.setInterviewEmployeeName(employee.getName()));
            vo.setOtherInterviewEmployeeNames(convertList(convertList(vo.getOtherInterviewEmployeeIds(), employeeMap::get), HrmEmployeeDO::getName));
        });
    }
}
