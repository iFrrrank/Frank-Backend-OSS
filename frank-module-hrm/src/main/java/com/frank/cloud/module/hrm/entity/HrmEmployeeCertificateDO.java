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

import java.time.LocalDateTime;

@Data
@ToString
@Accessors(chain = true)
@TableName("hrm_employee_certificate")
@EqualsAndHashCode(callSuper = true)
public class HrmEmployeeCertificateDO extends BaseDO {

    /**
     * 证书 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 证书名称
     */
    @TableField("name")
    private String name;

    /**
     * 证书级别
     */
    @TableField("level")
    private String level;

    /**
     * 证书 Id
     */
    @TableField("no")
    private String no;

    /**
     * 有效期开始时间
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 有效期结束时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

    /**
     * 发证机构
     */
    @TableField("issuing_authority")
    private String issuingAuthority;

    /**
     * 发证时间
     */
    @TableField("issuing_time")
    private LocalDateTime issuingTime;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;
}
