package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.system.entity.SystemSmsTemplateDO;
import com.frank.cloud.module.system.entity.vo.SystemSmsTemplatePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemSmsTemplateRespVO;
import com.frank.cloud.module.system.entity.vo.SystemSmsTemplateSaveReqVO;
import com.frank.cloud.module.system.entity.vo.SystemSmsTemplateSendReqVO;
import com.frank.cloud.module.system.service.SystemSmsSendService;
import com.frank.cloud.module.system.service.SystemSmsTemplateService;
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
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/system/sms-template")
@Validated
public class SystemSmsTemplateController {

    @Resource
    private SystemSmsTemplateService smsTemplateService;

    @Resource
    private SystemSmsSendService smsSendService;

    /**
     * 创建短信模板
     *
     * @param createReqVO 创建短信模板请求
     * @return 短信模板 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建短信模板")
    @PreAuthorize("@ss.hasPermission('system:sms-template:create')")
    public CommonResult<Long> createSmsTemplate(@Valid @RequestBody SystemSmsTemplateSaveReqVO createReqVO) {
        return success(smsTemplateService.createSmsTemplate(createReqVO));
    }

    /**
     * 更新短信模板
     *
     * @param updateReqVO 更新短信模板请求
     * @return 更新短信模板是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新短信模板")
    @PreAuthorize("@ss.hasPermission('system:sms-template:update')")
    public CommonResult<Boolean> updateSmsTemplate(@Valid @RequestBody SystemSmsTemplateSaveReqVO updateReqVO) {
        smsTemplateService.updateSmsTemplate(updateReqVO);
        return success(true);
    }

    /**
     * 删除短信模板
     *
     * @param id 短信模板 Id
     * @return 删除短信模板是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除短信模板")
    @Parameter(name = "id", description = "短信模板 Id", required = true)
    @PreAuthorize("@ss.hasPermission('system:sms-template:delete')")
    public CommonResult<Boolean> deleteSmsTemplate(@RequestParam("id") Long id) {
        smsTemplateService.deleteSmsTemplate(id);
        return success(true);
    }

    /**
     * 批量删除短信模板
     *
     * @param ids 短信模板 Ids
     * @return 删除短信模板是否成功
     */
    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "短信模板 Ids", required = true)
    @Operation(summary = "批量删除短信模板")
    @PreAuthorize("@ss.hasPermission('system:sms-template:delete')")
    public CommonResult<Boolean> deleteSmsTemplateList(@RequestParam("ids") List<Long> ids) {
        smsTemplateService.deleteSmsTemplateList(ids);
        return success(true);
    }

    /**
     * 获取短信模板
     *
     * @param id 短信模板 Id
     * @return 短信模板
     */
    @GetMapping("/get")
    @Operation(summary = "获取短信模板")
    @Parameter(name = "id", description = "短信模板 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:sms-template:query')")
    public CommonResult<SystemSmsTemplateRespVO> getSmsTemplate(@RequestParam("id") Long id) {
        SystemSmsTemplateDO template = smsTemplateService.getSmsTemplate(id);
        return success(BeanUtils.toBean(template, SystemSmsTemplateRespVO.class));
    }

    /**
     * 获取短信模板分页列表
     *
     * @param pageVO 分页请求
     * @return 短信模板分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取短信模板分页列表")
    @PreAuthorize("@ss.hasPermission('system:sms-template:query')")
    public CommonResult<PageResult<SystemSmsTemplateRespVO>> getSmsTemplatePage(@Valid SystemSmsTemplatePageReqVO pageVO) {
        PageResult<SystemSmsTemplateDO> pageResult = smsTemplateService.getSmsTemplatePage(pageVO);
        return success(BeanUtils.toBean(pageResult, SystemSmsTemplateRespVO.class));
    }

    /**
     * 导出短信模板
     *
     * @param exportReqVO 导出短信模板请求
     * @param response    HttpServletResponse
     * @throws IOException 导出失败，抛出异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出短信模板")
    @PreAuthorize("@ss.hasPermission('system:sms-template:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSmsTemplateExcel(@Valid SystemSmsTemplatePageReqVO exportReqVO, HttpServletResponse response) throws IOException {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SystemSmsTemplateDO> list = smsTemplateService.getSmsTemplatePage(exportReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "短信模板.xls", "数据", SystemSmsTemplateRespVO.class, BeanUtils.toBean(list, SystemSmsTemplateRespVO.class));
    }

    /**
     * 发送短信
     *
     * @param sendReqVO 发送短信请求
     * @return 短信 Id
     */
    @PostMapping("/send-sms")
    @Operation(summary = "发送短信")
    @PreAuthorize("@ss.hasPermission('system:sms-template:send-sms')")
    public CommonResult<Long> sendSms(@Valid @RequestBody SystemSmsTemplateSendReqVO sendReqVO) {
        return success(smsSendService.sendSingleSmsToAdmin(sendReqVO.getMobile(), null, sendReqVO.getTemplateCode(), sendReqVO.getTemplateParams()));
    }
}
