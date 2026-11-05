package com.frank.cloud.module.bpm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@TableName(value = "bpm_form", autoResultMap = true)
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class BpmFormDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 表单名
     */
    @TableField("name")
    private String name;

    /**
     * 开启状态
     */
    @TableField("status")
    private Byte status;

    /**
     * 表单的配置
     */
    @TableField("conf")
    private String conf;

    /**
     * 表单项的数组
     */
    @TableField(value = "fields", typeHandler = JacksonTypeHandler.class)
    private List<String> fields;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
}
