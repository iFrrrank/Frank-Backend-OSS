package com.frank.cloud.module.crm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.OperateLogApi;
import com.frank.cloud.module.api.dto.OperateLogPageReqDTO;
import com.frank.cloud.module.constants.LogRecordConstants;
import com.frank.cloud.module.crm.entity.vo.CrmOperateLogPageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmOperateLogRespVO;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_BUSINESS_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CLUE_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTACT_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CONTRACT_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_CUSTOMER_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_PRODUCT_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_RECEIVABLE_PLAN_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.CRM_RECEIVABLE_TYPE;

@Tag(name = "管理后台 - CRM 操作日志")
@RestController
@RequestMapping("/crm/operate-log")
@Validated
public class CrmOperateLogController {

    /**
     * {@link CrmBizTypeEnum} 与 {@link LogRecordConstants} 的映射关系
     */
    private static final Map<Integer, String> BIZ_TYPE_MAP = new HashMap<>();

    static {
        BIZ_TYPE_MAP.put(CrmBizTypeEnum.CRM_CLUE.getType(), CRM_CLUE_TYPE);
        BIZ_TYPE_MAP.put(CrmBizTypeEnum.CRM_CUSTOMER.getType(), CRM_CUSTOMER_TYPE);
        BIZ_TYPE_MAP.put(CrmBizTypeEnum.CRM_CONTACT.getType(), CRM_CONTACT_TYPE);
        BIZ_TYPE_MAP.put(CrmBizTypeEnum.CRM_BUSINESS.getType(), CRM_BUSINESS_TYPE);
        BIZ_TYPE_MAP.put(CrmBizTypeEnum.CRM_CONTRACT.getType(), CRM_CONTRACT_TYPE);
        BIZ_TYPE_MAP.put(CrmBizTypeEnum.CRM_PRODUCT.getType(), CRM_PRODUCT_TYPE);
        BIZ_TYPE_MAP.put(CrmBizTypeEnum.CRM_RECEIVABLE.getType(), CRM_RECEIVABLE_TYPE);
        BIZ_TYPE_MAP.put(CrmBizTypeEnum.CRM_RECEIVABLE_PLAN.getType(), CRM_RECEIVABLE_PLAN_TYPE);
    }

    @Resource
    private OperateLogApi operateLogApi;

    /**
     * 获取操作日志分页列表
     *
     * @param pageReqVO 操作日志分页请求
     * @return 操作日志分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取操作日志分页列表")
    public CommonResult<PageResult<CrmOperateLogRespVO>> getCustomerOperateLog(@Valid CrmOperateLogPageReqVO pageReqVO) {
        OperateLogPageReqDTO reqDTO = new OperateLogPageReqDTO();
        // 默认不分页，需要分页需注释
        reqDTO.setPageSize(PAGE_SIZE_NONE);
        reqDTO.setType(BIZ_TYPE_MAP.get(pageReqVO.getBizType())).setBizId(pageReqVO.getBizId());
        return success(BeanUtils.toBean(operateLogApi.getOperateLogPage(reqDTO).getCheckedData(), CrmOperateLogRespVO.class));
    }
}
