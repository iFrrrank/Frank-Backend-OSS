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
@TableName("hrm_employee_contact")
@EqualsAndHashCode(callSuper = true)
public class HrmEmployeeContactDO extends BaseDO {

    /**
     * 联系人 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 联系人姓名
     */
    @TableField("name")
    private String name;

    /**
     * 与员工关系
     */
    @TableField("relation")
    private String relation;

    /**
     * 联系电话
     */
    @TableField("phone")
    private String phone;

    /**
     * 工作单位
     */
    @TableField("work_unit")
    private String workUnit;

    /**
     * 职位名称
     */
    @TableField("post_name")
    private String postName;

    /**
     * 联系地址
     */
    @TableField("address")
    private String address;

    /**
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;
}
