package com.frank.cloud.module.promotion.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.framework.mybatis.core.type.StringListTypeHandler;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "promotion_diy_template", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class PromotionDiyTemplateDO extends BaseDO {

    /**
     * 装修模板 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 模板名称
     */
    @TableField("name")
    private String name;

    /**
     * 是否使用
     */
    @TableField("used")
    private Boolean used;

    /**
     * 使用时间
     */
    @TableField("used_time")
    private LocalDateTime usedTime;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 预览图
     */
    @TableField(value = "preview_pic_urls", typeHandler = StringListTypeHandler.class)
    private List<String> previewPicUrls;

    /**
     * 模板属性，JSON 格式
     */
    @TableField("property")
    private String property;
}
