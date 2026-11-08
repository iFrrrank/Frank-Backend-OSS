package com.frank.cloud.module.fms.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.Valid;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

@Schema(description = "管理后台 - FMS 初始余额保存 Request VO")
@Data
@Accessors(chain = true)
public class FmsInitialBalanceSaveReqVO {

    @Schema(description = "账套 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "账套 Id 不能为空")
    private Long accountSetId;

    @Schema(description = "科目余额数组", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotEmpty(message = "科目余额不能为空")
    private List<Balance> balances;

    @Data
@Accessors(chain = true)
    public static class Balance extends Amounts {

        @Schema(description = "科目 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
        @NotNull(message = "科目 Id不能为空")
        private Long subjectId;

        @Schema(description = "辅助核算余额数组")
        @Valid
        private List<AssistBalance> assistBalances;
    }

    @Data
@Accessors(chain = true)
    public static class AssistBalance extends Amounts {

        @Schema(description = "辅助核算项目编号数组", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotEmpty(message = "辅助核算项目不能为空")
        private List<Long> auxiliaryItemIds;
    }

    @Data
@Accessors(chain = true)
    public static class Amounts {

        @Schema(description = "期初金额", example = "1000.00")
        @DecimalMin(value = "0", message = "期初金额不能小于 0")
        private BigDecimal openingAmount;

        @Schema(description = "期初数量", example = "10.0000")
        @DecimalMin(value = "0", message = "期初数量不能小于 0")
        private BigDecimal openingQuantity;

        @Schema(description = "本年累计借方金额", example = "100.00")
        @DecimalMin(value = "0", message = "本年累计借方金额不能小于 0")
        private BigDecimal yearDebitAmount;

        @Schema(description = "本年累计借方数量", example = "1.0000")
        @DecimalMin(value = "0", message = "本年累计借方数量不能小于 0")
        private BigDecimal yearDebitQuantity;

        @Schema(description = "本年累计贷方金额", example = "50.00")
        @DecimalMin(value = "0", message = "本年累计贷方金额不能小于 0")
        private BigDecimal yearCreditAmount;

        @Schema(description = "本年累计贷方数量", example = "1.0000")
        @DecimalMin(value = "0", message = "本年累计贷方数量不能小于 0")
        private BigDecimal yearCreditQuantity;

        @Schema(description = "年初金额", example = "950.00")
        @DecimalMin(value = "0", message = "年初金额不能小于 0")
        private BigDecimal yearOpeningAmount;

        @Schema(description = "年初数量", example = "10.0000")
        @DecimalMin(value = "0", message = "年初数量不能小于 0")
        private BigDecimal yearOpeningQuantity;

        @Schema(description = "实际损益发生额", example = "0.00")
        @DecimalMin(value = "0", message = "实际损益发生额不能小于 0")
        private BigDecimal profitLossAmount;

        @Schema(description = "实际损益发生数量", example = "1.0000")
        @DecimalMin(value = "0", message = "实际损益发生数量不能小于 0")
        private BigDecimal profitLossQuantity;
    }
}
