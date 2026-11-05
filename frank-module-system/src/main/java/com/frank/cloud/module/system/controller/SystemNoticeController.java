package com.frank.cloud.module.system.controller;

import cn.hutool.core.lang.Assert;
import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.WebSocketSenderApi;
import com.frank.cloud.module.system.entity.SystemNoticeDO;
import com.frank.cloud.module.system.entity.vo.SystemNoticePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemNoticeRespVO;
import com.frank.cloud.module.system.entity.vo.SystemNoticeSaveReqVO;
import com.frank.cloud.module.system.service.SystemNoticeService;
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
@RequestMapping("/system/notice")
@Validated
public class SystemNoticeController {

    @Resource
    private SystemNoticeService noticeService;

    @Resource
    private WebSocketSenderApi webSocketSenderApi;

    /**
     * 创建通知公告
     *
     * @param createReqVO 创建通知公告请求
     * @return 通知公告 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建通知公告")
    @PreAuthorize("@ss.hasPermission('system:notice:create')")
    public CommonResult<Long> createNotice(@Valid @RequestBody SystemNoticeSaveReqVO createReqVO) {
        Long noticeId = noticeService.createNotice(createReqVO);
        return success(noticeId);
    }

    /**
     * 修改通知公告
     *
     * @param updateReqVO 修改通知公告请求
     * @return 修改通知公告是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改通知公告")
    @PreAuthorize("@ss.hasPermission('system:notice:update')")
    public CommonResult<Boolean> updateNotice(@Valid @RequestBody SystemNoticeSaveReqVO updateReqVO) {
        noticeService.updateNotice(updateReqVO);
        return success(true);
    }

    /**
     * 删除通知公告
     *
     * @param id 通知公告 Id
     * @return 删除通知公告是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除通知公告")
    @Parameter(name = "id", description = "通知公告 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:notice:delete')")
    public CommonResult<Boolean> deleteNotice(@RequestParam("id") Long id) {
        noticeService.deleteNotice(id);
        return success(true);
    }

    /**
     * 批量删除通知公告
     *
     * @param ids 通知公告 Ids
     * @return 批量删除通知公告是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除通知公告")
    @Parameter(name = "ids", description = "通知公告 Ids", required = true)
    @PreAuthorize("@ss.hasPermission('system:notice:delete')")
    public CommonResult<Boolean> deleteNoticeList(@RequestParam("ids") List<Long> ids) {
        noticeService.deleteNoticeList(ids);
        return success(true);
    }

    /**
     * 获取通知公告分页列表
     *
     * @param pageReqVO 通知公告分页请求
     * @return 通知公告分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取通知公告分页列表")
    @PreAuthorize("@ss.hasPermission('system:notice:query')")
    public CommonResult<PageResult<SystemNoticeRespVO>> getNoticePage(@Validated SystemNoticePageReqVO pageReqVO) {
        PageResult<SystemNoticeDO> pageResult = noticeService.getNoticePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SystemNoticeRespVO.class));
    }

    /**
     * 获取通知公告
     *
     * @param id 通知公告 Id
     * @return 通知公告
     */
    @GetMapping("/get")
    @Operation(summary = "获取通知公告")
    @Parameter(name = "id", description = "通知公告 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:notice:query')")
    public CommonResult<SystemNoticeRespVO> getNotice(@RequestParam("id") Long id) {
        SystemNoticeDO notice = noticeService.getNotice(id);
        return success(BeanUtils.toBean(notice, SystemNoticeRespVO.class));
    }

    /**
     * 推送通知公告
     *
     * @param id 通知公告 Id
     * @return 推送通知公告是否成功
     */
    @PostMapping("/push")
    @Operation(summary = "推送通知公告", description = "只发送给 websocket 连接在线的用户")
    @Parameter(name = "id", description = "通知公告 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:notice:update')")
    public CommonResult<Boolean> push(@RequestParam("id") Long id) {
        SystemNoticeDO notice = noticeService.getNotice(id);
        Assert.notNull(notice, "通知公告不能为空");
        // 通过 websocket 推送给在线的用户
        webSocketSenderApi.sendObject(UserTypeEnum.ADMIN.getValue(), "notice-push", notice);
        return success(true);
    }
}
