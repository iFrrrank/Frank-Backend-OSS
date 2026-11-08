package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.FmsAccountingStandardEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * FMS 账套 DO
 */
@TableName("fms_account_set")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class FmsAccountSetDO extends BaseDO {

    /**
     * 账套 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 公司编码
     */
    @TableField("company_code")
    private String companyCode;

    /**
     * 公司名称
     */
    @TableField("company_name")
    private String companyName;

    /**
     * 公司简介
     */
    @TableField("company_profile")
    private String companyProfile;

    /**
     * 所在行业
     */
    @TableField("industry")
    private String industry;

    /**
     * 所在地
     */
    @TableField("location")
    private String location;

    /**
     * 法人代表
     */
    @TableField("legal_representative")
    private String legalRepresentative;

    /**
     * 身份证号
     */
    @TableField("legal_representative_id_number")
    private String legalRepresentativeIdNumber;

    /**
     * 营业执照号
     */
    @TableField("business_license_number")
    private String businessLicenseNumber;

    /**
     * 组织机构代码
     */
    @TableField("organization_code")
    private String organizationCode;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 联系人
     */
    @TableField("contact_name")
    private String contactName;

    /**
     * 办公电话
     */
    @TableField("office_telephone")
    private String officeTelephone;

    /**
     * 手机号码
     */
    @TableField("mobile")
    private String mobile;

    /**
     * 传真号码
     */
    @TableField("fax_number")
    private String faxNumber;

    /**
     * QQ 号码
     */
    @TableField("qq_number")
    private String qqNumber;

    /**
     * 邮箱
     */
    @TableField("email")
    private String email;

    /**
     * 其他
     */
    @TableField("other_contact")
    private String otherContact;

    /**
     * 详细地址
     */
    @TableField("address")
    private String address;

    /**
     * 币种编号
     * 关联 {@link FmsCurrencyDO#getId()}
     */
    @TableField("currency_id")
    private Long currencyId;

    /**
     * 启用期间
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 会计制度
     * 枚举 {@link FmsAccountingStandardEnum}
     */
    @TableField("standard")
    private Integer standard;

    /**
     * 是否已初始化
     */
    @TableField("initialized")
    private Boolean initialized;
}
