package com.frank.cloud.module.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@TableName("system_post")
@EqualsAndHashCode(callSuper = true)
public class SystemPostDO extends BaseDO {

    /**
     * 岗位 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 岗位编码
     */
    @TableField("code")
    private String code;

    /**
     * 岗位名称
     */
    @TableField("name")
    private String name;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 显示顺序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 岗位状态，0：正常；1：停用
     */
    @TableField("status")
    private Integer status;
}
