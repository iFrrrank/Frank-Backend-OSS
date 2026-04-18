package com.frank.cloud.module.system.api.impl;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.module.api.NotifyMessageSendApi;
import com.frank.cloud.module.api.dto.NotifySendSingleToUserReqDTO;
import com.frank.cloud.module.system.service.SystemNotifySendService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@Validated
public class NotifyMessageSendApiImpl implements NotifyMessageSendApi {

    @Resource
    private SystemNotifySendService notifySendService;

    @Override
    public CommonResult<Long> sendSingleMessageToAdmin(NotifySendSingleToUserReqDTO reqDTO) {
        return success(notifySendService.sendSingleNotifyToAdmin(reqDTO.getUserId(), reqDTO.getTemplateCode(), reqDTO.getTemplateParams()));
    }

    @Override
    public CommonResult<Long> sendSingleMessageToMember(NotifySendSingleToUserReqDTO reqDTO) {
        return success(notifySendService.sendSingleNotifyToMember(reqDTO.getUserId(), reqDTO.getTemplateCode(), reqDTO.getTemplateParams()));
    }
}
