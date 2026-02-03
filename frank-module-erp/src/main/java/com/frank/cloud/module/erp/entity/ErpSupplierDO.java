package com.frank.cloud.module.erp.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@ToString
@Accessors(chain = true)
@TableName("erp_supplier")
@EqualsAndHashCode(callSuper = true)
public class ErpSupplierDO extends BaseDO {

    /**
     * 供应商 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 供应商名称
     */
    @TableField("name")
    private String name;

    /**
     * 联系人
     */
    @TableField("contact")
    private String contact;

    /**
     * 手机号码
     */
    @TableField("mobile")
    private String mobile;

    /**
     * 联系电话
     */
    @TableField("telephone")
    private String telephone;

    /**
     * 电子邮箱
     */
    @TableField("email")
    private String email;

    /**
     * 传真
     */
    @TableField("fax")
    private String fax;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 开启状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 排序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 纳税人识别号
     */
    @TableField("tax_no")
    private String taxNo;

    /**
     * 税率
     */
    @TableField("tax_percent")
    private BigDecimal taxPercent;

    /**
     * 开户行
     */
    @TableField("bank_name")
    private String bankName;

    /**
     * 开户账号
     */
    @TableField("bank_account")
    private String bankAccount;

    /**
     * 开户地址
     */
    @TableField("bank_address")
    private String bankAddress;
}
