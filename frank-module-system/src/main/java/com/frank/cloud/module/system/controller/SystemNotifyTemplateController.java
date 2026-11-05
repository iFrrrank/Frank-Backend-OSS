package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemNotifyTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyTemplatePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyTemplateRespVO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyTemplateSaveReqVO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyTemplateSendReqVO;
import com.frank.cloud.module.system.service.SystemNotifySendService;
import com.frank.cloud.module.system.service.SystemNotifyTemplateService;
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
@RequestMapping("/system/notify-template")
@Validated
public class SystemNotifyTemplateController {

    @Resource
    private SystemNotifyTemplateService notifyTemplateService;

    @Resource
    private SystemNotifySendService notifySendService;

    /**
     * 创建站内信模版
     *
     * @param createReqVO 创建站内信模版请求
     * @return 站内信模版 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建站内信模版")
    @PreAuthorize("@ss.hasPermission('system:notify-template:create')")
    public CommonResult<Long> createNotifyTemplate(@Valid @RequestBody SystemNotifyTemplateSaveReqVO createReqVO) {
        return success(notifyTemplateService.createNotifyTemplate(createReqVO));
    }

    /**
     * 更新站内信模版
     *
     * @param updateReqVO 更新站内信模版请求
     * @return 更新站内信模版是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新站内信模版")
    @PreAuthorize("@ss.hasPermission('system:notify-template:update')")
    public CommonResult<Boolean> updateNotifyTemplate(@Valid @RequestBody SystemNotifyTemplateSaveReqVO updateReqVO) {
        notifyTemplateService.updateNotifyTemplate(updateReqVO);
        return success(true);
    }

    /**
     * 删除站内信模版
     *
     * @param id 站内信模版 Id
     * @return 删除站内信模版是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除站内信模版")
    @Parameter(name = "id", description = "站内信模版 Id", required = true)
    @PreAuthorize("@ss.hasPermission('system:notify-template:delete')")
    public CommonResult<Boolean> deleteNotifyTemplate(@RequestParam("id") Long id) {
        notifyTemplateService.deleteNotifyTemplate(id);
        return success(true);
    }

    /**
     * 批量删除站内信模版
     *
     * @param ids 站内信模版 Ids
     * @return 批量删除站内信模版是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除站内信模版")
    @Parameter(name = "ids", description = "站内信模版 Ids", required = true)
    @PreAuthorize("@ss.hasPermission('system:notify-template:delete')")
    public CommonResult<Boolean> deleteNotifyTemplateList(@RequestParam("ids") List<Long> ids) {
        notifyTemplateService.deleteNotifyTemplateList(ids);
        return success(true);
    }

    /**
     * 获取站内信模版
     *
     * @param id 站内信模版 Id
     * @return 站内信模版
     */
    @GetMapping("/get")
    @Operation(summary = "获取站内信模版")
    @Parameter(name = "id", description = "站内信模版 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:notify-template:query')")
    public CommonResult<SystemNotifyTemplateRespVO> getNotifyTemplate(@RequestParam("id") Long id) {
        SystemNotifyTemplateDO template = notifyTemplateService.getNotifyTemplate(id);
        return success(BeanUtils.toBean(template, SystemNotifyTemplateRespVO.class));
    }

    /**
     * 获取站内信模版分页列表
     *
     * @param pageVO 站内信模版分页请求
     * @return 站内信模版分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取站内信模版分页列表")
    @PreAuthorize("@ss.hasPermission('system:notify-template:query')")
    public CommonResult<PageResult<SystemNotifyTemplateRespVO>> getNotifyTemplatePage(@Valid SystemNotifyTemplatePageReqVO pageVO) {
        PageResult<SystemNotifyTemplateDO> pageResult = notifyTemplateService.getNotifyTemplatePage(pageVO);
        return success(BeanUtils.toBean(pageResult, SystemNotifyTemplateRespVO.class));
    }

    /**
     * 发送站内信
     *
     * @param sendReqVO 发送站内信请求
     * @return 发送日志 Id
     */
    @PostMapping("/send-notify")
    @Operation(summary = "发送站内信")
    @PreAuthorize("@ss.hasPermission('system:notify-template:send-notify')")
    public CommonResult<Long> sendNotify(@Valid @RequestBody SystemNotifyTemplateSendReqVO sendReqVO) {
        if (UserTypeEnum.MEMBER.getValue().equals(sendReqVO.getUserType())) {
            return success(notifySendService.sendSingleNotifyToMember(sendReqVO.getUserId(), sendReqVO.getTemplateCode(), sendReqVO.getTemplateParams()));
        } else {
            return success(notifySendService.sendSingleNotifyToAdmin(sendReqVO.getUserId(), sendReqVO.getTemplateCode(), sendReqVO.getTemplateParams()));
        }
    }
}
