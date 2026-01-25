package com.frank.cloud.module.crm.entity;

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
import java.util.Date;

@Data
@ToString
@Accessors(chain = true)
@TableName("crm_customer")
@EqualsAndHashCode(callSuper = true)
public class CustomerDO extends BaseDO {

    /**
     * CRM 客户 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 客户名称
     */
    @TableField("name")
    private String name;

    /**
     * 跟进状态
     */
    @TableField("follow_up_status")
    private Boolean followUpStatus;

    /**
     * 最后跟进时间
     */
    @TableField("contact_last_time")
    private LocalDateTime contactLastTime;

    /**
     * 最后跟进内容
     */
    @TableField("contact_last_content")
    private String contactLastContent;

    /**
     * 下次联系时间
     */
    @TableField("contact_next_time")
    private Date contactNextTime;

    /**
     * 负责人的用户 Id
     */
    @TableField("owner_user_id")
    private Long ownerUserId;

    /**
     * 成为负责人的时间
     */
    @TableField("owner_time")
    private LocalDateTime ownerTime;

    /**
     * 锁定状态
     */
    @TableField("lock_status")
    private Boolean lockStatus;

    /**
     * 成交状态
     */
    @TableField("deal_status")
    private Boolean dealStatus;

    /**
     * 手机
     */
    @TableField("mobile")
    private String mobile;

    /**
     * 电话
     */
    @TableField("telephone")
    private String telephone;

    /**
     * QQ
     */
    @TableField("qq")
    private String qq;

    /**
     * 微信
     */
    @TableField("wechat")
    private String wechat;

    /**
     * 邮箱
     */
    @TableField("email")
    private String email;

    /**
     * 地区 Id
     */
    @TableField("area_id")
    private Long areaId;

    /**
     * 详细地址
     */
    @TableField("detail_address")
    private String detailAddress;

    /**
     * 所属行业
     */
    @TableField("industry_id")
    private Integer industryId;

    /**
     * 客户等级
     */
    @TableField("level")
    private Integer level;

    /**
     * 客户来源
     */
    @TableField("source")
    private Integer source;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
