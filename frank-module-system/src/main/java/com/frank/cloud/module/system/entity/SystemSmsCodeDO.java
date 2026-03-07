package com.frank.cloud.module.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@Builder
@Accessors(chain = true)
@TableName("system_sms_code")
@EqualsAndHashCode(callSuper = true)
public class SystemSmsCodeDO extends BaseDO {

    /**
     * 短信验证码 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 手机号码
     */
    @TableField("mobile")
    private String mobile;

    /**
     * 验证码
     */
    @TableField("code")
    private String code;

    /**
     * 发送场景
     */
    @TableField("scene")
    private Integer scene;

    /**
     * 创建 IP
     */
    @TableField("create_ip")
    private String createIp;

    /**
     * 今日发送的第几条
     */
    @TableField("today_index")
    private Integer todayIndex;

    /**
     * 是否已经使用
     */
    @TableField("used")
    private Boolean used;

    /**
     * 使用时间
     */
    @TableField("used_time")
    private LocalDateTime usedTime;

    /**
     * 使用 IP
     */
    @TableField("used_ip")
    private String usedIp;
}
