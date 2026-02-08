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

@Data
@ToString
@Accessors(chain = true)
@TableName("crm_contact")
@EqualsAndHashCode(callSuper = true)
public class CrmContactDO extends BaseDO {

    /**
     * CRM 联系人 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 联系人名称
     */
    @TableField("name")
    private String name;

    /**
     * 客户 Id
     */
    @TableField("customer_id")
    private Long customerId;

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
    private LocalDateTime contactNextTime;

    /**
     * 负责人用户 Id
     */
    @TableField("owner_user_id")
    private Long ownerUserId;

    /**
     * 手机号
     */
    @TableField("mobile")
    private String mobile;

    /**
     * 电话
     */
    @TableField("telephone")
    private String telephone;

    /**
     * 电子邮箱
     */
    @TableField("email")
    private String email;

    @TableField("qq")
    private Integer qq;

    @TableField("wechat")
    private String wechat;

    /**
     * 地区
     */
    @TableField("area_id")
    private Long areaId;

    /**
     * 地址
     */
    @TableField("detail_address")
    private String detailAddress;

    /**
     * 性别
     */
    @TableField("sex")
    private Integer sex;

    /**
     * 是否关键决策人
     */
    @TableField("master")
    private Boolean master;

    /**
     * 直系上属
     */
    @TableField("parent_id")
    private Long parentId;

    /**
     * 职务
     */
    @TableField("post")
    private String post;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
