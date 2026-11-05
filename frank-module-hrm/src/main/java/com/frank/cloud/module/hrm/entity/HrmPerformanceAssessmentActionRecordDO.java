package com.frank.cloud.module.hrm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@ToString
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "hrm_performance_assessment_action_record", autoResultMap = true)
@EqualsAndHashCode(callSuper = true)
public class HrmPerformanceAssessmentActionRecordDO extends BaseDO {

    /**
     * 员工绩效考核动作 Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 员工绩效考核 Id
     */
    @TableField("assessment_id")
    private Long assessmentId;

    /**
     * 员工绩效考核阶段 Id
     */
    @TableField("stage_id")
    private Long stageId;

    /**
     * 操作员工 Id
     */
    @TableField("employee_id")
    private Long employeeId;

    /**
     * 动作类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 动作标题
     */
    @TableField("title")
    private String title;

    /**
     * 动作内容
     */
    @TableField("content")
    private String content;

    /**
     * 附件地址列表
     */
    @TableField(value = "file_urls", typeHandler = JacksonTypeHandler.class)
    private List<String> fileUrls;

    /**
     * 动作完成后的阶段状态
     */
    @TableField("status")
    private Integer status;
}
