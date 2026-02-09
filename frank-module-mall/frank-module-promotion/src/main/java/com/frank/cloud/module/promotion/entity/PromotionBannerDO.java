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
@TableName("promotion_banner")
@EqualsAndHashCode(callSuper = true)
public class PromotionBannerDO extends BaseDO {

    /**
     * Banner Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * Banner 标题
     */
    @TableField("title")
    private String title;

    /**
     * 图片 URL
     */
    @TableField("pic_url")
    private String picUrl;

    /**
     * 跳转地址
     */
    @TableField("url")
    private String url;

    /**
     * 活动状态
     */
    @TableField("status")
    private Byte status;

    /**
     * 排序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 位置
     */
    @TableField("position")
    private Byte position;

    /**
     * 描述
     */
    @TableField("memo")
    private String memo;

    /**
     * Banner 点击次数
     */
    @TableField("browse_count")
    private Integer browseCount;
}
