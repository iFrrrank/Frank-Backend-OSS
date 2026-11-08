package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.FmsAuxiliaryTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;

/**
 * FMS 凭证分录 DO
 */
@TableName(value = "fms_voucher_entry", autoResultMap = true)
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class FmsVoucherEntryDO extends BaseDO {

    /**
     * 凭证分录 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 摘要内容
     */
    @TableField("digest")
    private String digest;

    /**
     * 科目名称快照
     * 关联 {@link FmsSubjectDO#getName()}
     */
    @TableField("subject_name")
    private String subjectName;

    /**
     * 数量
     */
    @TableField("quantity")
    private BigDecimal quantity;

    /**
     * 借方金额
     */
    @TableField("debit_amount")
    private BigDecimal debitAmount;

    /**
     * 贷方金额
     */
    @TableField("credit_amount")
    private BigDecimal creditAmount;

    /**
     * 凭证 Id
     * 关联 {@link FmsVoucherDO#getId()}
     */
    @TableField("voucher_id")
    private Long voucherId;

    /**
     * 科目编码快照
     * 关联 {@link FmsSubjectDO#getCode()}
     */
    @TableField("subject_code")
    private String subjectCode;

    /**
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 科目 Id
     * 关联 {@link FmsSubjectDO#getId()}
     */
    @TableField("subject_id")
    private Long subjectId;

    /**
     * 账套 Id
     * 关联 {@link FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;

    /**
     * 单价
     */
    @TableField("unit_price")
    private BigDecimal unitPrice;

    /**
     * 辅助核算组合编号
     * 关联 {@link FmsAuxiliaryCombinationDO#getId()}
     */
    @TableField("assist_combination_id")
    private Long assistCombinationId;

    /**
     * 辅助核算项目数组
     */
    @TableField(value = "auxiliaries", typeHandler = JacksonTypeHandler.class)
    private List<AuxiliaryItem> auxiliaries;

    /**
     * 辅助核算项目
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AuxiliaryItem {

        /**
         * 辅助核算类别
         * 枚举 {@link FmsAuxiliaryTypeEnum}
         */
        private Integer type;

        /**
         * 辅助核算类别 Id
         * 关联 {@link FmsAuxiliaryTypeDO#getId()}
         */
        private Long typeId;

        /**
         * 辅助核算项目编号
         * 关联 {@link FmsAuxiliaryItemDO#getId()}
         */
        private Long itemId;

        /**
         * 辅助核算项目名称快照
         * 关联 {@link FmsAuxiliaryItemDO#getName()}
         */
        private String name;
    }
}
