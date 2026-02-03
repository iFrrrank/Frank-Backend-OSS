package com.frank.cloud.module.erp.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.frank.cloud.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 付款单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpFinancePaymentPageReqVO extends PageParam {

    @Schema(description = "付款单 Id", example = "XS001")
    private String no;

    @Schema(description = "付款时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] paymentTime;

    @Schema(description = "供应商 Id", example = "1724")
    private Long supplierId;

    @Schema(description = "创建者", example = "1024")
    private String creator;

    @Schema(description = "财务人员 Id", example = "2048")
    private String financeUserId;

    @Schema(description = "结算账户 Id", example = "31189")
    private Long accountId;

    @Schema(description = "付款状态", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "这是一个备注")
    private String remark;

    @Schema(description = "业务 Id", example = "1024")
    private String bizNo;
}
