package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemMailAccountDO;
import com.frank.cloud.module.system.entity.vo.SystemMailAccountPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemMailAccountRespVO;
import com.frank.cloud.module.system.entity.vo.SystemMailAccountSaveReqVO;
import com.frank.cloud.module.system.entity.vo.SystemMailAccountSimpleRespVO;
import com.frank.cloud.module.system.service.SystemMailAccountService;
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

@RestController
@RequestMapping("/system/mail-account")
@Validated
public class SystemMailAccountController {

    @Resource
    private SystemMailAccountService mailAccountService;

    /**
     * 创建邮箱账号
     *
     * @param createReqVO 创建邮箱账号请求
     * @return 邮箱账号 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建邮箱账号")
    @PreAuthorize("@ss.hasPermission('system:mail-account:create')")
    public CommonResult<Long> createMailAccount(@Valid @RequestBody SystemMailAccountSaveReqVO createReqVO) {
        return success(mailAccountService.createMailAccount(createReqVO));
    }

    /**
     * 修改邮箱账号
     *
     * @param updateReqVO 修改邮箱账号请求
     * @return 修改邮箱账号是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改邮箱账号")
    @PreAuthorize("@ss.hasPermission('system:mail-account:update')")
    public CommonResult<Boolean> updateMailAccount(@Valid @RequestBody SystemMailAccountSaveReqVO updateReqVO) {
        mailAccountService.updateMailAccount(updateReqVO);
        return success(true);
    }

    /**
     * 删除邮箱账号
     *
     * @param id 邮箱账号 Id
     * @return 删除邮箱账号是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除邮箱账号")
    @Parameter(name = "id", description = "邮箱账号 Id", required = true)
    @PreAuthorize("@ss.hasPermission('system:mail-account:delete')")
    public CommonResult<Boolean> deleteMailAccount(@RequestParam Long id) {
        mailAccountService.deleteMailAccount(id);
        return success(true);
    }

    /**
     * 批量删除邮箱账号
     *
     * @param ids 邮箱账号 Ids
     * @return 删除邮箱账号是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除邮箱账号")
    @Parameter(name = "ids", description = "邮箱账号 Ids", required = true)
    @PreAuthorize("@ss.hasPermission('system:mail-account:delete')")
    public CommonResult<Boolean> deleteMailAccountList(@RequestParam("ids") List<Long> ids) {
        mailAccountService.deleteMailAccountList(ids);
        return success(true);
    }

    /**
     * 获取邮箱账号
     *
     * @param id 邮箱账号 Id
     * @return 邮箱账号
     */
    @GetMapping("/get")
    @Operation(summary = "获取邮箱账号")
    @Parameter(name = "id", description = "邮箱账号 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:mail-account:query')")
    public CommonResult<SystemMailAccountRespVO> getMailAccount(@RequestParam("id") Long id) {
        SystemMailAccountDO account = mailAccountService.getMailAccount(id);
        return success(BeanUtils.toBean(account, SystemMailAccountRespVO.class));
    }

    /**
     * 获取邮箱账号分页列表
     *
     * @param pageReqVO 分页请求
     * @return 邮箱账号分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取邮箱账号分页列表")
    @PreAuthorize("@ss.hasPermission('system:mail-account:query')")
    public CommonResult<PageResult<SystemMailAccountRespVO>> getMailAccountPage(@Valid SystemMailAccountPageReqVO pageReqVO) {
        PageResult<SystemMailAccountDO> pageResult = mailAccountService.getMailAccountPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SystemMailAccountRespVO.class));
    }

    /**
     * 获取邮箱账号精简列表
     *
     * @return 邮箱账号精简列表
     */
    @GetMapping({"/list-all-simple", "simple-list"})
    @Operation(summary = "获取邮箱账号精简列表")
    public CommonResult<List<SystemMailAccountSimpleRespVO>> getSimpleMailAccountList() {
        List<SystemMailAccountDO> list = mailAccountService.getMailAccountList();
        return success(BeanUtils.toBean(list, SystemMailAccountSimpleRespVO.class));
    }
}
