package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemNotifyMessageDO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyMessageMyPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyMessagePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemNotifyMessageRespVO;
import com.frank.cloud.module.system.service.SystemNotifyMessageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@RestController
@RequestMapping("/system/notify-message")
@Validated
public class SystemNotifyMessageController {

    @Resource
    private SystemNotifyMessageService notifyMessageService;

    /**
     * 获取站内信
     *
     * @param id 站内信 Id
     * @return 站内信
     */
    @GetMapping("/get")
    @Operation(summary = "获取站内信")
    @Parameter(name = "id", description = "站内信 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:notify-message:query')")
    public CommonResult<SystemNotifyMessageRespVO> getNotifyMessage(@RequestParam("id") Long id) {
        SystemNotifyMessageDO message = notifyMessageService.getNotifyMessage(id);
        return success(BeanUtils.toBean(message, SystemNotifyMessageRespVO.class));
    }

    /**
     * 获取站内信分页列表
     *
     * @param pageVO 站内信分页请求
     * @return 站内信分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取站内信分页列表")
    @PreAuthorize("@ss.hasPermission('system:notify-message:query')")
    public CommonResult<PageResult<SystemNotifyMessageRespVO>> getNotifyMessagePage(@Valid SystemNotifyMessagePageReqVO pageVO) {
        PageResult<SystemNotifyMessageDO> pageResult = notifyMessageService.getNotifyMessagePage(pageVO);
        return success(BeanUtils.toBean(pageResult, SystemNotifyMessageRespVO.class));
    }

    /**
     * 获取我的站内信分页列表
     *
     * @param pageVO 我的站内信分页请求
     * @return 我的站内信分页列表
     */
    @GetMapping("/my-page")
    @Operation(summary = "获取我的站内信分页列表")
    public CommonResult<PageResult<SystemNotifyMessageRespVO>> getMyMyNotifyMessagePage(@Valid SystemNotifyMessageMyPageReqVO pageVO) {
        PageResult<SystemNotifyMessageDO> pageResult = notifyMessageService.getMyMyNotifyMessagePage(pageVO, getLoginUserId(), UserTypeEnum.ADMIN.getValue());
        return success(BeanUtils.toBean(pageResult, SystemNotifyMessageRespVO.class));
    }

    /**
     * 标记站内信为已读
     *
     * @param ids 站内信 Ids
     * @return 标记站内信为已读是否成功
     */
    @PutMapping("/update-read")
    @Operation(summary = "标记站内信为已读")
    @Parameter(name = "ids", description = "站内信 Ids", required = true, example = "1024,2048")
    public CommonResult<Boolean> updateNotifyMessageRead(@RequestParam("ids") List<Long> ids) {
        notifyMessageService.updateNotifyMessageRead(ids, getLoginUserId(), UserTypeEnum.ADMIN.getValue());
        return success(Boolean.TRUE);
    }

    /**
     * 标记所有站内信为已读
     *
     * @return 标记所有站内信为已读是否成功
     */
    @PutMapping("/update-all-read")
    @Operation(summary = "标记所有站内信为已读")
    public CommonResult<Boolean> updateAllNotifyMessageRead() {
        notifyMessageService.updateAllNotifyMessageRead(getLoginUserId(), UserTypeEnum.ADMIN.getValue());
        return success(Boolean.TRUE);
    }

    /**
     * 获取当前用户的最新站内信列表
     *
     * @param size 站内信数量
     * @return 站内信列表
     */
    @GetMapping("/get-unread-list")
    @Operation(summary = "获取当前用户的最新站内信列表，默认 10 条")
    @Parameter(name = "size", description = "站内信数量", example = "10")
    public CommonResult<List<SystemNotifyMessageRespVO>> getUnreadNotifyMessageList(@RequestParam(name = "size", defaultValue = "10") Integer size) {
        List<SystemNotifyMessageDO> list = notifyMessageService.getUnreadNotifyMessageList(getLoginUserId(), UserTypeEnum.ADMIN.getValue(), size);
        return success(BeanUtils.toBean(list, SystemNotifyMessageRespVO.class));
    }

    /**
     * 获取当前用户的未读站内信数量
     *
     * @return 当前用户的未读站内信数量
     */
    @GetMapping("/get-unread-count")
    @Operation(summary = "获取当前用户的未读站内信数量")
    @ApiAccessLog(enable = false) // 由于前端会不断轮询该接口，记录日志没有意义
    public CommonResult<Long> getUnreadNotifyMessageCount() {
        return success(notifyMessageService.getUnreadNotifyMessageCount(getLoginUserId(), UserTypeEnum.ADMIN.getValue()));
    }
}
