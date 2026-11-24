package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * FMS 凭证模板分类 DO
 */
@TableName("fms_voucher_template_category")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Accessors(chain = true)
public class FmsVoucherTemplateCategoryDO extends BaseDO {

    /**
     * 凭证模板分类 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 凭证模板分类名称
     */
    @TableField("name")
    private String name;

    /**
     * 账套 Id
     * 关联 {@link FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;
}
