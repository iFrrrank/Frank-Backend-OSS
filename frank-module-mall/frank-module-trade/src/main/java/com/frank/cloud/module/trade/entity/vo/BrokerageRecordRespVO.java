package com.frank.cloud.module.trade.entity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 佣金记录 Response VO")
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BrokerageRecordRespVO extends BrokerageRecordBaseVO {

    @Schema(description = "佣金记录 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "用户头像", example = "https://www.frank.tech.cn/xxx.png")
    private String userAvatar;

    @Schema(description = "用户昵称", example = "Frank")
    private String userNickname;

    @Schema(description = "来源用户头像", example = "https://www.frank.tech.cn/xxx.png")
    private String sourceUserAvatar;

    @Schema(description = "来源用户昵称", example = "Steven")
    private String sourceUserNickname;
}
