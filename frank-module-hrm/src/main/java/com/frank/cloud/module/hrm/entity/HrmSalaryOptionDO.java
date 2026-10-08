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
@TableName("hrm_salary_option")
@EqualsAndHashCode(callSuper = true)
public class HrmSalaryOptionDO extends BaseDO {

    /**
     * 根薪资项的父编码
     */
    public static final Integer ROOT_PARENT_CODE = 0;

    /**
     * 可调整薪资项的最小分类编码
     */
    public static final Integer ADJUSTABLE_CATEGORY_MIN_CODE = 10;

    /**
     * 可调整薪资项的最大分类编码
     */
    public static final Integer ADJUSTABLE_CATEGORY_MAX_CODE = 90;

    /**
     * 企业自定义薪资项编码起始值
     * 预置目录编码均位于低位区间，自定义项使用独立高位区间，避免未来目录升级占用同一编码
     */
    public static final Integer CUSTOM_OPTION_CODE_BASE = 1_000_000_000;

    /**
     * 租户工资项 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 工资项编码
     */
    @TableField("code")
    private Integer code;

    /**
     * 父工资项编码
     */
    @TableField("parent_code")
    private Integer parentCode;

    /**
     * 工资项名称
     */
    @TableField("name")
    private String name;

    /**
     * 标准工资项目录 Id
     */
    @TableField("template_id")
    private Long templateId;

    /**
     * 工资项类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 是否系统默认项
     */
    @TableField("system_flag")
    private Boolean systemFlag;

    /**
     * 是否计税
     */
    @TableField("tax_enabled")
    private Boolean taxEnabled;

    /**
     * 是否显示
     */
    @TableField("visible")
    private Boolean visible;

    /**
     * 是否参与计算
     */
    @TableField("calculate_enabled")
    private Boolean calculateEnabled;

    /**
     * 是否启用
     */
    @TableField("enabled")
    private Boolean enabled;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
