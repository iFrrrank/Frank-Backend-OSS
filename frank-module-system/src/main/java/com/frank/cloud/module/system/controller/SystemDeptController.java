package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemDeptDO;
import com.frank.cloud.module.system.entity.vo.SystemDeptListReqVO;
import com.frank.cloud.module.system.entity.vo.SystemDeptRespVO;
import com.frank.cloud.module.system.entity.vo.SystemDeptSaveReqVO;
import com.frank.cloud.module.system.entity.vo.SystemDeptSimpleRespVO;
import com.frank.cloud.module.system.service.SystemDeptService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@RestController
@RequestMapping("/system/dept")
@Validated
public class SystemDeptController {

    @Resource
    private SystemDeptService deptService;

    /**
     * 创建部门
     *
     * @param createReqVO 创建部门请求
     * @return 部门 Id
     */
    @PostMapping("create")
    @Operation(summary = "创建部门")
    @PreAuthorize("@ss.hasPermission('system:dept:create')")
    public CommonResult<Long> createDept(@Valid @RequestBody SystemDeptSaveReqVO createReqVO) {
        Long deptId = deptService.createDept(createReqVO);
        return success(deptId);
    }

    /**
     * 更新部门
     *
     * @param updateReqVO 更新部门请求
     * @return 更新部门是否成功
     */
    @PutMapping("update")
    @Operation(summary = "更新部门")
    @PreAuthorize("@ss.hasPermission('system:dept:update')")
    public CommonResult<Boolean> updateDept(@Valid @RequestBody SystemDeptSaveReqVO updateReqVO) {
        deptService.updateDept(updateReqVO);
        return success(true);
    }

    /**
     * 删除部门
     *
     * @param id 部门 Id
     * @return 删除部门是否成功
     */
    @DeleteMapping("delete")
    @Operation(summary = "删除部门")
    @Parameter(name = "id", description = "部门 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:dept:delete')")
    public CommonResult<Boolean> deleteDept(@RequestParam("id") Long id) {
        deptService.deleteDept(id);
        return success(true);
    }

    /**
     * 批量删除部门
     *
     * @param ids 部门 Id 列表
     * @return 批量删除是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除部门")
    @Parameter(name = "ids", description = "部门 Id 列表", required = true)
    @PreAuthorize("@ss.hasPermission('system:dept:delete')")
    public CommonResult<Boolean> deleteDeptList(@RequestParam("ids") List<Long> ids) {
        deptService.deleteDeptList(ids, getLoginUserId());
        return success(true);
    }

    /**
     * 获取部门列表
     *
     * @param reqVO 获取部门列表请求
     * @return 部门列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取部门列表")
    @PreAuthorize("@ss.hasPermission('system:dept:query')")
    public CommonResult<List<SystemDeptRespVO>> getDeptList(SystemDeptListReqVO reqVO) {
        List<SystemDeptDO> list = deptService.getDeptList(reqVO);
        return success(BeanUtils.toBean(list, SystemDeptRespVO.class));
    }

    /**
     * 获取部门精简信息列表
     *
     * @return 部门精简信息列表
     */
    @GetMapping(value = {"/list-all-simple", "/simple-list"})
    @Operation(summary = "获取部门精简信息列表", description = "只包含被开启的部门，主要用于前端的下拉选项")
    public CommonResult<List<SystemDeptSimpleRespVO>> getSimpleDeptList() {
        List<SystemDeptDO> list = deptService.getDeptList(new SystemDeptListReqVO().setStatus(CommonStatusEnum.ENABLE.getStatus()));
        return success(BeanUtils.toBean(list, SystemDeptSimpleRespVO.class));
    }

    /**
     * 获取部门信息
     *
     * @param id 部门 Id
     * @return 部门信息
     */
    @GetMapping("/get")
    @Operation(summary = "获取部门信息")
    @Parameter(name = "id", description = "部门 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:dept:query')")
    public CommonResult<SystemDeptRespVO> getDept(@RequestParam("id") Long id) {
        SystemDeptDO dept = deptService.getDept(id);
        return success(BeanUtils.toBean(dept, SystemDeptRespVO.class));
    }
}
