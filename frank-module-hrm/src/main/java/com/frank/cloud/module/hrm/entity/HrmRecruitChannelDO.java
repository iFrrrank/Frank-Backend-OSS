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
@TableName("hrm_recruit_channel")
@EqualsAndHashCode(callSuper = true)
public class HrmRecruitChannelDO extends BaseDO {

    /**
     * 招聘渠道 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 渠道名称
     */
    @TableField("name")
    private String name;

    /**
     * 是否系统内置
     */
    @TableField("system_flag")
    private Boolean systemFlag;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
