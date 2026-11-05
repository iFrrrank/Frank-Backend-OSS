package com.frank.cloud.module.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.framework.mybatis.core.type.LongListTypeHandler;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalTime;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "trade_delivery_pick_up_store", autoResultMap = true)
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
     * 枚举 {@link CommonStatusEnum}
     */
    @TableField("status")
    private Integer status;

    /**
     * 核销员工用户 Ids
     * 订单自提核销时，只有对应门店的店员才能核销
     * 关联 {@link AdminUserRespDTO#getId()} 管理员编号
     */
    @TableField(value = "verify_user_ids", typeHandler = LongListTypeHandler.class)
    private List<Long> verifyUserIds;
}
