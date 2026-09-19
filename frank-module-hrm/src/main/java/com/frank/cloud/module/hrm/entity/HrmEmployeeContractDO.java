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
@TableName("hrm_employee_contract")
@EqualsAndHashCode(callSuper = true)
public class HrmEmployeeContractDO extends BaseDO {

    /**
     * 合同 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 合同业务 Id
     */
    @TableField("no")
    private String no;

    /**
     * 合同类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 合同状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 合同开始时间
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 合同结束时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

    /**
     * 合同期限（月）
     */
    @TableField("term")
    private Integer term;

    /**
     * 签约公司
     */
    @TableField("sign_company")
    private String signCompany;

    /**
     * 签订时间
     */
    @TableField("sign_time")
    private LocalDateTime signTime;

    /**
     * 是否到期提醒
     */
    @TableField("expire_remind")
    private Boolean expireRemind;

    /**
     * 合同附件地址数组
     */
    @TableField("file_urls")
    private String fileUrls;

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
