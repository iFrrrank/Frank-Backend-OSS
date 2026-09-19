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
@TableName("hrm_recruit_candidate")
@EqualsAndHashCode(callSuper = true)
public class HrmRecruitCandidateDO extends BaseDO {

    /**
     * 候选人 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 候选人姓名
     */
    @TableField("name")
    private String name;

    /**
     * 手机号码
     */
    @TableField("mobile")
    private String mobile;

    /**
     * 性别
     */
    @TableField("sex")
    private Integer sex;

    /**
     * 年龄
     */
    @TableField("age")
    private Integer age;

    /**
     * 邮箱
     */
    @TableField("email")
    private String email;

    /**
     * 应聘职位 Id
     */
    @TableField("post_id")
    private Long postId;

    /**
     * 招聘渠道 Id
     */
    @TableField("channel_id")
    private Long channelId;

    /**
     * 工作年限（年）
     */
    @TableField("work_time")
    private Integer workTime;

    /**
     * 学历
     */
    @TableField("education")
    private Integer education;

    /**
     * 毕业院校
     */
    @TableField("graduate_school")
    private String graduateSchool;

    /**
     * 最近工作单位
     */
    @TableField("latest_work_place")
    private String latestWorkPlace;

    /**
     * 简历附件地址数组
     */
    @TableField("resume_urls")
    private String resumeUrls;

    /**
     * 候选人状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 当前面试轮次
     */
    @TableField("stage_number")
    private Integer stageNumber;

    /**
     * 淘汰原因
     */
    @TableField("eliminate")
    private String eliminate;

    /**
     * 状态更新时间
     */
    @TableField("status_update_time")
    private LocalDateTime statusUpdateTime;

    /**
     * 入职时间
     */
    @TableField("entry_time")
    private LocalDateTime entryTime;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
