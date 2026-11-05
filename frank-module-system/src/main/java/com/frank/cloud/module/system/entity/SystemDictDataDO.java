package com.frank.cloud.module.system.entity;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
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
@TableName("system_dict_data")
@EqualsAndHashCode(callSuper = true)
public class SystemDictDataDO extends BaseDO {

    /**
     * 字典数据 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 字典排序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 字典标签
     */
    @TableField("label")
    private String label;

    /**
     * 字典键值
     */
    @TableField("value")
    private String value;

    /**
     * 字典类型
     */
    @TableField("dict_type")
    private String dictType;

    /**
     * 字典数据状态，0：正常；1：停用
     */
    @TableField("status")
    private Integer status;

    /**
     * 颜色类型
     */
    @TableField("color_type")
    private String colorType;

    /**
     * css 样式
     */
    @TableField(value = "css_class", updateStrategy = FieldStrategy.ALWAYS)
    private String cssClass;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
