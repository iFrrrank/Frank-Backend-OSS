package com.frank.cloud.module.hrm.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.enums.HrmRecruitCandidateStatusEnum;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmRecruitCandidateDO;
import com.frank.cloud.module.hrm.entity.HrmRecruitChannelDO;
import com.frank.cloud.module.hrm.entity.HrmRecruitInterviewDO;
import com.frank.cloud.module.hrm.entity.HrmRecruitPostDO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateCleanReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateEntryReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidatePageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateUpdateChannelReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateUpdateEliminateReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateUpdatePostReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitCandidateUpdateStatusReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitStatusCountRespVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.frank.cloud.module.hrm.service.HrmRecruitCandidateService;
import com.frank.cloud.module.hrm.service.HrmRecruitChannelService;
import com.frank.cloud.module.hrm.service.HrmRecruitInterviewService;
import com.frank.cloud.module.hrm.service.HrmRecruitPostService;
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
import java.time.LocalDateTime;
import java.util.Arrays;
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

@Tag(name = "管理后台 - HRM 招聘候选人")
@RestController
@RequestMapping("/hrm/recruit/candidate")
@Validated
public class HrmRecruitCandidateController {

    @Resource
    private HrmRecruitCandidateService recruitCandidateService;

    @Resource
    private HrmRecruitPostService recruitPostService;

    @Resource
    private HrmRecruitChannelService recruitChannelService;

