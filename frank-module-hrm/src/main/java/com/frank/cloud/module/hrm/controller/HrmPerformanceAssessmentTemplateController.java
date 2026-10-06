package com.frank.cloud.module.hrm.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.number.NumberUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.hrm.entity.HrmPerformanceAssessmentTemplateDO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformanceAssessmentTemplatePageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformanceAssessmentTemplateRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmPerformanceAssessmentTemplateSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmPerformanceAssessmentTemplateService;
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
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static java.util.Collections.emptyList;
import static java.util.Collections.singletonList;

@Tag(name = "管理后台 - HRM 绩效考核模板")
@RestController
@RequestMapping("/hrm/performance/assessment-template")
@Validated
public class HrmPerformanceAssessmentTemplateController {

    @Resource
    private HrmPerformanceAssessmentTemplateService assessmentTemplateService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 创建绩效考核模板
     *
     * @param createReqVO 创建绩效考核模板请求
     * @return 绩效考核模板 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建绩效考核模板")
    @PreAuthorize("@ss.hasPermission('hrm:performance:assessment-template:create')")
    public CommonResult<Long> createPerformanceAssessmentTemplate(@Valid @RequestBody HrmPerformanceAssessmentTemplateSaveReqVO createReqVO) {
        return success(assessmentTemplateService.createPerformanceAssessmentTemplate(createReqVO));
    }

    /**
     * 更新绩效考核模板
     *
     * @param updateReqVO 更新绩效考核模板请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新绩效考核模板")
    @PreAuthorize("@ss.hasPermission('hrm:performance:assessment-template:update')")
    public CommonResult<Boolean> updatePerformanceAssessmentTemplate(@Valid @RequestBody HrmPerformanceAssessmentTemplateSaveReqVO updateReqVO) {
        assessmentTemplateService.updatePerformanceAssessmentTemplate(updateReqVO);
        return success(true);
    }

    /**
     * 删除绩效考核模板
     *
     * @param id 绩效考核模板 Id
     * @return 删除是否唯一
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除绩效考核模板")
    @Parameter(name = "id", description = "绩效考核模板 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance:assessment-template:delete')")
    public CommonResult<Boolean> deletePerformanceAssessmentTemplate(@RequestParam("id") Long id) {
        assessmentTemplateService.deletePerformanceAssessmentTemplate(id);
        return success(true);
    }

    /**
     * 批量删除绩效考核模板
     *
     * @param ids 绩效考核模板 Ids
     * @return 批量删除是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除绩效考核模板")
    @Parameter(name = "ids", description = "绩效考核模板 Ids", required = true, example = "1024, 1025")
    @PreAuthorize("@ss.hasPermission('hrm:performance:assessment-template:delete')")
    public CommonResult<Boolean> deletePerformanceAssessmentTemplateList(@RequestParam("ids") List<Long> ids) {
        assessmentTemplateService.deletePerformanceAssessmentTemplateList(ids);
        return success(true);
    }

    /**
     * 获取绩效考核模板
     *
     * @param id 绩效考核模板 Id
     * @return 绩效考核模板
     */
    @GetMapping("/get")
    @Operation(summary = "获取绩效考核模板")
    @Parameter(name = "id", description = "绩效考核模板 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:performance:assessment-template:query')")
    public CommonResult<HrmPerformanceAssessmentTemplateRespVO> getPerformanceAssessmentTemplate(@RequestParam("id") Long id) {
        // 1. 获取考核模板
        HrmPerformanceAssessmentTemplateDO template = assessmentTemplateService.getPerformanceAssessmentTemplate(id);
        // 2. 拼接数据
        return success(buildAssessmentTemplateRespVO(template));
    }

    /**
     * 获取绩效考核模板分页列表
     *
     * @param pageReqVO 绩效考核模板分页请求
     * @return 绩效考核模板分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取绩效考核模板分页列表")
    @PreAuthorize("@ss.hasPermission('hrm:performance:assessment-template:query')")
    public CommonResult<PageResult<HrmPerformanceAssessmentTemplateRespVO>> getPerformanceAssessmentTemplatePage(@Validated HrmPerformanceAssessmentTemplatePageReqVO pageReqVO) {
        PageResult<HrmPerformanceAssessmentTemplateDO> pageResult = assessmentTemplateService.getPerformanceAssessmentTemplatePage(pageReqVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty(pageResult.getTotal()));
        }
        // 2. 拼接数据
        return success(new PageResult<>(buildAssessmentTemplateRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 获取绩效考核模板精简列表
     *
     * @return 绩效考核模板精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取绩效考核模板精简列表")
    @PreAuthorize("@ss.hasPermission('hrm:performance:assessment-template:query')")
    public CommonResult<List<HrmPerformanceAssessmentTemplateRespVO>> getPerformanceAssessmentTemplateSimpleList() {
        List<HrmPerformanceAssessmentTemplateDO> templates = assessmentTemplateService.getPerformanceAssessmentTemplateListByStatus(CommonStatusEnum.ENABLE.getStatus());
        return success(BeanUtils.toBean(templates, HrmPerformanceAssessmentTemplateRespVO.class));
    }

    /**
     * 构建绩效考核模板
     *
     * @param template 绩效考核模板
     * @return 绩效考核模板
     */
    private HrmPerformanceAssessmentTemplateRespVO buildAssessmentTemplateRespVO(HrmPerformanceAssessmentTemplateDO template) {
        if (template == null) {
            return null;
        }
        return CollUtil.getFirst(buildAssessmentTemplateRespVOList(singletonList(template)));
    }

    private List<HrmPerformanceAssessmentTemplateRespVO> buildAssessmentTemplateRespVOList(List<HrmPerformanceAssessmentTemplateDO> templates) {
        if (CollUtil.isEmpty(templates)) {
            return emptyList();
        }
        // 1. 获取创建人信息
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertSet(templates, template -> NumberUtils.parseLong(template.getCreator())));
        // 2. 拼接响应
        return BeanUtils.toBean(templates, HrmPerformanceAssessmentTemplateRespVO.class, template ->
                MapUtils.findAndThen(userMap, NumberUtils.parseLong(template.getCreator()), user -> template.setCreatorName(user.getNickname())));
    }
}
