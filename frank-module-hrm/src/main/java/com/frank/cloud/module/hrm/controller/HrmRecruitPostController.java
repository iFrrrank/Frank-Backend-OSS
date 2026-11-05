package com.frank.cloud.module.hrm.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.ip.utils.AreaUtils;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.enums.HrmRecruitPostStatusEnum;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmRecruitPostDO;
import com.frank.cloud.module.hrm.entity.HrmRecruitPostTypeDO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitPostPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitPostRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitPostSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitPostStatusReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitStatusCountRespVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.frank.cloud.module.hrm.service.HrmRecruitCandidateService;
import com.frank.cloud.module.hrm.service.HrmRecruitPostService;
import com.frank.cloud.module.hrm.service.HrmRecruitPostTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.math.BigDecimal;
import java.math.RoundingMode;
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

@Tag(name = "管理后台 - HRM 招聘职位")
@RestController
@RequestMapping("/hrm/recruit/post")
@Validated
public class HrmRecruitPostController {

    @Resource
    private HrmRecruitPostService recruitPostService;

    @Resource
    private HrmRecruitCandidateService recruitCandidateService;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private HrmRecruitPostTypeService recruitPostTypeService;

    @Resource
    private DeptApi deptApi;

    /**
     * 创建招聘职位
     *
     * @param createReqVO 创建招聘职位请求
     * @return 招聘职位 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建招聘职位")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:post:create')")
    public CommonResult<Long> createRecruitPost(@Valid @RequestBody HrmRecruitPostSaveReqVO createReqVO) {
        return success(recruitPostService.createRecruitPost(createReqVO));
    }

    /**
     * 更新招聘职位
     *
     * @param updateReqVO 更新招聘职位请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新招聘职位")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:post:update')")
    public CommonResult<Boolean> updateRecruitPost(@Valid @RequestBody HrmRecruitPostSaveReqVO updateReqVO) {
        recruitPostService.updateRecruitPost(updateReqVO);
        return success(true);
    }

    /**
     * 更新招聘职位状态
     *
     * @param reqVO 更新招聘职位状态请求
     * @return 更新是否成功
     */
    @PutMapping("/update-status")
    @Operation(summary = "更新招聘职位状态")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:post:update')")
    public CommonResult<Boolean> updateRecruitPostStatus(@Valid @RequestBody HrmRecruitPostStatusReqVO reqVO) {
        recruitPostService.updateRecruitPostStatus(reqVO);
        return success(true);
    }

    /**
     * 获取招聘职位
     *
     * @param id 招聘职位 Id
     * @return 招聘职位详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取招聘职位")
    @Parameter(name = "id", description = "招聘职位 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:post:query')")
    public CommonResult<HrmRecruitPostRespVO> getRecruitPost(@RequestParam("id") Long id) {
        return success(buildRecruitPostRespVO(recruitPostService.getRecruitPost(id)));
    }

    /**
     * 获取招聘职位分页列表
     *
     * @param pageReqVO 招聘职位分页请求
     * @return 招聘职位分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取招聘职位分页列表")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:post:query')")
    public CommonResult<PageResult<HrmRecruitPostRespVO>> getRecruitPostPage(@Validated HrmRecruitPostPageReqVO pageReqVO) {
        PageResult<HrmRecruitPostDO> pageResult = recruitPostService.getRecruitPostPage(pageReqVO);
        return success(new PageResult<>(buildRecruitPostRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 获取招聘职位精简列表
     *
     * @return 招聘职位精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取招聘职位精简列表")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:post:query')")
    public CommonResult<List<HrmRecruitPostRespVO>> getRecruitPostSimpleList() {
        return success(convertList(recruitPostService.getRecruitPostSimpleList(), post ->
                new HrmRecruitPostRespVO().setId(post.getId()).setPostName(post.getPostName()).setStatus(post.getStatus())));
    }

    /**
     * 获取招聘职位状态数量
     *
     * @param pageReqVO 获取招聘职位状态数量请求
     * @return 招聘职位状态数量
     */
    @GetMapping("/status-count")
    @Operation(summary = "获取招聘职位状态数量")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:post:query')")
    public CommonResult<List<HrmRecruitStatusCountRespVO>> getRecruitPostStatusCount(@Validated HrmRecruitPostPageReqVO pageReqVO) {
        Map<Integer, Long> countMap = recruitPostService.getRecruitPostStatusCount(pageReqVO);
        return success(convertList(Arrays.asList(HrmRecruitPostStatusEnum.values()), status ->
                new HrmRecruitStatusCountRespVO(status.getStatus(), countMap.getOrDefault(status.getStatus(), 0L))));
    }

    private HrmRecruitPostRespVO buildRecruitPostRespVO(HrmRecruitPostDO recruitPost) {
        if (recruitPost == null) {
            return null;
        }
        return getFirst(buildRecruitPostRespVOList(Collections.singletonList(recruitPost)));
    }

    private List<HrmRecruitPostRespVO> buildRecruitPostRespVOList(List<HrmRecruitPostDO> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        // 1.1 员工信息
        Set<Long> employeeIds = convertSet(list, HrmRecruitPostDO::getOwnerEmployeeId);
        employeeIds.addAll(convertSetByFlatMap(list, HrmRecruitPostDO::getInterviewEmployeeIds, Collection::stream));
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeIds);
        // 1.2 部门信息
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(list, HrmRecruitPostDO::getDeptId));
        // 1.3 职位类型信息
        Map<Long, HrmRecruitPostTypeDO> postTypeMap = recruitPostTypeService.getRecruitPostTypeMap(convertSet(list, HrmRecruitPostDO::getPostTypeId));
        // 1.4 已入职人数
        Map<Long, Long> joinedCountMap = recruitCandidateService.getJoinedCandidateCountMap(convertSet(list, HrmRecruitPostDO::getId));
        // 2. 拼接响应
        return BeanUtils.toBean(list, HrmRecruitPostRespVO.class, vo -> {
            vo.setAreaName(AreaUtils.format(vo.getAreaId()));
            MapUtils.findAndThen(deptMap, vo.getDeptId(), dept -> vo.setDeptName(dept.getName()));
            MapUtils.findAndThen(employeeMap, vo.getOwnerEmployeeId(), employee -> vo.setOwnerEmployeeName(employee.getName()));
            vo.setInterviewEmployeeNames(convertList(vo.getInterviewEmployeeIds(), employeeId -> employeeMap.containsKey(employeeId) ? employeeMap.get(employeeId).getName() : null));
            MapUtils.findAndThen(postTypeMap, vo.getPostTypeId(), postType -> vo.setPostTypeName(postType.getName()));
            fillRecruitPostProgress(vo, joinedCountMap.getOrDefault(vo.getId(), 0L));
        });
    }

    private void fillRecruitPostProgress(HrmRecruitPostRespVO recruitPost, Long hasEntryNum) {
        recruitPost.setHasEntryNum(hasEntryNum);
        if (recruitPost.getRecruitNum() != null && recruitPost.getRecruitNum() != 0) {
            recruitPost.setRecruitSchedule(BigDecimal.valueOf(hasEntryNum)
                    .multiply(BigDecimal.valueOf(100))
                    .divide(BigDecimal.valueOf(recruitPost.getRecruitNum()), 2, RoundingMode.HALF_UP));
        }
    }
}
