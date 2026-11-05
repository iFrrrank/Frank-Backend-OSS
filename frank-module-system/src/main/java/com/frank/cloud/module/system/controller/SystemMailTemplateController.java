package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemMailTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemMailTemplatePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemMailTemplateRespVO;
import com.frank.cloud.module.system.entity.vo.SystemMailTemplateSaveReqVO;
import com.frank.cloud.module.system.entity.vo.SystemMailTemplateSendReqVO;
import com.frank.cloud.module.system.entity.vo.SystemMailTemplateSimpleRespVO;
import com.frank.cloud.module.system.service.SystemMailSendService;
import com.frank.cloud.module.system.service.SystemMailTemplateService;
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
@RequestMapping("/system/mail-template")
@Validated
public class SystemMailTemplateController {

    @Resource
    private SystemMailTemplateService mailTempleService;

    @Resource
    private SystemMailSendService mailSendService;

    /**
     * 创建邮件模版
     *
     * @param createReqVO 创建邮件模版请求
     * @return 邮件模版
     */
    @PostMapping("/create")
    @Operation(summary = "创建邮件模版")
    @PreAuthorize("@ss.hasPermission('system:mail-template:create')")
    public CommonResult<Long> createMailTemplate(@Valid @RequestBody SystemMailTemplateSaveReqVO createReqVO) {
        return success(mailTempleService.createMailTemplate(createReqVO));
    }

    /**
     * 修改邮件模版
     *
     * @param updateReqVO 修改邮件模版请求
     * @return 修改邮件模版是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改邮件模版")
    @PreAuthorize("@ss.hasPermission('system:mail-template:update')")
    public CommonResult<Boolean> updateMailTemplate(@Valid @RequestBody SystemMailTemplateSaveReqVO updateReqVO) {
        mailTempleService.updateMailTemplate(updateReqVO);
        return success(true);
    }

    /**
     * 删除邮件模板
     *
     * @param id 邮件模板 Id
     * @return 删除邮件模板是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除邮件模版")
    @Parameter(name = "id", description = "邮件模版 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:mail-template:delete')")
    public CommonResult<Boolean> deleteMailTemplate(@RequestParam("id") Long id) {
        mailTempleService.deleteMailTemplate(id);
        return success(true);
    }

    /**
     * 批量删除邮件模版
     *
     * @param ids 邮件模版 Ids
     * @return 删除邮件模版是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除邮件模版")
    @Parameter(name = "ids", description = "邮件模版 Ids", required = true)
    @PreAuthorize("@ss.hasPermission('system:mail-template:delete')")
    public CommonResult<Boolean> deleteMailTemplateList(@RequestParam("ids") List<Long> ids) {
        mailTempleService.deleteMailTemplateList(ids);
        return success(true);
    }

    /**
     * 获取邮件模版
     *
     * @param id 邮件模版 Id
     * @return 邮件模版
     */
    @GetMapping("/get")
    @Operation(summary = "获取邮件模版")
    @Parameter(name = "id", description = "邮件模版 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:mail-template:query')")
    public CommonResult<SystemMailTemplateRespVO> getMailTemplate(@RequestParam("id") Long id) {
        SystemMailTemplateDO template = mailTempleService.getMailTemplate(id);
        return success(BeanUtils.toBean(template, SystemMailTemplateRespVO.class));
    }

    /**
     * 获取邮件模版分页列表
     *
     * @param pageReqVO 邮件模版分页请求
     * @return 邮件模版分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取邮件模版分页列表")
    @PreAuthorize("@ss.hasPermission('system:mail-template:query')")
    public CommonResult<PageResult<SystemMailTemplateRespVO>> getMailTemplatePage(@Valid SystemMailTemplatePageReqVO pageReqVO) {
        PageResult<SystemMailTemplateDO> pageResult = mailTempleService.getMailTemplatePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SystemMailTemplateRespVO.class));
    }

    /**
     * 获取邮件模版精简列表
     *
     * @return 邮件模版精简列表
     */
    @GetMapping({"/list-all-simple", "simple-list"})
    @Operation(summary = "获取邮件模版精简列表")
    public CommonResult<List<SystemMailTemplateSimpleRespVO>> getSimpleTemplateList() {
        List<SystemMailTemplateDO> list = mailTempleService.getMailTemplateListByStatus(CommonStatusEnum.ENABLE.getStatus());
        return success(BeanUtils.toBean(list, SystemMailTemplateSimpleRespVO.class));
    }

    /**
     * 发送邮件
     *
     * @param sendReqVO 发送邮件请求
     * @return 发送邮件日志 Id
     */
    @PostMapping("/send-mail")
    @Operation(summary = "发送邮件")
    @PreAuthorize("@ss.hasPermission('system:mail-template:send-mail')")
    public CommonResult<Long> sendMail(@Valid @RequestBody SystemMailTemplateSendReqVO sendReqVO) {
        return success(mailSendService.sendSingleMailToAdmin(sendReqVO.getMail(), getLoginUserId(), sendReqVO.getTemplateCode(), sendReqVO.getTemplateParams()));
    }
}
