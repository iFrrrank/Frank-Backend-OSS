package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.framework.mybatis.core.type.LongListTypeHandler;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "hrm_recruit_post", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class HrmRecruitPostDO extends BaseDO {

    /**
     * 薪资 - 面议值
     */
    public static final BigDecimal SALARY_NEGOTIABLE_VALUE = BigDecimal.valueOf(-1);

    /**
     * 薪资 - 面议单位值
     */
    public static final Integer SALARY_NEGOTIABLE_UNIT_VALUE = -1;

    /**
     * 年龄 - 不限值
     */
    public static final Integer AGE_UNLIMITED_VALUE = -1;

    /**
     * 招聘职位 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 职位名称
     */
    @TableField("post_name")
    private String postName;

    /**
     * 职位类型 Id
     */
    @TableField("post_type_id")
    private Long postTypeId;

    /**
     * 用人部门 Id
     */
    @TableField("dept_id")
    private Long deptId;

    /**
     * 工作性质
     */
    @TableField("job_nature")
    private Integer jobNature;

    /**
     * 工作城市地区 Id
     */
    @TableField("area_id")
    private Integer areaId;

    /**
     * 招聘人数
     */
    @TableField("recruit_num")
    private Integer recruitNum;

    /**
     * 招聘原因
     */
    @TableField("reason")
    private String reason;

    /**
     * 紧急程度
     */
    @TableField("emergency_level")
    private Integer emergencyLevel;

    /**
     * 最迟到岗时间
     */
    @TableField("latest_entry_time")
    private LocalDateTime latestEntryTime;

    /**
     * 工作经验要求
     */
    @TableField("work_time")
    private Integer workTime;

    /**
     * 学历要求
     */
    @TableField("education_require")
    private Integer educationRequire;

    /**
     * 最小年龄
     */
    @TableField("min_age")
    private Integer minAge;

    /**
     * 最大年龄
     */
    @TableField("max_age")
    private Integer maxAge;

    /**
     * 最低薪资
     */
    @TableField("min_salary")
    private BigDecimal minSalary;

    /**
     * 最高薪资
     */
    @TableField("max_salary")
    private BigDecimal maxSalary;

    /**
     * 薪资单位
     */
    @TableField("salary_unit")
    private Integer salaryUnit;

    /**
     * 招聘负责人员工 Id
     */
    @TableField("owner_employee_id")
    private Long ownerEmployeeId;

    /**
     * 面试官员工 Id数组
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    @TableField(value = "interview_employee_ids", typeHandler = LongListTypeHandler.class)
    private List<Long> interviewEmployeeIds;

    /**
     * 职位描述
     */
    @TableField("description")
    private String description;

    /**
     * 职位状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 停止原因
     */
    @TableField("stop_reason")
    private String stopReason;
}
