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

import java.util.List;

@Data
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@TableName(value = "crm_customer_limit_config", autoResultMap = true)
public class CrmCustomerLimitConfigDO extends BaseDO {

    /**
     * CRM 客户限制配置 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 规则类型，1：拥有客户数限制；2：锁定客户数限制
     */
    @TableField("type")
    private Integer type;

    /**
     * 规则适用人群
     */
    @TableField(value = "user_ids", typeHandler = LongListTypeHandler.class)
    private List<Long> userIds;

    /**
     * 规则适用部门
     */
    @TableField(value = "dept_ids", typeHandler = LongListTypeHandler.class)
    private List<Long> deptIds;

    /**
     * 数量上限
     */
    @TableField("max_count")
    private Integer maxCount;

    /**
     * 成交客户是否占用上限，0：占用；1：不占用
     */
    @TableField("deal_count_enabled")
    private Boolean dealCountEnabled;
}
