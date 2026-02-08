package com.frank.cloud.module.crm.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.CrmSceneTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 商机分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CrmBusinessPageReqVO extends PageParam {

    @Schema(description = "商机名称", example = "Frank")
    private String name;

    @Schema(description = "客户 Id", example = "1024")
    private Long customerId;

    @Schema(description = "联系人 Id", example = "2048")
    private Long contactId;

    @Schema(description = "场景类型，为 null 时则表示全部", example = "1")
    @InEnum(CrmSceneTypeEnum.class)
    private Integer sceneType;
}
