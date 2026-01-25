package com.frank.cloud.module.crm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.PostApi;
import com.frank.cloud.module.crm.entity.vo.PermissionSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.PermissionUpdateReqVO;
import com.frank.cloud.module.crm.framework.permission.core.annotations.CrmPermission;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Collection;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - CRM 数据权限")
@RestController
@RequestMapping("/crm/permission")
@Validated
public class PermissionController {

    @Resource
    private PermissionService permissionService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DeptApi deptApi;

    @Resource
    private PostApi postApi;

    /**
     * 创建数据权限
     *
     * @param reqVO 创建数据权限请求
     * @return 创建数据权限是否成功
     */
    @PostMapping("/create")
    @Operation(summary = "创建数据权限")
    public CommonResult<Boolean> createPermission(@Valid @RequestBody PermissionSaveReqVO reqVO) {
        permissionService.createPermission(reqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 更新数据权限
     *
     * @param updateReqVO 更新数据权限请求
     * @return 更新数据权限是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新数据权限")
    @CrmPermission(bizTypeValue = "#updateReqVO.bizType", bizId = "#updateReqVO.bizId", level = CrmPermissionLevelEnum.OWNER)
    public CommonResult<Boolean> updatePermission(@Valid @RequestBody PermissionUpdateReqVO updateReqVO) {
        permissionService.updatePermission(updateReqVO);
        return success(true);
    }

    /**
     * 删除数据权限
     *
     * @param ids 数据权限 Ids
     * @return 删除数据权限是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除数据权限")
    @Parameter(name = "ids", description = "数据权限 Ids", required = true, example = "1024")
    public CommonResult<Boolean> deletePermission(@RequestParam("ids") Collection<Long> ids) {
        permissionService.deletePermissionBatch(ids, getLoginUserId());
        return success(true);
    }

    /**
     * 删除自己的数据权限
     *
     * @param id 数据权限 Id
     * @return 删除自己的数据权限是否成功
     */
    @DeleteMapping("/delete-self")
    @Operation(summary = "删除自己的数据权限")
    @Parameter(name = "id", description = "数据权限 Id", required = true, example = "1024")
    public CommonResult<Boolean> deleteSelfPermission(@RequestParam("id") Long id) {
        permissionService.deleteSelfPermission(id, getLoginUserId());
        return success(true);
    }
}
