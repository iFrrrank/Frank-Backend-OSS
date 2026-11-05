package com.frank.cloud.module.crm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.framework.mybatis.core.type.LongListTypeHandler;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

@Data
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@TableName(value = "crm_follow_up_record", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class CrmFollowUpRecordDO extends BaseDO {

    /**
     * CRM 跟进记录 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 数据类型
     */
    @TableField("biz_type")
    private Integer bizType;

    /**
     * 数据 Id
     */
    @TableField("biz_id")
    private Long bizId;

    /**
     * 跟进类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 跟进内容
     */
    @TableField("content")
    private String content;

    /**
     * 下次联系时间
     */
    @TableField("next_time")
    private LocalDateTime nextTime;

    /**
     * 图片
     */
    @TableField("pic_urls")
    private String picUrls;

    /**
     * 附件
     */
    @TableField("file_urls")
    private String fileUrls;

    /**
     * 关联的商机 Id 数组
     */
    @TableField(value = "business_ids", typeHandler = LongListTypeHandler.class)
    private List<Long> businessIds;

    /**
     * 关联的联系人 Id 数组
     */
    @TableField(value = "contact_ids", typeHandler = LongListTypeHandler.class)
    private List<Long> contactIds;
}
