package com.frank.cloud.module.bpm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.bpm.entity.ProcessListenerDO;
import com.frank.cloud.module.bpm.entity.vo.ProcessListenerPageReqVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessListenerRespVO;
import com.frank.cloud.module.bpm.entity.vo.ProcessListenerSaveReqVO;
import com.frank.cloud.module.bpm.service.ProcessListenerService;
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

@Tag(name = "管理后台 - BPM 流程监听器")
@RestController
@RequestMapping("/bpm/process-listener")
@Validated
public class ProcessListenerController {

    @Resource
    private ProcessListenerService processListenerService;

    /**
     * 创建流程监听器
     *
     * @param createReqVO 创建流程监听器请求
     * @return 流程监听器 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建流程监听器")
    @PreAuthorize("@ss.hasPermission('bpm:process-listener:create')")
    public CommonResult<Long> createProcessListener(@Valid @RequestBody ProcessListenerSaveReqVO createReqVO) {
        return success(processListenerService.createProcessListener(createReqVO));
    }

    /**
     * 更新流程监听器
     *
     * @param updateReqVO 更新流程监听器请求
     * @return 更新流程监听器是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新流程监听器")
    @PreAuthorize("@ss.hasPermission('bpm:process-listener:update')")
    public CommonResult<Boolean> updateProcessListener(@Valid @RequestBody ProcessListenerSaveReqVO updateReqVO) {
        processListenerService.updateProcessListener(updateReqVO);
        return success(true);
    }

    /**
     * 删除流程监听器
     *
     * @param id 流程监听器 Id
     * @return 删除流程监听器是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除流程监听器")
    @Parameter(name = "id", description = "流程监听器 Id", required = true)
    @PreAuthorize("@ss.hasPermission('bpm:process-listener:delete')")
    public CommonResult<Boolean> deleteProcessListener(@RequestParam("id") Long id) {
        processListenerService.deleteProcessListener(id);
        return success(true);
    }

    /**
     * 获取流程监听器
     *
     * @param id 流程监听器 Id
     * @return 流程监听器
     */
    @GetMapping("/get")
    @Operation(summary = "获取流程监听器")
    @Parameter(name = "id", description = "流程监听器 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('bpm:process-listener:query')")
    public CommonResult<ProcessListenerRespVO> getProcessListener(@RequestParam("id") Long id) {
        ProcessListenerDO processListener = processListenerService.getProcessListener(id);
        return success(BeanUtils.toBean(processListener, ProcessListenerRespVO.class));
    }

    /**
     * 获取流程监听器分页列表
     *
     * @param pageReqVO 流程监听器分页请求
     * @return 流程监听器分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取流程监听器分页列表")
    @PreAuthorize("@ss.hasPermission('bpm:process-listener:query')")
    public CommonResult<PageResult<ProcessListenerRespVO>> getProcessListenerPage(@Valid ProcessListenerPageReqVO pageReqVO) {
        PageResult<ProcessListenerDO> pageResult = processListenerService.getProcessListenerPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProcessListenerRespVO.class));
    }
}
