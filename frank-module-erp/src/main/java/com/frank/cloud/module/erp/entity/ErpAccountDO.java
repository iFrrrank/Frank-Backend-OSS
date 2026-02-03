package com.frank.cloud.module.erp.entity;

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
@TableName("erp_account")
@EqualsAndHashCode(callSuper = true)
public class ErpAccountDO extends BaseDO {

    /**
     * 结算账户 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 账户名称
     */
    @TableField("name")
    private String name;

    /**
     * 账户编码
     */
    @TableField("no")
    private String no;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 开启状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 排序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 是否默认
     */
    @TableField("default_status")
    private Boolean defaultStatus;
}
