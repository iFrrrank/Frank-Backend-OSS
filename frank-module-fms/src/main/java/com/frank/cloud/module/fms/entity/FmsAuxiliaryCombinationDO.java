package com.frank.cloud.module.fms.entity;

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

import java.util.List;

/**
 * FMS 辅助核算组合 DO
 */
@TableName(value = "fms_assist_combination", autoResultMap = true)
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FmsAuxiliaryCombinationDO extends BaseDO {

    /**
     * 辅助核算组合 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 科目 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsSubjectDO#getId()}
     */
    @TableField("subject_id")
    private Long subjectId;
    /**
     * 账套 Id
     * 关联 {@link com.frank.cloud.module.fms.entity.FmsAccountSetDO#getId()}
     */
    @TableField("account_set_id")
    private Long accountSetId;
    /**
     * 辅助核算项目数组
     */
    @TableField(value = "items", typeHandler = JacksonTypeHandler.class)
    private List<AuxiliaryItem> items;

    /**
     * 辅助核算项目
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AuxiliaryItem {

        /**
         * 辅助核算类别
         * <p>
         * 枚举 {@link com.frank.cloud.module.enums.FmsAuxiliaryTypeEnum}
         */
        private Integer type;
        /**
         * 辅助核算类别 Id
         * <p>
         * 关联 {@link FmsAuxiliaryTypeDO#getId()}
         */
        private Long typeId;
        /**
         * 辅助核算项目编号
         * <p>
         * 关联 {@link FmsAuxiliaryItemDO#getId()}
         */
        private Long itemId;
        /**
         * 辅助核算项目名称快照
         * <p>
         * 关联 {@link FmsAuxiliaryItemDO#getName()}
         */
        private String name;
    }
}
