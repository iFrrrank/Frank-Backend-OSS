package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * FMS 凭证字 DO
 */
@TableName("fms_voucher_word")
@KeySequence("fms_voucher_word_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class FmsVoucherWordDO extends BaseDO {

    /**
     * 凭证字 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 凭证字
     */
    @TableField("name")
    private String name;
    /**
     * 打印标题
     */
    @TableField("print_title")
    private String printTitle;
    /**
     * 是否默认凭证字
     */
    @TableField("default_status")
    private Boolean defaultStatus;
    /**
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;
    /**
     * 账套 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;
}
