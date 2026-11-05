package com.frank.cloud.module.system.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.enums.SexEnum;
import com.frank.cloud.module.system.entity.SystemDeptDO;
import com.frank.cloud.module.system.entity.SystemUserDO;
import com.frank.cloud.module.system.entity.convert.SystemUserConvert;
import com.frank.cloud.module.system.entity.vo.SystemUserImportExcelVO;
import com.frank.cloud.module.system.entity.vo.SystemUserImportRespVO;
import com.frank.cloud.module.system.entity.vo.SystemUserPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemUserRespVO;
import com.frank.cloud.module.system.entity.vo.SystemUserSaveReqVO;
import com.frank.cloud.module.system.entity.vo.SystemUserSimpleRespVO;
import com.frank.cloud.module.system.entity.vo.SystemUserUpdatePasswordReqVO;
import com.frank.cloud.module.system.entity.vo.SystemUserUpdateStatusReqVO;
import com.frank.cloud.module.system.service.SystemDeptService;
import com.frank.cloud.module.system.service.SystemUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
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
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@RestController
@RequestMapping("/system/user")
@Validated
public class SystemUserController {

    @Resource
    private SystemUserService userService;

    @Resource
    private SystemDeptService deptService;

    /**
     * 新增用户
     *
     * @param reqVO 创建用户请求
     * @return 用户 Id
     */
    @PostMapping("/create")
    @Operation(summary = "新增用户")
    @PreAuthorize("@ss.hasPermission('system:user:create')")
    public CommonResult<Long> createUser(@Valid @RequestBody SystemUserSaveReqVO reqVO) {
        Long id = userService.createUser(reqVO);
        return success(id);
    }

    /**
     * 修改用户
     *
     * @param reqVO 修改用户请求
     * @return 修改是否成功
     */
    @PutMapping("update")
    @Operation(summary = "修改用户")
    @PreAuthorize("@ss.hasPermission('system:user:update')")
    public CommonResult<Boolean> updateUser(@Valid @RequestBody SystemUserSaveReqVO reqVO) {
        userService.updateUser(reqVO);
        return success(true);
    }

