package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.system.entity.vo.NotifyTemplateSaveReqVO;
import com.frank.cloud.module.system.service.NotifyTemplateService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/system/notify-template")
@Validated
public class NotifyTemplateController {

    @Resource
    private NotifyTemplateService notifyTemplateService;

    /**
     * 创建站内信模版
     *
     * @param createReqVO 创建站内信模版请求
     * @return 站内信模版 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建站内信模版")
    @PreAuthorize("@ss.hasPermission('system:notify-template:create')")
    public CommonResult<Long> createNotifyTemplate(@Valid @RequestBody NotifyTemplateSaveReqVO createReqVO) {
        return success(notifyTemplateService.createNotifyTemplate(createReqVO));
    }
}
