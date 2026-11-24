package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * FMS 辅助核算项目 DO
 */
@TableName("fms_auxiliary_item")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class FmsAuxiliaryItemDO extends BaseDO {

    /**
     * 辅助核算项目 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 编码
     */
    @TableField("code")
    private String code;

    /**
     * 名称
     */
    @TableField("name")
    private String name;

    /**
     * 辅助核算类别 Id
     * 关联 {@link FmsAuxiliaryTypeDO#getId()}
     */
    @TableField("auxiliary_type_id")
    private Long auxiliaryTypeId;

    /**
     * 状态
     * 枚举 {@link CommonStatusEnum}
     */
    @TableField("status")
    private Integer status;

    /**
     * 账套 Id
     * 关联 {@link FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 规格（存货）
     */
    @TableField("specification")
    private String specification;

    /**
     * 单位（存货）
     */
    @TableField("unit")
    private String unit;
}
