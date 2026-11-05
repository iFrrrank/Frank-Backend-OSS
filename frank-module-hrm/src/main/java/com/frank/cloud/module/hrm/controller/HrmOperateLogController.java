package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.OperateLogApi;
import com.frank.cloud.module.api.dto.OperateLogPageReqDTO;
import com.frank.cloud.module.api.dto.OperateLogRespDTO;
import com.frank.cloud.module.enums.HrmBizTypeEnum;
import com.frank.cloud.module.hrm.entity.vo.HrmOperateLogPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmOperateLogRespVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.HashMap;
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.pojo.PageParam.PAGE_SIZE_NONE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_EMPLOYEE_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_PERFORMANCE_PLAN_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_PERFORMANCE_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_CANDIDATE_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.HRM_RECRUIT_POST_TYPE;

@Tag(name = "管理后台 - HRM 操作日志")
@RestController
@RequestMapping("/hrm/operate-log")
@Validated
public class HrmOperateLogController {

    private static final Map<Integer, String> BIZ_TYPE_MAP = new HashMap<>();

    static {
        BIZ_TYPE_MAP.put(HrmBizTypeEnum.RECRUIT_POST.getType(), HRM_RECRUIT_POST_TYPE);
        BIZ_TYPE_MAP.put(HrmBizTypeEnum.RECRUIT_CANDIDATE.getType(), HRM_RECRUIT_CANDIDATE_TYPE);
        BIZ_TYPE_MAP.put(HrmBizTypeEnum.EMPLOYEE.getType(), HRM_EMPLOYEE_TYPE);
        BIZ_TYPE_MAP.put(HrmBizTypeEnum.PERFORMANCE_ASSESSMENT.getType(), HRM_PERFORMANCE_TYPE);
        BIZ_TYPE_MAP.put(HrmBizTypeEnum.PERFORMANCE_PLAN.getType(), HRM_PERFORMANCE_PLAN_TYPE);
    }

    @Resource
    private OperateLogApi operateLogApi;

    /**
     * 获取操作日志
     *
     * @param pageReqVO 操作日志分页请求
     * @return 操作日志分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取操作日志")
    @PreAuthorize("@ss.hasAnyPermissions('hrm:recruit:post:query', 'hrm:recruit:candidate:query', 'hrm:employee:query', 'hrm:performance:plan:query')")
    public CommonResult<PageResult<HrmOperateLogRespVO>> getOperateLogPage(@Valid HrmOperateLogPageReqVO pageReqVO) {
        OperateLogPageReqDTO reqDTO = new OperateLogPageReqDTO();
        reqDTO.setPageSize(PAGE_SIZE_NONE);
        reqDTO.setType(BIZ_TYPE_MAP.get(pageReqVO.getBizType()));
        reqDTO.setBizId(pageReqVO.getBizId());
        PageResult<OperateLogRespDTO> pageResult = operateLogApi.getOperateLogPage(reqDTO).getCheckedData();
        return success(BeanUtils.toBean(pageResult, HrmOperateLogRespVO.class));
    }
}
