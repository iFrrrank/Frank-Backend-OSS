package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.module.enums.HrmInsuranceProjectTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@TableName(value = "hrm_insurance_month_employee_record", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class HrmInsuranceMonthEmployeeRecordDO extends BaseDO {

    /**
     * 员工月记录 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 月表 Id
     */
    @TableField("month_record_id")
    private Long monthRecordId;

    /**
     * 员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 方案 Id
     */
    @TableField("scheme_id")
    private Long schemeId;

    /**
     * 年份
     */
    @TableField("year")
    private Integer year;

    /**
     * 月份
     */
    @TableField("month")
    private Integer month;

    /**
     * 参保状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 个人社保
     */
    @TableField("personal_insurance_amount")
    private BigDecimal personalInsuranceAmount;

    /**
     * 个人公积金
     */
    @TableField("personal_provident_fund_amount")
    private BigDecimal personalProvidentFundAmount;

    /**
     * 公司社保
     */
    @TableField("corporate_insurance_amount")
    private BigDecimal corporateInsuranceAmount;

    /**
     * 公司公积金
     */
    @TableField("corporate_provident_fund_amount")
    private BigDecimal corporateProvidentFundAmount;

    /**
     * 当月参保项目快照 JSON
     */
    @TableField(value = "projects", typeHandler = JacksonTypeHandler.class)
    private List<Project> projects;

    /**
     * 参保项目快照
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Project {

        /**
         * 来源社保方案项目 Id
         * 关联 {@link HrmInsuranceSchemeProjectDO#getId()}
         */
        private Long schemeProjectId;

        /**
         * 项目类型
         * 枚举 {@link HrmInsuranceProjectTypeEnum}
         */
        private Integer type;

        /**
         * 项目名称
         */
        private String name;

        /**
         * 缴纳基数
         */
        private BigDecimal baseAmount;

        /**
         * 公司缴纳比例
         */
        private BigDecimal corporateRate;

        /**
         * 个人缴纳比例
         */
        private BigDecimal personalRate;

        /**
         * 公司缴纳金额
         */
        private BigDecimal corporateAmount;

        /**
         * 个人缴纳金额
         */
        private BigDecimal personalAmount;
    }
}
