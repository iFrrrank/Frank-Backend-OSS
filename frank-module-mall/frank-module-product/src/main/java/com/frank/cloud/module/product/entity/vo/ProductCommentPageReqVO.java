package com.frank.cloud.module.product.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.CommentScoresEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.frank.cloud.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 商品评价分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductCommentPageReqVO extends PageParam {

    @Schema(description = "评价人名称", example = "Frank")
    private String userNickname;

    @Schema(description = "交易订单编号", example = "1024")
    private Long orderId;

    @Schema(description = "商品 SPU 编号", example = "Black-2XL")
    private Long spuId;

    @Schema(description = "商品 SPU 名称", example = "黑色，2XL")
    private String spuName;

    @Schema(description = "评分星级 1-5 分", example = "5")
    @InEnum(CommentScoresEnum.class)
    private Integer scores;

    @Schema(description = "商家是否回复", example = "true")
    private Boolean replyStatus;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
}
