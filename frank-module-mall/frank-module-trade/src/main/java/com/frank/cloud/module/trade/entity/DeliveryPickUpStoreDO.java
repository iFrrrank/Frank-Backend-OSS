package com.frank.cloud.module.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalTime;

@Data
@ToString
@Accessors(chain = true)
@TableName("trade_delivery_pick_up_store")
@EqualsAndHashCode(callSuper = true)
public class DeliveryPickUpStoreDO extends BaseDO {

    /**
     * 门店 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 门店名称
     */
    @TableField("name")
    private String name;

    /**
     * 门店简介
     */
    @TableField("introduction")
    private String introduction;

    /**
     * 门店手机
     */
    @TableField("phone")
    private String phone;

    /**
     * 区域 Id
     */
    @TableField("area_id")
    private Integer areaId;

    /**
     * 门店详细地址
     */
    @TableField("detail_address")
    private String detailAddress;

    /**
     * 门店 logo
     */
    @TableField("logo")
    private String logo;

    /**
     * 营业开始时间
     */
    @TableField("opening_time")
    private LocalTime openingTime;

    /**
     * 营业结束时间
     */
    @TableField("closing_time")
    private LocalTime closingTime;

    /**
     * 纬度
     */
    @TableField("latitude")
    private Double latitude;

    /**
     * 经度
     */
    @TableField("longitude")
    private Double longitude;

    /**
     * 门店状态
     */
    @TableField("status")
    private Byte status;
}
