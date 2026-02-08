package com.frank.cloud.module.member.entity;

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
@TableName("member_address")
@EqualsAndHashCode(callSuper = true)
public class MemberAddressDO extends BaseDO {

    /**
     * 收件地址 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 收件人名称
     */
    @TableField("name")
    private String name;

    /**
     * 手机号
     */
    @TableField("mobile")
    private String mobile;

    /**
     * 地区编码
     */
    @TableField("area_id")
    private Long areaId;

    /**
     * 收件详细地址
     */
    @TableField("detail_address")
    private String detailAddress;

    /**
     * 是否默认
     */
    @TableField("default_status")
    private Boolean defaultStatus;
}
