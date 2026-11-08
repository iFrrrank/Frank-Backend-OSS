package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.FmsAuxiliaryTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * FMS 辅助核算类别 DO
 */
@TableName("fms_auxiliary_type")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class FmsAuxiliaryTypeDO extends BaseDO {

    /**
     * 辅助核算类别 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 辅助核算名称
     */
    @TableField("name")
    private String name;

    /**
     * 是否系统预置
     */
    @TableField("system_preset")
    private Boolean systemPreset;

    /**
     * 账套 Id
     * 关联 {@link FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;

    /**
     * 类型
     * 枚举 {@link FmsAuxiliaryTypeEnum}
     */
    @TableField("type")
    private Integer type;
}
