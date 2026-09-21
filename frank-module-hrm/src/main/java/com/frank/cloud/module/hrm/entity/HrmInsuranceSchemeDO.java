package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

@Data
@ToString
@Accessors(chain = true)
@TableName("hrm_insurance_scheme")
@EqualsAndHashCode(callSuper = true)
public class HrmInsuranceSchemeDO extends BaseDO {

    /**
     * 方案 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 方案名称
     */
    @TableField("name")
    private String name;

    /**
     * 参保城市 Id
     */
    @TableField("area_id")
    private Integer areaId;

    /**
     * 户籍类型
     */
    @TableField("household_type")
    private String householdType;

    /**
     * 方案类型
     */
    @TableField("type")
    private Integer type;
}
