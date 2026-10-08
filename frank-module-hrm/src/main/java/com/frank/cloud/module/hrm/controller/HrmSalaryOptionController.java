package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmSalaryOptionDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryOptionRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryOptionSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryOptionUpdateEnabledReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryOptionUpdateVisibleReqVO;
import com.frank.cloud.module.hrm.service.HrmSalaryOptionService;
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

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Tag(name = "管理后台 - HRM 薪资项")
@RestController
@RequestMapping("/hrm/salary/option")
@Validated
public class HrmSalaryOptionController {

    @Resource
    private HrmSalaryOptionService salaryOptionService;

    /**
     * 创建薪资项
     *
     * @param reqVO 创建薪资项请求
     * @return 薪资项 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建薪资项")
    @PreAuthorize("@ss.hasPermission('hrm:salary:option:create')")
    public CommonResult<Long> createSalaryOption(@Valid @RequestBody HrmSalaryOptionSaveReqVO reqVO) {
        return success(salaryOptionService.createSalaryOption(reqVO));
    }

    /**
     * 更新薪资项启用状态
     *
     * @param reqVO 更新薪资项启用状态请求
     * @return 更新是否成功
     */
    @PutMapping("/update-enabled")
    @Operation(summary = "更新薪资项启用状态")
    @PreAuthorize("@ss.hasPermission('hrm:salary:option:update')")
    public CommonResult<Boolean> updateSalaryOptionEnabled(@Valid @RequestBody HrmSalaryOptionUpdateEnabledReqVO reqVO) {
        salaryOptionService.updateSalaryOptionEnabled(reqVO.getId(), reqVO.getEnabled());
        return success(true);
    }

    /**
     * 更新薪资项显示状态
     *
     * @param reqVO 更新薪资项显示状态请求
     * @return 更新是否成功
     */
    @PutMapping("/update-visible")
    @Operation(summary = "更新薪资项显示状态")
    @PreAuthorize("@ss.hasPermission('hrm:salary:option:update')")
    public CommonResult<Boolean> updateSalaryOptionVisible(@Valid @RequestBody HrmSalaryOptionUpdateVisibleReqVO reqVO) {
        salaryOptionService.updateSalaryOptionVisible(reqVO.getId(), reqVO.getVisible());
        return success(true);
    }

    /**
     * 删除薪资项
     *
     * @param id 薪资项 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除薪资项")
    @Parameter(name = "id", description = "薪资项 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:salary:option:delete')")
    public CommonResult<Boolean> deleteSalaryOption(@RequestParam("id") Long id) {
        salaryOptionService.deleteSalaryOption(id);
        return success(true);
    }

    /**
     * 同步标准薪资项
     *
     * @return 同步是否成功
     */
    @PutMapping("/sync")
    @Operation(summary = "同步标准薪资项")
    @PreAuthorize("@ss.hasPermission('hrm:salary:option:update')")
    public CommonResult<Boolean> syncSalaryOption() {
        salaryOptionService.syncSalaryOption();
        return success(true);
    }

    /**
     * 获取薪资项列表
     *
     * @return 薪资项列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取薪资项列表")
    @PreAuthorize("@ss.hasPermission('hrm:salary:option:query')")
    public CommonResult<List<HrmSalaryOptionRespVO>> getSalaryOptionList() {
        List<HrmSalaryOptionDO> list = salaryOptionService.getSalaryOptionList();
        return success(BeanUtils.toBean(list, HrmSalaryOptionRespVO.class));
    }

    /**
     * 获取薪资项精简列表
     *
     * @param adjustable 是否只查询可调薪项
     * @return 薪资项精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取薪资项精简列表", description = "只包含已启用的薪资项")
    @Parameter(name = "adjustable", description = "是否可调薪", example = "true")
    @PreAuthorize("@ss.hasPermission('hrm:salary:option:query')")
    public CommonResult<List<HrmSalaryOptionRespVO>> getSalaryOptionSimpleList(@RequestParam(value = "adjustable", required = false) Boolean adjustable) {
        List<HrmSalaryOptionDO> list = salaryOptionService.getSalaryOptionList(adjustable);
        return success(convertList(list, option -> new HrmSalaryOptionRespVO()
                .setCode(option.getCode()).setParentCode(option.getParentCode())
                .setName(option.getName()).setCalculateEnabled(option.getCalculateEnabled())));
    }
}
