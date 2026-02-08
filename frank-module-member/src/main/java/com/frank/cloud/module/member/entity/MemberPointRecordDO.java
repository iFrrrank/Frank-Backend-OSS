package com.frank.cloud.module.member.entity;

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
@TableName("member_point_record")
@EqualsAndHashCode(callSuper = true)
public class MemberPointRecordDO extends BaseDO {

    /**
     * 积分记录 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户 Id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 业务编码
     */
    @TableField("biz_id")
    private String bizId;

    /**
     * 业务类型
     */
    @TableField("biz_type")
    private Integer bizType;

    /**
     * 积分标题
     */
    @TableField("title")
    private String title;

    /**
     * 积分描述
     */
    @TableField("description")
    private String description;

    /**
     * 积分
     */
    @TableField("point")
    private Integer point;

    /**
     * 变动后的积分
     */
    @TableField("total_point")
    private Integer totalPoint;
}