    /**
     * 删除用户
     *
     * @param id 用户 Id
     * @return 删除用户是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除用户")
    @Parameter(name = "id", description = "用户 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:user:delete')")
    public CommonResult<Boolean> deleteUser(@RequestParam("id") Long id) {
        userService.deleteUser(id);
        return success(true);
    }

    /**
     * 批量删除用户
     *
     * @param ids 用户 Id 列表
     * @return 批量删除是否成功
     */
    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "用户 Id 列表", required = true)
    @Operation(summary = "批量删除用户")
    @PreAuthorize("@ss.hasPermission('system:user:delete')")
    public CommonResult<Boolean> deleteUserList(@RequestParam("ids") List<Long> ids) {
        userService.deleteUserList(ids);
        return success(true);
    }

    /**
     * 重置用户密码
     *
     * @param reqVO 重置用户密码请求
     * @return 重置用户密码是否成功
     */
    @PutMapping("/update-password")
    @Operation(summary = "重置用户密码")
    @PreAuthorize("@ss.hasPermission('system:user:update-password')")
    public CommonResult<Boolean> updateUserPassword(@Valid @RequestBody SystemUserUpdatePasswordReqVO reqVO) {
        userService.updateUserPassword(reqVO.getId(), reqVO.getPassword());
        return success(true);
    }

    /**
     * 修改用户状态
     *
     * @param reqVO 修改用户状态请求
     * @return 修改用户状态是否成功
     */
    @PutMapping("/update-status")
    @Operation(summary = "修改用户状态")
    @PreAuthorize("@ss.hasPermission('system:user:update')")
    public CommonResult<Boolean> updateUserStatus(@Valid @RequestBody SystemUserUpdateStatusReqVO reqVO) {
        userService.updateUserStatus(reqVO.getId(), reqVO.getStatus());
        return success(true);
    }

    /**
     * 获取用户分页列表
     *
     * @param pageReqVO 用户分页列表请求
     * @return 用户分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取用户分页列表")
    @PreAuthorize("@ss.hasAnyPermissions('system:user:list', 'system:user:query')")
    public CommonResult<PageResult<SystemUserRespVO>> getUserPage(@Valid SystemUserPageReqVO pageReqVO) {
        // 获取用户分页列表
        PageResult<SystemUserDO> pageResult = userService.getUserPage(pageReqVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(new PageResult<>(pageResult.getTotal()));
        }
        // 拼接数据
        Map<Long, SystemDeptDO> deptMap = deptService.getDeptMap(convertList(pageResult.getList(), SystemUserDO::getDeptId));
        return success(new PageResult<>(SystemUserConvert.INSTANCE.convertList(pageResult.getList(), deptMap), pageResult.getTotal()));
    }

    /**
     * 获取用户精简信息列表
     *
     * @param deptId 部门 Id
     * @return 用户精简信息列表
     */
    @GetMapping({"/list-all-simple", "/simple-list"})
    @Operation(summary = "获取用户精简信息列表", description = "只包含被开启的用户，主要用于前端的下拉选项")
    public CommonResult<List<SystemUserSimpleRespVO>> getSimpleUserList(@RequestParam(value = "deptId", required = false) Long deptId) {
        List<SystemUserDO> list = userService.getUserListByStatus(CommonStatusEnum.ENABLE.getStatus(), deptId);
        // 拼接数据
        Map<Long, SystemDeptDO> deptMap = deptService.getDeptMap(convertList(list, SystemUserDO::getDeptId));
        return success(SystemUserConvert.INSTANCE.convertSimpleList(list, deptMap));
    }

    /**
     * 根据用户昵称模糊查询用户列表
     *
     * @param nickname 用户昵称
     * @return 用户精简信息列表
     */
    @GetMapping("/list-by-nickname")
    @Operation(summary = "根据用户昵称模糊查询用户列表")
    @Parameter(name = "nickname", description = "用户昵称", required = true, example = "Frank")
    public CommonResult<List<SystemUserSimpleRespVO>> getSimpleUserListByNickname(@RequestParam("nickname") String nickname) {
        List<SystemUserDO> list = userService.getUserListByNickname(nickname);
        Map<Long, SystemDeptDO> deptMap = deptService.getDeptMap(convertList(list, SystemUserDO::getDeptId));
        return success(SystemUserConvert.INSTANCE.convertSimpleList(list, deptMap));
    }

    /**
     * 获取用户列表
     *
     * @param ids 用户 Ids
     * @return 用户列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取用户列表")
    @Parameter(name = "ids", description = "用户 Ids", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('system:user:query')")
    public CommonResult<List<SystemUserRespVO>> getUserList(@RequestParam("ids") List<Long> ids) {
        List<SystemUserDO> list = userService.getUserList(ids);
        Map<Long, SystemDeptDO> deptMap = deptService.getDeptMap(convertList(list, SystemUserDO::getDeptId));
        return success(SystemUserConvert.INSTANCE.convertList(list, deptMap));
    }

    /**
     * 获取用户详情
     *
     * @param id 用户 Id
     * @return 用户详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取用户详情")
    @Parameter(name = "id", description = "用户 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:user:query')")
    public CommonResult<SystemUserRespVO> getUser(@RequestParam("id") Long id) {
        SystemUserDO user = userService.getUser(id);
        if (user == null) {
            return success(null);
        }
        // 拼接数据
        SystemDeptDO dept = deptService.getDept(user.getDeptId());
        return success(SystemUserConvert.INSTANCE.convert(user, dept));
    }

    /**
     * 获取用户精简信息
     *
     * @param id 用户 Id
     * @return 用户精简信息
     */
    @GetMapping("/get-simple")
    @Operation(summary = "获取用户精简信息", description = "无需权限，主要用于前端回显用户信息")
    @Parameter(name = "id", description = "用户 Id", required = true, example = "1024")
    public CommonResult<SystemUserSimpleRespVO> getSimpleUser(@RequestParam("id") Long id) {
        SystemUserDO user = userService.getUser(id);
        if (user == null) {
            return success(null);
        }
        SystemDeptDO dept = deptService.getDept(user.getDeptId());
        return success(SystemUserConvert.INSTANCE.convertSimpleList(Collections.singletonList(user),
                dept != null ? Collections.singletonMap(dept.getId(), dept) : Collections.emptyMap()).get(0));
    }

    /**
     * 导出用户
     *
     * @param exportReqVO 导出用户请求
     * @param response    HttpServletResponse
     * @throws IOException IOException
     */
    @GetMapping({"/export", "/export-excel"})
    @Operation(summary = "导出用户")
    @PreAuthorize("@ss.hasPermission('system:user:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportUserList(@Validated SystemUserPageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SystemUserDO> list = userService.getUserPage(exportReqVO).getList();
        // 输出 Excel
        Map<Long, SystemDeptDO> deptMap = deptService.getDeptMap(convertList(list, SystemUserDO::getDeptId));
        ExcelUtils.write(response, "用户数据.xlsx", "数据", SystemUserRespVO.class, SystemUserConvert.INSTANCE.convertList(list, deptMap));
    }

    /**
     * 获取导入用户模板
     *
     * @param response HttpServletResponse
     * @throws IOException IOException
     */
    @GetMapping("/get-import-template")
    @Operation(summary = "获取导入用户模板")
    public void importTemplate(HttpServletResponse response) throws IOException {
        // 手动创建导出
        List<SystemUserImportExcelVO> list = Arrays.asList(
                SystemUserImportExcelVO.builder().username("Frank").deptId(1L).email("frank@frank.tech.cn").mobile("18899997777")
                        .nickname("Frank").status(CommonStatusEnum.ENABLE.getStatus()).sex(SexEnum.MALE.getSex()).build(),
                SystemUserImportExcelVO.builder().username("Frank").deptId(2L).email("frank@frank.tech.cn").mobile("18899997777")
                        .nickname("Frank").status(CommonStatusEnum.DISABLE.getStatus()).sex(SexEnum.FEMALE.getSex()).build()
        );
        // 输出
        ExcelUtils.write(response, "用户导入模板.xls", "用户列表", SystemUserImportExcelVO.class, list);
    }

    /**
     * 导入用户
     *
     * @param file          导入用户 Excel 文件
     * @param updateSupport 是否支持更新
     * @return 用户导入详情
     * @throws Exception Exception
     */
    @PostMapping("/import")
    @Operation(summary = "导入用户")
    @Parameters({
            @Parameter(name = "file", description = "Excel 文件", required = true),
            @Parameter(name = "updateSupport", description = "是否支持更新，默认为 false", example = "true")
    })
    @PreAuthorize("@ss.hasPermission('system:user:import')")
    public CommonResult<SystemUserImportRespVO> importExcel(@RequestParam("file") MultipartFile file,
            @RequestParam(value = "updateSupport", required = false, defaultValue = "false") Boolean updateSupport) throws Exception {
        List<SystemUserImportExcelVO> list = ExcelUtils.read(file, SystemUserImportExcelVO.class);
        return success(userService.importUserList(list, updateSupport));
    }
}
