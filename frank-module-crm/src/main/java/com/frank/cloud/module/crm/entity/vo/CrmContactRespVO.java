package com.frank.cloud.module.crm.entity.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.frank.cloud.framework.excel.core.annotations.DictFormat;
import com.frank.cloud.framework.excel.core.convert.DictConvert;
import com.frank.cloud.module.constants.DictTypeConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

import static com.frank.cloud.module.constants.DictTypeConstants.USER_SEX;

@Schema(description = "管理后台 - CRM 联系人 Response VO")
@Data
@Accessors(chain = true)
@ToString(callSuper = true)
@ExcelIgnoreUnannotated
public class CrmContactRespVO {

    @Schema(description = "联系人 Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "联系人姓名", example = "Frank")
    @ExcelProperty(value = "联系人姓名", order = 1)
    private String name;

    @Schema(description = "客户 Id", example = "1204")
    private Long customerId;

    @ExcelProperty(value = "客户名称", order = 2)
    @Schema(description = "客户名字", example = "test")
    private String customerName;

    @Schema(description = "最后跟进时间")
    @ExcelProperty(value = "最后跟进时间", order = 6)
    private LocalDateTime contactLastTime;

    @Schema(description = "最后跟进内容")
    @ExcelProperty(value = "最后跟进内容", order = 6)
    private String contactLastContent;

    @Schema(description = "下次联系时间")
    @ExcelProperty(value = "下次联系时间", order = 6)
    private LocalDateTime contactNextTime;

    @Schema(description = "负责人 Id")
    private Long ownerUserId;

    @Schema(description = "负责人名字", example = "2048")
    @ExcelProperty("负责人名字")
    private String ownerUserName;

    @Schema(description = "负责人部门")
    @ExcelProperty("负责人部门")
    private String ownerUserDeptName;

    @Schema(description = "手机号", example = "18899997777")
    @ExcelProperty(value = "手机号", order = 4)
    private String mobile;

    @Schema(description = "电话", example = "18899997777")
    @ExcelProperty(value = "电话", order = 4)
    private String telephone;

    @Schema(description = "电子邮箱", example = "frank@frank.tech.cn")
    @ExcelProperty(value = "邮箱", order = 4)
    private String email;

    @Schema(description = "QQ", example = "123456789")
    @ExcelProperty(value = "QQ", order = 4)
    private Long qq;

    @Schema(description = "微信", example = "123456789")
    @ExcelProperty(value = "微信", order = 4)
    private String wechat;

    @Schema(description = "地区 Id", example = "010203")
    private Integer areaId;

    @Schema(description = "地区名", example = "上海上海市浦东新区")
    @ExcelProperty(value = "地区", order = 5)
    private String areaName;

    @Schema(description = "地址")
    @ExcelProperty(value = "地址", order = 5)
    private String detailAddress;

    @Schema(description = "性别")
    @ExcelProperty(value = "性别", converter = DictConvert.class, order = 3)
    @DictFormat(USER_SEX)
    private Integer sex;

    @Schema(description = "是否关键决策人")
    @ExcelProperty(value = "是否关键决策人", converter = DictConvert.class, order = 3)
    @DictFormat(DictTypeConstants.BOOLEAN_STRING)
    private Boolean master;

    @Schema(description = "职位")
    @ExcelProperty(value = "职位", order = 3)
    private String post;

    @Schema(description = "直属上级", example = "1")
    private Long parentId;

    @Schema(description = "直属上级名", example = "Frank")
    @ExcelProperty(value = "直属上级", order = 4)
    private String parentName;

    @Schema(description = "备注", example = "这是一个备注")
    @ExcelProperty(value = "备注", order = 6)
    private String remark;

    @Schema(description = "创建人", example = "1024")
    private String creator;

    @Schema(description = "创建人名字", example = "test")
    @ExcelProperty(value = "创建人", order = 8)
    private String creatorName;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;
}
