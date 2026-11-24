package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * FMS 结账凭证 DO
 */
@TableName("fms_closing_voucher")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class FmsClosingVoucherDO extends BaseDO {

    /**
     * 结账凭证 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 结账方案编号
     * 关联 {@link FmsClosingSchemeDO#getId()}
     */
    @TableField("closing_id")
    private Long closingId;

    /**
     * 凭证 Id
     * 关联 {@link FmsVoucherDO#getId()}
     */
    @TableField("voucher_id")
    private Long voucherId;

    /**
     * 凭证日期
     */
    @TableField("voucher_time")
    private LocalDateTime voucherTime;

    /**
     * 结转金额
     */
    @TableField("amount")
    private BigDecimal amount;

    /**
     * 是否已结账
     */
    @TableField("closed")
    private Boolean closed;

    /**
     * 账套 Id
     * 关联 {@link FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;
}
