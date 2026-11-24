package com.frank.cloud.module.fms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.FmsReportTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * FMS 报表模板 DO
 */
@TableName("fms_report_template")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class FmsReportTemplateDO extends BaseDO {

    /**
     * 报表模板 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 配置名称
     */
    @TableField("name")
    private String name;

    /**
     * 行次
     */
    @TableField("row_no")
    private Integer rowNo;

    /**
     * 公式
     */
    @TableField("formula")
    private String formula;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 是否可编辑
     */
    @TableField("editable")
    private Boolean editable;

    /**
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 行编号
     */
    @TableField("row_id")
    private Integer rowId;

    /**
     * 类型
     * 枚举 {@link FmsReportTypeEnum}
     */
    @TableField("type")
    private Integer type;

    /**
     * 现金流量表分类
     */
    @TableField("category")
    private Integer category;

    /**
     * 层级
     */
    @TableField("level")
    private Integer level;
}
