package com.frank.cloud.module.infra.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.frank.cloud.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@TableName("infra_codegen_table")
@EqualsAndHashCode(callSuper = true)
public class InfraCodegenTableDO extends BaseDO {

    /**
     * Id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 数据源配置 Id
     */
    @TableField("data_source_config_id")
    private Long dataSourceConfigId;

    /**
     * 生成场景
     */
    @TableField("scene")
    private Byte scene;

    /**
     * 表名称
     */
    @TableField("table_name")
    private String tableName;

    /**
     * 表描述
     */
    @TableField("table_comment")
    private String tableComment;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 模块名
     */
    @TableField("module_name")
    private String moduleName;

    /**
     * 业务名
     */
    @TableField("business_name")
    private String businessName;

    /**
     * 类名称
     */
    @TableField("class_name")
    private String className;

    /**
     * 类描述
     */
    @TableField("class_comment")
    private String classComment;

    /**
     * 作者
     */
    @TableField("author")
    private String author;

    /**
     * 模板类型
     */
    @TableField("template_type")
    private Byte templateType;

    /**
     * 前端类型
     */
    @TableField("front_type")
    private Byte frontType;

    /**
     * 父菜单 Id
     */
    @TableField("parent_menu_id")
    private Long parentMenuId;

    /**
     * 主表 Id
     */
    @TableField("master_table_id")
    private Long masterTableId;

    /**
     * 子表关联主表的字段 Id
     */
    @TableField("sub_join_column_id")
    private Long subJoinColumnId;

    /**
     * 主表与子表是否一对多
     */
    @TableField("sub_join_many")
    private Boolean subJoinMany;

    /**
     * 树表的父字段 Id
     */
    @TableField("tree_parent_column_id")
    private Long treeParentColumnId;

    /**
     * 树表的名字字段 Id
     */
    @TableField("tree_name_column_id")
    private Long treeNameColumnId;
}
