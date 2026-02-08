package com.frank.cloud.module.crm.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.CrmSceneTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - CRM 联系人分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CrmContactPageReqVO extends PageParam {

    @Schema(description = "姓名", example = "Frank")
    private String name;

    @Schema(description = "客户 Id", example = "1024")
    private Long customerId;

    @Schema(description = "手机号", example = "18899997777")
    private String mobile;

    @Schema(description = "电话", example = "18899997777")
    private String telephone;

    @Schema(description = "电子邮箱", example = "frank@frank.tech.cn")
    private String email;

    @Schema(description = "QQ", example = "123456789")
    private Long qq;

    @Schema(description = "微信", example = "123456789")
    private String wechat;

    @Schema(description = "场景类型，为 null 时则表示全部", example = "1")
    @InEnum(CrmSceneTypeEnum.class)
    private Integer sceneType;

    @Schema(description = "商机 Id", example = "1024")
    private Long businessId;
}
