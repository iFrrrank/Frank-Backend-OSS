package com.frank.cloud.module.fms.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - FMS 币别 Response VO")
@Data
@Accessors(chain = true)
public class FmsCurrencyRespVO {

    @Schema(description = "币别 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "账套 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long accountSetId;

    @Schema(description = "币别编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "USD")
    private String code;

    @Schema(description = "币别名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "美元")
    private String name;

    @Schema(description = "汇率", requiredMode = Schema.RequiredMode.REQUIRED, example = "7.120000")
    private BigDecimal exchangeRate;

    @Schema(description = "是否本位币", requiredMode = Schema.RequiredMode.REQUIRED)
    private Boolean standard;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
