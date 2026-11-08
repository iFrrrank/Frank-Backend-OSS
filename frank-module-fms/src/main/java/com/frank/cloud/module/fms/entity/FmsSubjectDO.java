package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.FmsDebitCreditDirectionEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

/**
 * FMS 会计科目 DO
 */
@TableName(value = "fms_subject", autoResultMap = true)
@KeySequence("fms_subject_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FmsSubjectDO extends BaseDO {

    /**
     * 根科目 Id
     */
    public static final Long PARENT_ID_ROOT = 0L;

    /**
     * 会计科目 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 科目编码
     */
    @TableField("code")
    private String code;
    /**
     * 科目名称
     */
    @TableField("name")
    private String name;
    /**
     * 上级科目 Id
     * 关联 {@link FmsSubjectDO#getId()}
     */
    @TableField("parent_id")
    private Long parentId;
    /**
     * 科目类型
     * 枚举 {@link com.frank.cloud.module.enums.FmsSubjectTypeEnum}
     */
    @TableField("type")
    private Integer type;
    /**
     * 科目类别
     */
    @TableField("category")
    private Integer category;
    /**
     * 余额方向
     * 枚举 {@link FmsDebitCreditDirectionEnum}
     */
    @TableField("balance_direction")
    private Integer balanceDirection;
    /**
     * 数量核算 计量单位
     */
    @TableField("quantity_unit")
    private String quantityUnit;
    /**
     * 是否现金科目
     */
    @TableField("cash")
    private Boolean cash;
    /**
     * 状态
     * 枚举 {@link com.frank.cloud.framework.common.enums.CommonStatusEnum}
     */
    @TableField("status")
    private Integer status;
    /**
     * 科目层级
     */
    @TableField("level")
    private Integer level;
    /**
     * 是否启用数量核算
     */
    @TableField("quantity_accounting")
    private Boolean quantityAccounting;
    /**
     * 账套 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;
    /**
     * 辅助核算类别 Id数组
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsAuxiliaryTypeDO#getId()}
     */
    @TableField(value = "auxiliary_type_ids", typeHandler = JacksonTypeHandler.class)
    private List<Long> auxiliaryTypeIds;
    /**
     * 核算币种编号数组
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsCurrencyDO#getId()}
     */
    @TableField(value = "currency_ids", typeHandler = JacksonTypeHandler.class)
    private List<Long> currencyIds;
}
