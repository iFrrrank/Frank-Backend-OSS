package com.frank.cloud.module.crm.entity.vo;

import com.frank.cloud.framework.common.validation.Mobile;
import com.frank.cloud.framework.common.validation.Telephone;
import com.frank.cloud.module.crm.framework.operatelog.core.CrmContactParseFunction;
import com.frank.cloud.module.crm.framework.operatelog.core.CrmCustomerParseFunction;
import com.frank.cloud.module.crm.framework.operatelog.core.SysAdminUserParseFunction;
import com.frank.cloud.module.crm.framework.operatelog.core.SysAreaParseFunction;
import com.frank.cloud.module.crm.framework.operatelog.core.SysBooleanParseFunction;
import com.frank.cloud.module.crm.framework.operatelog.core.SysSexParseFunction;
import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

import static com.frank.cloud.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - CRM 联系人创建/更新 Request VO")
@Data
public class CrmContactSaveReqVO {

    @Schema(description = "联系人 Id", example = "1024")
    private Long id;

    @Schema(description = "姓名", example = "Frank")
    @NotNull(message = "姓名不能为空")
    @DiffLogField(name = "姓名")
    private String name;

    @Schema(description = "客户 Id", example = "2048")
    @NotNull(message = "客户 Id 不能为空")
    @DiffLogField(name = "客户", function = CrmCustomerParseFunction.NAME)
    private Long customerId;

    @Schema(description = "下次联系时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @DiffLogField(name = "下次联系时间")
    private LocalDateTime contactNextTime;

    @Schema(description = "负责人用户 Id", example = "4096")
    @NotNull(message = "负责人不能为空")
    @DiffLogField(name = "负责人", function = SysAdminUserParseFunction.NAME)
    private Long ownerUserId;

    @Schema(description = "手机号", example = "18899997777")
    @Mobile
    @DiffLogField(name = "手机号")
    private String mobile;

    @Schema(description = "电话", example = "18899997777")
    @Telephone
    @DiffLogField(name = "电话")
    private String telephone;

    @Schema(description = "QQ", example = "123456789")
    @DiffLogField(name = "QQ")
    private Long qq;

    @Schema(description = "微信", example = "123456789")
    @DiffLogField(name = "微信")
    private String wechat;

    @Schema(description = "电子邮箱", example = "frank@frank.tech.cn")
    @DiffLogField(name = "邮箱")
    @Email
    private String email;

    @Schema(description = "地区 Id", example = "010203")
    @DiffLogField(name = "所在地", function = SysAreaParseFunction.NAME)
    private Integer areaId;

    @Schema(description = "地址")
    @DiffLogField(name = "地址")
    private String detailAddress;

    @Schema(description = "性别")
    @DiffLogField(name = "性别", function = SysSexParseFunction.NAME)
    private Integer sex;

    @Schema(description = "是否关键决策人")
    @DiffLogField(name = "关键决策人", function = SysBooleanParseFunction.NAME)
    private Boolean master;

    @Schema(description = "职位")
    @DiffLogField(name = "职位")
    private String post;

    @Schema(description = "直属上级", example = "1024")
    @DiffLogField(name = "直属上级", function = CrmContactParseFunction.NAME)
    private Long parentId;

    @Schema(description = "备注", example = "这是一个备注")
    @DiffLogField(name = "备注")
    private String remark;

    // 注意：该字段用于在【商机】详情界面「新建联系人」时，自动进行关联
    @Schema(description = "关联商机 Id", example = "1024")
    private Long businessId;
}
