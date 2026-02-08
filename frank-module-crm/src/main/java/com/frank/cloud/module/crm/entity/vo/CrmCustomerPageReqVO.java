package com.frank.cloud.module.crm.entity.vo;

import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.validation.InEnum;
import com.frank.cloud.module.enums.CrmSceneTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

@Schema(description = "管理后台 - CRM 客户分页 Request VO")
@Data
@Accessors(chain = true)
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class CrmCustomerPageReqVO extends PageParam {

    /**
     * 联系状态：今日需联系
     */
    public static final int CONTACT_TODAY = 1;

    /**
     * 联系状态：已逾期
     */
    public static final int CONTACT_EXPIRED = 2;

    /**
     * 联系状态：已联系
     */
    public static final int CONTACT_ALREADY = 3;

    @Schema(description = "客户名称", example = "Frank")
    private String name;

    @Schema(description = "手机", example = "18899997777")
    private String mobile;

    @Schema(description = "所属行业", example = "1")
    private Integer industryId;

    @Schema(description = "客户等级", example = "1")
    private Integer level;

    @Schema(description = "客户来源", example = "1")
    private Integer source;

    @Schema(description = "场景类型，为 null 时则表示全部", example = "1")
    @InEnum(CrmSceneTypeEnum.class)
    private Integer sceneType;

    @Schema(description = "是否为公海数据，null 则表示为不是公海数据", requiredMode = Schema.RequiredMode.REQUIRED, example = "false")
    private Boolean pool;

    // backlog 查询条件
    @Schema(description = "联系状态", example = "1")
    private Integer contactStatus;

    @Schema(description = "跟进状态", example = "true")
    private Boolean followUpStatus;
}
