package com.frank.cloud.module.bpm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.ProcessExpressionDO;
import com.frank.cloud.module.bpm.entity.vo.ProcessExpressionPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessExpressionRespVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessExpressionSaveReqVO;
import com.frank.cloud.module.bpm.service.ProcessExpressionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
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

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - BPM 流程表达式")
@RestController
@RequestMapping("/bpm/process-expression")
@Validated
public class ProcessExpressionController {

    @Resource
    private ProcessExpressionService processExpressionService;

    /**
     * 创建流程表达式
     *
     * @param createReqVO 创建流程表达式请求
     * @return 流程表达式 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建流程表达式")
    @PreAuthorize("@ss.hasPermission('bpm:process-expression:create')")
    public CommonResult<Long> createProcessExpression(@Valid @RequestBody ProcessExpressionSaveReqVO createReqVO) {
        return success(processExpressionService.createProcessExpression(createReqVO));
    }

    /**
     * 更新流程表达式
     *
     * @param updateReqVO 更新流程表达式请求
     * @return 更新流程表达式是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新流程表达式")
    @PreAuthorize("@ss.hasPermission('bpm:process-expression:update')")
    public CommonResult<Boolean> updateProcessExpression(@Valid @RequestBody ProcessExpressionSaveReqVO updateReqVO) {
        processExpressionService.updateProcessExpression(updateReqVO);
        return success(true);
    }

    /**
     * 删除流程表达式
     *
     * @param id 流程表达式 Id
     * @return 删除流程表达式是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除流程表达式")
    @Parameter(name = "id", description = "流程表达式 Id", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:process-expression:delete')")
    public CommonResult<Boolean> deleteProcessExpression(@RequestParam("id") Long id) {
        processExpressionService.deleteProcessExpression(id);
        return success(true);
    }

    /**
     * 获取流程表达式
     *
     * @param id 流程表达式 Id
     * @return 流程表达式
     */
    @GetMapping("/get")
    @Operation(summary = "获取流程表达式")
    @Parameter(name = "id", description = "流程表达式 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('bpm:process-expression:query')")
    public CommonResult<ProcessExpressionRespVO> getProcessExpression(@RequestParam("id") Long id) {
        ProcessExpressionDO processExpression = processExpressionService.getProcessExpression(id);
        return success(BeanUtils.toBean(processExpression, ProcessExpressionRespVO.class));
    }

    /**
     * 获取流程表达式分页列表
     *
     * @param pageReqVO 流程表达式分页请求
     * @return 流程表达式分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取流程表达式分页列表")
    @PreAuthorize("@ss.hasPermission('bpm:process-expression:query')")
    public CommonResult<PageResult<ProcessExpressionRespVO>> getProcessExpressionPage(@Valid ProcessExpressionPageReqVO pageReqVO) {
        PageResult<ProcessExpressionDO> pageResult = processExpressionService.getProcessExpressionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProcessExpressionRespVO.class));
    }
}
