package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * FMS 凭证 DO
 */
@TableName(value = "fms_voucher", autoResultMap = true)
@KeySequence("fms_voucher_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FmsVoucherDO extends BaseDO {

    /**
     * 凭证 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 凭证字编号
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsVoucherWordDO#getId()}
     */
    @TableField("voucher_word_id")
    private Long voucherWordId;
    /**
     * 凭证号
     */
    @TableField("voucher_number")
    private Integer voucherNumber;
    /**
     * 凭证日期
     */
    @TableField("voucher_time")
    private LocalDateTime voucherTime;
    /**
     * 附件地址
     */
    @TableField(value = "attachment_urls", typeHandler = JacksonTypeHandler.class)
    private List<String> attachmentUrls;
    /**
     * 附单据张数
     */
    @TableField("attachment_count")
    private Integer attachmentCount;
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
     * 合计金额
     */
    @TableField("total")
    private BigDecimal total;
    /**
     * 状态
     * 枚举 {@link com.frank.cloud.module.enums.FmsVoucherStatusEnum}
     */
    @TableField("status")
    private Integer status;
    /**
     * 审核人后台用户编号
     * 关联 {@link com.frank.cloud.module.system.entity.AdminUserDO#getId()}
     */
    @TableField("reviewer_user_id")
    private Long reviewerUserId;
    /**
     * 账套 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;
}
