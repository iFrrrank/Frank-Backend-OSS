package com.frank.cloud.module.bpm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import com.frank.cloud.framework.mybatis.core.type.LongListTypeHandler;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.bpm.entity.vo.BpmModelMetaInfoVO;
import com.frank.cloud.module.enums.BpmModelTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.flowable.engine.repository.ProcessDefinition;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@TableName(value = "bpm_process_definition_info", autoResultMap = true)
public class BpmProcessDefinitionInfoDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 流程定义 Id
     */
    @TableField("process_definition_id")
    private String processDefinitionId;

    /**
     * 流程模型 Id
     */
    @TableField("model_id")
    private String modelId;

    /**
     * 图标
     */
    @TableField("icon")
    private String icon;

    /**
     * 描述
     */
    @TableField("description")
    private String description;

    /**
     * 表单类型
     */
    @TableField("form_type")
    private Byte formType;

    /**
     * 表单 Id
     */
    @TableField("form_id")
    private Long formId;

    /**
     * 表单的配置
     */
    @TableField("form_conf")
    private String formConf;

    /**
     * 表单项的数组
     */
    @TableField(value = "form_fields", typeHandler = JacksonTypeHandler.class)
    private List<String> formFields;

    /**
     * 自定义表单的提交路径
     */
    @TableField("form_custom_create_path")
    private String formCustomCreatePath;

    /**
     * 自定义表单的查看路径
     */
    @TableField("form_custom_view_path")
    private String formCustomViewPath;

    /**
     * 摘要设置
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private BpmModelMetaInfoVO.SummarySetting summarySetting;

    /**
     * 是否可见
     * 目的：如果 false 不可见，则不展示在"发起流程"的列表里
     */
    private Boolean visible;

    /**
     * 可发起用户 Ids
     * 关联 {@link AdminUserRespDTO#getId()} 字段的数组
     * 如果为空，则表示“全部可以发起”！
     * 它和 {@link #visible} 的区别在于：
     * 1. {@link #visible} 只是决定是否可见。即使不可见，还是可以发起
     * 2. startUserIds 决定某个用户是否可以发起。如果该用户不可发起，则他也是不可见的
     */
    // 为了可以使用 find_in_set 进行过滤
    @TableField(typeHandler = LongListTypeHandler.class)
    private List<Long> startUserIds;

    /**
     * 可发起部门编号数组
     * 关联 {@link AdminUserRespDTO#getDeptId()} 字段的数组
     */
    @TableField(typeHandler = LongListTypeHandler.class)
    private List<Long> startDeptIds;

    /**
     * 可管理用户 Ids
     * 关联 {@link AdminUserRespDTO#getId()} 字段的数组
     */
    // 为了可以使用 find_in_set 进行过滤
    @TableField(typeHandler = LongListTypeHandler.class)
    private List<Long> managerUserIds;

    /**
     * 排序值
     */
    private Long sort;

    /**
     * 流程分类编码
     * 关联 {@link BpmCategoryDO#getCode()}
     * 为什么要存储？原因是，{@link ProcessDefinition#getCategory()} 无法设置
     */
    private String category;

    /**
     * 流程模型的类型
     * 枚举 {@link BpmModelTypeEnum}
     */
    private Integer modelType;

    /**
     * SIMPLE 设计器模型数据 json 格式
     * 目的：当使用仿钉钉设计器时。流程模型发布的时候，需要保存流程模型设计器的快照数据。
     */
    private String simpleModel;

    /**
     * 流程 Id 规则
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private BpmModelMetaInfoVO.ProcessIdRule processIdRule;

    /**
     * 标题设置
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private BpmModelMetaInfoVO.TitleSetting titleSetting;

    /**
     * 是否允许撤销审批中的申请
     */
    private Boolean allowCancelRunningProcess;

    /**
     * 自定义打印模板设置
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private BpmModelMetaInfoVO.PrintTemplateSetting printTemplateSetting;

    /**
     * 是否允许审批人撤回任务
     */
    private Boolean allowWithdrawTask;
}
