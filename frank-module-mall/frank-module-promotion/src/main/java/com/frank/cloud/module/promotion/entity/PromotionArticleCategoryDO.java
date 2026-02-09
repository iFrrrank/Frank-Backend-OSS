package com.frank.cloud.module.promotion.entity;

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
@TableName("promotion_article_category")
@EqualsAndHashCode(callSuper = true)
public class PromotionArticleCategoryDO extends BaseDO {

    /**
     * 文章分类 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 分类名称
     */
    @TableField("name")
    private String name;

    /**
     * 图标地址
     */
    @TableField("pic_url")
    private String picUrl;

    /**
     * 状态
     */
    @TableField("status")
    private Byte status;

    /**
     * 排序
     */
    @TableField("sort")
    private Integer sort;
}
