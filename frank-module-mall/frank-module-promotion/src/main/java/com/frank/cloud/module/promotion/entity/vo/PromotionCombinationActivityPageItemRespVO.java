package com.frank.cloud.module.promotion.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 拼团活动的分页项 Response VO")
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PromotionCombinationActivityPageItemRespVO extends PromotionCombinationActivityBaseVO {

    @Schema(description = "拼团活动 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "拼团活动状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    private Integer status;

    @Schema(description = "拼团商品", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<PromotionCombinationProductRespVO> products;

    // 从 SPU 的 name 读取
    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "618大促")
    private String spuName;

    // 从 SPU 的 picUrl 读取
    @Schema(description = "商品主图", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.frank.tech.cn/xxx.png")
    private String picUrl;

    // 从 SPU 的 marketPrice 读取
    @Schema(description = "商品市场价，单位：分", requiredMode = Schema.RequiredMode.REQUIRED, example = "50")
    private Integer marketPrice;

    @Schema(description = "开团组数", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    private Integer groupCount;

    @Schema(description = "成团组数", requiredMode = Schema.RequiredMode.REQUIRED, example = "20")
    private Integer groupSuccessCount;

    @Schema(description = "购买次数", requiredMode = Schema.RequiredMode.REQUIRED, example = "100")
    private Integer recordCount;
}
