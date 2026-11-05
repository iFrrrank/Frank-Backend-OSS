package com.frank.cloud.module.hrm.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.HrmSalaryGroupDO;
import com.frank.cloud.module.hrm.entity.HrmSalaryTaxRuleDO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryGroupPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryGroupRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmSalaryGroupSaveReqVO;
import com.frank.cloud.module.hrm.service.HrmEmployeeService;
import com.frank.cloud.module.hrm.service.HrmSalaryGroupService;
import com.frank.cloud.module.hrm.service.HrmSalaryTaxRuleService;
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

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSetByFlatMap;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getFirst;

@Tag(name = "管理后台 - HRM 薪资组")
@RestController
@RequestMapping("/hrm/salary/group")
@Validated
public class HrmSalaryGroupController {

    @Resource
    private HrmSalaryGroupService salaryGroupService;

    @Resource
    private HrmSalaryTaxRuleService salaryTaxRuleService;

    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;

    /**
     * 创建薪资组
     *
     * @param reqVO 创建薪资组请求
     * @return 薪资组 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建薪资组")
    @PreAuthorize("@ss.hasPermission('hrm:salary:group:create')")
    public CommonResult<Long> createSalaryGroup(@Valid @RequestBody HrmSalaryGroupSaveReqVO reqVO) {
        return success(salaryGroupService.createSalaryGroup(reqVO));
    }

    /**
     * 更新薪资组
     *
     * @param reqVO 更新薪资组请求
     * @return 更新修改是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改薪资组")
    @PreAuthorize("@ss.hasPermission('hrm:salary:group:update')")
    public CommonResult<Boolean> updateSalaryGroup(@Valid @RequestBody HrmSalaryGroupSaveReqVO reqVO) {
        salaryGroupService.updateSalaryGroup(reqVO);
        return success(true);
    }

    /**
     * 删除薪资组
     *
     * @param id 薪资组 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除薪资组")
    @Parameter(name = "id", description = "薪资组 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:salary:group:delete')")
    public CommonResult<Boolean> deleteSalaryGroup(@RequestParam("id") Long id) {
        salaryGroupService.deleteSalaryGroup(id);
        return success(true);
    }

    /**
     * 获取薪资组
     *
     * @param id 薪资组 Id
     * @return 薪资组详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取薪资组")
    @Parameter(name = "id", description = "薪资组 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:salary:group:query')")
    public CommonResult<HrmSalaryGroupRespVO> getSalaryGroup(@RequestParam("id") Long id) {
        return success(buildSalaryGroupRespVO(salaryGroupService.getSalaryGroup(id)));
    }

    /**
     * 获取薪资组分页列表
     *
     * @param reqVO 薪资组分页请求
     * @return 薪资组分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取薪资组分页列表")
    @PreAuthorize("@ss.hasPermission('hrm:salary:group:query')")
    public CommonResult<PageResult<HrmSalaryGroupRespVO>> getSalaryGroupPage(@Validated HrmSalaryGroupPageReqVO reqVO) {
        PageResult<HrmSalaryGroupDO> pageResult = salaryGroupService.getSalaryGroupPage(reqVO);
        return success(new PageResult<>(buildSalaryGroupRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    /**
     * 获取薪资组精简列表
     *
     * @return 薪资组精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取薪资组精简列表")
    @PreAuthorize("@ss.hasPermission('hrm:salary:group:query')")
    public CommonResult<List<HrmSalaryGroupRespVO>> getSalaryGroupSimpleList() {
        return success(convertList(salaryGroupService.getSalaryGroupList(), salaryGroup -> new HrmSalaryGroupRespVO().setId(salaryGroup.getId())
                .setName(salaryGroup.getName()).setTaxRuleId(salaryGroup.getTaxRuleId())));
    }

    private HrmSalaryGroupRespVO buildSalaryGroupRespVO(HrmSalaryGroupDO group) {
        if (group == null) {
            return null;
        }
        return CollUtil.getFirst(buildSalaryGroupRespVOList(Collections.singletonList(group)));
    }

    private List<HrmSalaryGroupRespVO> buildSalaryGroupRespVOList(List<HrmSalaryGroupDO> salaryGroups) {
        if (CollUtil.isEmpty(salaryGroups)) {
            return Collections.emptyList();
        }
        // 1.1 批量查询计税规则
        Map<Long, HrmSalaryTaxRuleDO> taxRuleMap = salaryTaxRuleService.getSalaryTaxRuleMap(convertSet(salaryGroups, HrmSalaryGroupDO::getTaxRuleId));
        // 1.2 批量查询部门和员工
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSetByFlatMap(salaryGroups, HrmSalaryGroupDO::getDeptIds, Collection::stream));
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(convertSetByFlatMap(salaryGroups, HrmSalaryGroupDO::getEmployeeIds, Collection::stream));

        // 2. 拼接响应
        return BeanUtils.toBean(salaryGroups, HrmSalaryGroupRespVO.class, vo -> {
            MapUtils.findAndThen(taxRuleMap, vo.getTaxRuleId(), taxRule -> vo.setTaxRuleName(taxRule.getName()));
            vo.setDeptNames(convertList(convertList(vo.getDeptIds(), deptMap::get), DeptRespDTO::getName));
            vo.setEmployeeNames(convertList(convertList(vo.getEmployeeIds(), employeeMap::get), HrmEmployeeDO::getName));
        });
    }
}
