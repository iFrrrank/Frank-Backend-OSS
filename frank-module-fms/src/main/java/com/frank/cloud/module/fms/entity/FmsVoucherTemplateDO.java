package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

/**
 * FMS 凭证模板 DO
 */
@TableName(value = "fms_voucher_template", autoResultMap = true)
@KeySequence("fms_voucher_template_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class FmsVoucherTemplateDO extends BaseDO {

    /**
     * 凭证模板 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 凭证模板名称
     */
    @TableField("name")
    private String name;
    /**
     * 凭证模板分类编号
     * 关联 {@link FmsVoucherTemplateCategoryDO#getId()}
     */
    @TableField("category_id")
    private Long categoryId;
    /**
     * 凭证模板分录数组
     */
    @TableField(value = "entries", typeHandler = JacksonTypeHandler.class)
    private List<Entry> entries;
    /**
     * 账套 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;

    /**
     * 凭证模板分录
     */
    @Data
    public static class Entry {

        /**
         * 摘要内容
         */
        private String digest;
        /**
         * 科目 Id
         * <p>
         * 关联 {@link com.frank.cloud.module.fms.entity.FmsSubjectDO#getId()}
         */
        private Long subjectId;
        /**
         * 数量
         */
        private BigDecimal quantity;
        /**
         * 单价
         */
        private BigDecimal unitPrice;
        /**
         * 借方金额
         */
        private BigDecimal debitAmount;
        /**
         * 贷方金额
         */
        private BigDecimal creditAmount;
        /**
         * 辅助核算项目数组
         */
        private List<FmsVoucherEntryDO.AuxiliaryItem> auxiliaries;

    }
}
