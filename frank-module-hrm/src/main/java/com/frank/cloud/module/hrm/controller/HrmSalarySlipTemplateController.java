package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmSalarySlipTemplateDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalarySlipTemplateOptionVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalarySlipTemplateRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalarySlipTemplateSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmSalarySlipTemplateService;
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
import java.util.ArrayList;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.module.hrm.entity.HrmSalaryOptionDO.ROOT_PARENT_CODE;

@Tag(name = "管理后台 - HRM 工资条模板")
@RestController
@RequestMapping("/hrm/salary/slip-template")
@Validated
public class HrmSalarySlipTemplateController {

    @Resource
    private HrmSalarySlipTemplateService salarySlipTemplateService;

    /**
     * 创建工资条模板
     *
     * @param createReqVO 创建工资条模板请求
     * @return 工资条模板 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建工资条模板")
    @PreAuthorize("@ss.hasPermission('hrm:salary:slip:update')")
    public CommonResult<Long> createSalarySlipTemplate(@Valid @RequestBody HrmSalarySlipTemplateSaveReqVO createReqVO) {
        return success(salarySlipTemplateService.createSalarySlipTemplate(createReqVO));
    }

    /**
     * 更新工资条模板
     *
     * @param updateReqVO 更新工资条模板请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新工资条模板")
    @PreAuthorize("@ss.hasPermission('hrm:salary:slip:update')")
    public CommonResult<Boolean> updateSalarySlipTemplate(@Valid @RequestBody HrmSalarySlipTemplateSaveReqVO updateReqVO) {
        salarySlipTemplateService.updateSalarySlipTemplate(updateReqVO);
        return success(true);
    }

    /**
     * 删除工资条模板
     *
     * @param id 工资条模板 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除工资条模板")
    @Parameter(name = "id", description = "工资条模板 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:salary:slip:delete')")
    public CommonResult<Boolean> deleteSalarySlipTemplate(@RequestParam("id") Long id) {
        salarySlipTemplateService.deleteSalarySlipTemplate(id);
        return success(true);
    }

    /**
     * 获取工资条模板
     *
     * @param id 工资条模板 Id
     * @return 工资条模板详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取工资条模板")
    @Parameter(name = "id", description = "工资条模板 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:salary:slip:query')")
    public CommonResult<HrmSalarySlipTemplateRespVO> getSalarySlipTemplate(@RequestParam("id") Long id) {
        return success(buildSalarySlipTemplateRespVO(salarySlipTemplateService.getSalarySlipTemplate(id)));
    }

    /**
     * 获取工资条模板列表
     *
     * @return 工资条模板列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取工资条模板列表")
    @PreAuthorize("@ss.hasPermission('hrm:salary:slip:query')")
    public CommonResult<List<HrmSalarySlipTemplateRespVO>> getSalarySlipTemplateList() {
        return success(convertList(salarySlipTemplateService.getSalarySlipTemplateList(), this::buildSalarySlipTemplateRespVO));
    }

    private HrmSalarySlipTemplateRespVO buildSalarySlipTemplateRespVO(HrmSalarySlipTemplateDO template) {
        if (template == null) {
            return null;
        }
        return BeanUtils.toBean(template, HrmSalarySlipTemplateRespVO.class).setOptions(buildSalarySlipTemplateOptionRespVOList(template.getOptions()));
    }

    private List<HrmSalarySlipTemplateOptionVO> buildSalarySlipTemplateOptionRespVOList(List<HrmSalarySlipTemplateDO.Option> options) {
        List<HrmSalarySlipTemplateOptionVO> result = new ArrayList<>(convertList(options, option ->
                BeanUtils.toBean(option, HrmSalarySlipTemplateOptionVO.class).setParentCode(ROOT_PARENT_CODE)));
        for (HrmSalarySlipTemplateDO.Option option : options) {
            result.addAll(convertList(option.getChildren(), child -> BeanUtils.toBean(child, HrmSalarySlipTemplateOptionVO.class).setParentCode(option.getCode())));
        }
        return result;
    }
}
