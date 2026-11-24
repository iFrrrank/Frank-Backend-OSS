package com.frank.cloud.module.fms.entity.vo;

import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.FmsVoucherStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@Schema(description = "管理后台 - FMS 凭证审核 Request VO")
@Data
@Accessors(chain = true)
public class FmsVoucherReviewReqVO {

    @Schema(description = "账套 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "账套不能为空")
    private Long accountSetId;

    @Schema(description = "凭证 Id数组", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "凭证 Id不能为空")
    private List<Long> ids;

    @Schema(description = "审核状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "审核状态不能为空")
    @InEnum(FmsVoucherStatusEnum.class)
    private Integer status;
}
