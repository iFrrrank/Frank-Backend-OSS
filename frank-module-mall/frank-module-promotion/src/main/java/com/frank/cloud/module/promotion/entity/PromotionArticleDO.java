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
@TableName("promotion_article")
@EqualsAndHashCode(callSuper = true)
public class PromotionArticleDO extends BaseDO {

    /**
     * 文章 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 分类 Id
     */
    @TableField("category_id")
    private Long categoryId;

    /**
     * 关联商品 Id
     */
    @TableField("spu_id")
    private Long spuId;

    /**
     * 文章标题
     */
    @TableField("title")
    private String title;

    /**
     * 文章作者
     */
    @TableField("author")
    private String author;

    /**
     * 文章封面图片地址
     */
    @TableField("pic_url")
    private String picUrl;

    /**
     * 文章简介
     */
    @TableField("introduction")
    private String introduction;

    /**
     * 浏览次数
     */
    @TableField("browse_count")
    private Integer browseCount;

    /**
     * 排序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 是否热门(小程序)
     */
    @TableField("recommend_hot")
    private Boolean recommendHot;

    /**
     * 是否轮播图(小程序)
     */
    @TableField("recommend_banner")
    private Boolean recommendBanner;

    /**
     * 文章内容
     */
    @TableField("content")
    private String content;
}
