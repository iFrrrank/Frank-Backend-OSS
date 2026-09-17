package com.frank.cloud.module.pay.entity.vo;

import com.frank.cloud.framework.common.enums.UserTypeEnum;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.validation.InEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - 钱包流水分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class PayWalletTransactionPageReqVO extends PageParam {

    @Schema(description = "钱包 Id", example = "1024")
    private Long walletId;

    @Schema(description = "用户 Id", example = "2048")
    private Long userId;

    @Schema(description = "用户类型", example = "1")
    @InEnum(UserTypeEnum.class)
    private Integer userType;
}
