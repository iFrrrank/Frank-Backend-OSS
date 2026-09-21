package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

@Data
@Builder
@ToString
@Accessors(chain = true)
@TableName("hrm_config")
@EqualsAndHashCode(callSuper = true)
public class HrmConfigDO extends BaseDO {

    /**
     * 配置 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 配置类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 配置值
     */
    @TableField("value")
    private String value;

    /**
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;
}
