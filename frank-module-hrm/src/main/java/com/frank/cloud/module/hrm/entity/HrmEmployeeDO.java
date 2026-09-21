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
@TableName("hrm_employee")
@EqualsAndHashCode(callSuper = true)
public class HrmEmployeeDO extends BaseDO {

    /**
     * 员工 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工姓名
     */
    @TableField("name")
    private String name;

    /**
     * 工号
     */
    @TableField("job_number")
    private String jobNumber;

    /**
     * 后台用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 手机号
     */
    @TableField("mobile")
    private String mobile;

    /**
     * 邮箱
     */
    @TableField("email")
    private String email;

    /**
     * 国家或地区
     */
    @TableField("country")
    private String country;

    /**
     * 民族
     */
    @TableField("nation")
    private String nation;

    /**
     * 证件类型
     */
    @TableField("id_type")
    private Integer idType;

    /**
     * 证件号码
     */
    @TableField("id_number")
    private String idNumber;

    /**
     * 性别
     */
    @TableField("sex")
    private Integer sex;

    /**
     * 籍贯
     */
    @TableField("native_place")
    private String nativePlace;

    /**
     * 出生时间
     */
    @TableField("birthday")
    private LocalDateTime birthday;

    /**
     * 年龄快照
     */
    @TableField("age")
    private Integer age;

    /**
     * 户籍地址
     */
    @TableField("address")
    private String address;

    /**
     * 最高学历
     */
    @TableField("highest_education")
    private Integer highestEducation;

    /**
     * 部门 Id
     */
    @TableField("dept_id")
    private Long deptId;

    /**
     * 直属上级员工 Id
     */
    @TableField("leader_employee_id")
    private Long leaderEmployeeId;

    /**
     * 入职状态
     */
    @TableField("entry_status")
    private Integer entryStatus;

    /**
     * 员工状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 聘用形式
     */
    @TableField("type")
    private Integer type;

    /**
     * 入职时间
     */
    @TableField("entry_time")
    private LocalDateTime entryTime;

    /**
     * 试用期（月）
     */
    @TableField("probation")
    private Integer probation;

    /**
     * 转正时间
     */
    @TableField("regular_time")
    private LocalDateTime regularTime;

    /**
     * 离职时间
     */
    @TableField("leave_time")
    private LocalDateTime leaveTime;

    /**
     * 职位名称
     */
    @TableField("post_name")
    private String postName;

    /**
     * 岗位职级
     */
    @TableField("post_level")
    private String postLevel;

    /**
     * 工作城市
     */
    @TableField("work_city")
    private String workCity;

    /**
     * 工作地点
     */
    @TableField("work_address")
    private String workAddress;

    /**
     * 工作详细地址
     */
    @TableField("work_detail_address")
    private String workDetailAddress;

    /**
     * 招聘渠道 Id
     */
    @TableField("channel_id")
    private Long channelId;

    /**
     * 招聘候选人 Id
     */
    @TableField("candidate_id")
    private Long candidateId;

    /**
     * 司龄起算时间
     */
    @TableField("company_age_start_time")
    private LocalDateTime companyAgeStartTime;

    /**
     * 司龄快照（年）
     */
    @TableField("company_age")
    private Integer companyAge;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
