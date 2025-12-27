package com.frank.cloud.module.infra.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@Accessors(chain = true)
@TableName("infra_codegen_table")
public class InfraCodegenTable implements Serializable {

    private static final long serialVersionUID = 1L;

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
     * 父菜单编号
     */
    @TableField("parent_menu_id")
    private Long parentMenuId;

    /**
     * 主表的编号
     */
    @TableField("master_table_id")
    private Long masterTableId;

    /**
     * 子表关联主表的字段编号
     */
    @TableField("sub_join_column_id")
    private Long subJoinColumnId;

    /**
     * 主表与子表是否一对多
     */
    @TableField("sub_join_many")
    private Boolean subJoinMany;

    /**
     * 树表的父字段编号
     */
    @TableField("tree_parent_column_id")
    private Long treeParentColumnId;

    /**
     * 树表的名字字段编号
     */
    @TableField("tree_name_column_id")
    private Long treeNameColumnId;

    /**
     * 创建者
     */
    @TableField("creator")
    private String creator;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新者
     */
    @TableField("updater")
    private String updater;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    /**
     * 逻辑删除，0：否；1：是
     */
    @TableField("is_deleted")
    private Boolean isDeleted;
}