    @Resource
    private HrmRecruitInterviewService recruitInterviewService;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 创建招聘候选人
     *
     * @param createReqVO 创建招聘候选人请求
     * @return 招聘候选人 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建招聘候选人")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:candidate:create')")
    public CommonResult<Long> createRecruitCandidate(@Valid @RequestBody HrmRecruitCandidateSaveReqVO createReqVO) {
        return success(recruitCandidateService.createRecruitCandidate(createReqVO));
    }

    /**
     * 更新招聘候选人
     *
     * @param updateReqVO 更新招聘候选人请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新招聘候选人")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:candidate:update')")
    public CommonResult<Boolean> updateRecruitCandidate(@Valid @RequestBody HrmRecruitCandidateSaveReqVO updateReqVO) {
        recruitCandidateService.updateRecruitCandidate(updateReqVO);
        return success(true);
    }

    /**
     * 更新招聘候选人状态
     *
     * @param reqVO 更新招聘候选人状态请求
     * @return 更新是否成功
     */
    @PutMapping("/update-status")
    @Operation(summary = "更新招聘候选人状态")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:candidate:update')")
    public CommonResult<Boolean> updateRecruitCandidateStatus(@Valid @RequestBody HrmRecruitCandidateUpdateStatusReqVO reqVO) {
        recruitCandidateService.updateRecruitCandidateStatus(reqVO);
        return success(true);
    }

    /**
     * 更新招聘候选人应聘职位
     *
     * @param reqVO 更新招聘候选人应聘职位请求
     * @return 更新是否成功
     */
    @PutMapping("/update-post")
    @Operation(summary = "更新招聘候选人应聘职位")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:candidate:update')")
    public CommonResult<Boolean> updateRecruitCandidatePost(@Valid @RequestBody HrmRecruitCandidateUpdatePostReqVO reqVO) {
        recruitCandidateService.updateRecruitCandidatePost(reqVO);
        return success(true);
    }

    /**
     * 更新招聘候选人渠道
     *
     * @param reqVO 更新招聘候选人渠道请求
     * @return 更新是否成功
     */
    @PutMapping("/update-channel")
    @Operation(summary = "更新招聘候选人渠道")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:candidate:update')")
    public CommonResult<Boolean> updateRecruitCandidateChannel(@Valid @RequestBody HrmRecruitCandidateUpdateChannelReqVO reqVO) {
        recruitCandidateService.updateRecruitCandidateChannel(reqVO);
        return success(true);
    }

    /**
     * 淘汰招聘候选人
     *
     * @param reqVO 淘汰招聘候选人请求
     * @return 淘汰是否成功
     */
    @PutMapping("/eliminate")
    @Operation(summary = "淘汰招聘候选人")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:candidate:update')")
    public CommonResult<Boolean> eliminateRecruitCandidate(@Valid @RequestBody HrmRecruitCandidateUpdateEliminateReqVO reqVO) {
        recruitCandidateService.eliminateRecruitCandidate(reqVO);
        return success(true);
    }

    /**
     * 候选人转员工档案
     *
     * @param reqVO 候选人转员工档案请求
     * @return 转档案是否成功
     */
    @PostMapping("/convert-employee")
    @Operation(summary = "候选人转员工档案")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:candidate:update')")
    public CommonResult<Long> convertRecruitCandidateToEmployee(@Valid @RequestBody HrmRecruitCandidateEntryReqVO reqVO) {
        return success(recruitCandidateService.convertRecruitCandidateToEmployee(reqVO));
    }

    /**
     * 删除招聘候选人
     *
     * @param id 候选人 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除招聘候选人")
    @Parameter(name = "id", description = "候选人 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:candidate:delete')")
    public CommonResult<Boolean> deleteRecruitCandidate(@RequestParam("id") Long id) {
        recruitCandidateService.deleteRecruitCandidate(id);
        return success(true);
    }

    /**
     * 获取招聘候选人
     *
     * @param id 候选人 Id
     * @return 招聘候选人详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取招聘候选人")
    @Parameter(name = "id", description = "候选人 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:candidate:query')")
    public CommonResult<HrmRecruitCandidateRespVO> getRecruitCandidate(@RequestParam("id") Long id) {
        return success(buildRecruitCandidateRespVO(recruitCandidateService.getRecruitCandidate(id)));
    }

    /**
     * 获取招聘候选人分页列表
     *
     * @param pageReqVO 招聘候选人分页请求
     * @return 招聘候选人分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取招聘候选人分页列表")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:candidate:query')")
    public CommonResult<PageResult<HrmRecruitCandidateRespVO>> getRecruitCandidatePage(@Validated HrmRecruitCandidatePageReqVO pageReqVO) {
        PageResult<HrmRecruitCandidateDO> pageResult = recruitCandidateService.getRecruitCandidatePage(pageReqVO);
        return success(new PageResult<>(buildRecruitCandidateRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 获取待清理候选人 Id
     *
     * @param reqVO 获取待招聘候选人清理请求
     * @return 待清理候选人 Id
     */
    @GetMapping("/clean-ids")
    @Operation(summary = "获取待清理候选人 Id")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:candidate:delete')")
    public CommonResult<List<Long>> getCleanRecruitCandidateIdList(@Valid HrmRecruitCandidateCleanReqVO reqVO) {
        List<HrmRecruitCandidateDO> list = recruitCandidateService.getRecruitCandidateList(reqVO.getStatuses(), LocalDateTime.now().minusDays(reqVO.getDays()));
        return success(convertList(list, HrmRecruitCandidateDO::getId));
    }

    /**
     * 获取候选人状态数量
     *
     * @param pageReqVO 获取候选人状态数量请求
     * @return 状态与数量的映射
     */
    @GetMapping("/status-count")
    @Operation(summary = "获取候选人状态数量")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:candidate:query')")
    public CommonResult<List<HrmRecruitStatusCountRespVO>> getRecruitCandidateStatusCount(@Validated HrmRecruitCandidatePageReqVO pageReqVO) {
        Map<Integer, Long> countMap = recruitCandidateService.getRecruitCandidateStatusCount(pageReqVO);
        return success(convertList(Arrays.asList(HrmRecruitCandidateStatusEnum.values()), status ->
                new HrmRecruitStatusCountRespVO(status.getStatus(), countMap.getOrDefault(status.getStatus(), 0L))));
    }

    private HrmRecruitCandidateRespVO buildRecruitCandidateRespVO(HrmRecruitCandidateDO recruitCandidate) {
        if (recruitCandidate == null) {
            return null;
        }
        return getFirst(buildRecruitCandidateRespVOList(Collections.singletonList(recruitCandidate)));
    }

    private List<HrmRecruitCandidateRespVO> buildRecruitCandidateRespVOList(List<HrmRecruitCandidateDO> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        // 1.1 招聘职位、部门和招聘渠道信息
        Map<Long, HrmRecruitPostDO> recruitPostMap = recruitPostService.getRecruitPostMap(convertSet(list, HrmRecruitCandidateDO::getPostId));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(recruitPostMap.values(), HrmRecruitPostDO::getDeptId));
        Map<Long, HrmRecruitChannelDO> recruitChannelMap = recruitChannelService.getRecruitChannelMap(convertSet(list, HrmRecruitCandidateDO::getChannelId));
        // 1.2 当前面试和员工信息
        Set<Long> candidateIds = convertSet(list, HrmRecruitCandidateDO::getId);
        Map<Long, HrmRecruitInterviewDO> recruitInterviewMap = recruitInterviewService.getLatestRecruitInterviewMapByCandidateIds(candidateIds);
        Set<Long> employeeIds = convertSet(recruitPostMap.values(), HrmRecruitPostDO::getOwnerEmployeeId);
        employeeIds.addAll(convertSet(recruitInterviewMap.values(), HrmRecruitInterviewDO::getInterviewEmployeeId));
        employeeIds.addAll(convertSetByFlatMap(recruitInterviewMap.values(), HrmRecruitInterviewDO::getOtherInterviewEmployeeIds, Collection::stream));
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeIds);
        Map<Long, HrmEmployeeDO> candidateEmployeeMap = employeeService.getEmployeeMapByCandidateIds(candidateIds);
        // 1.3 创建人信息
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertSet(list, candidate -> NumberUtil.parseLong(candidate.getCreator())));

        // 2. 拼接响应
        return BeanUtils.toBean(list, HrmRecruitCandidateRespVO.class, vo -> {
            // 2.1 拼接招聘职位、部门和招聘渠道信息
            MapUtils.findAndThen(recruitPostMap, vo.getPostId(), post -> {
                vo.setPostName(post.getPostName()).setPostStatus(post.getStatus()).setDeptId(post.getDeptId()).setOwnerEmployeeId(post.getOwnerEmployeeId());
                MapUtils.findAndThen(deptMap, post.getDeptId(), dept -> vo.setDeptName(dept.getName()));
                MapUtils.findAndThen(employeeMap, post.getOwnerEmployeeId(), employee -> vo.setOwnerEmployeeName(employee.getName()));
            });
            MapUtils.findAndThen(recruitChannelMap, vo.getChannelId(), channel -> vo.setChannelName(channel.getName()));
            // 2.2 拼接面试信息
            if (HrmRecruitCandidateStatusEnum.INTERVIEW_RELATED_STATUSES.contains(vo.getStatus())) {
                MapUtils.findAndThen(recruitInterviewMap, vo.getId(), interview -> {
                    vo.setInterviewId(interview.getId()).setInterviewType(interview.getType())
                            .setInterviewEmployeeId(interview.getInterviewEmployeeId())
                            .setOtherInterviewEmployeeIds(interview.getOtherInterviewEmployeeIds())
                            .setInterviewTime(interview.getInterviewTime()).setInterviewAddress(interview.getAddress())
                            .setInterviewResult(interview.getResult())
                            .setOtherInterviewEmployeeNames(convertList(convertList(interview.getOtherInterviewEmployeeIds(), employeeMap::get), HrmEmployeeDO::getName));
                    MapUtils.findAndThen(employeeMap, interview.getInterviewEmployeeId(), employee -> vo.setInterviewEmployeeName(employee.getName()));
                });
            } else {
                vo.setStageNumber(0);
            }
            // 2.3 拼接员工和创建人信息
            MapUtils.findAndThen(candidateEmployeeMap, vo.getId(), employee -> vo.setEmployeeId(employee.getId()));
            MapUtils.findAndThen(userMap, NumberUtil.parseLong(vo.getCreator()), creator -> vo.setCreatorName(creator.getNickname()));
        });
    }
}
