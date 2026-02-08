package com.frank.cloud.module.system.entity.vo;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.validation.InEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.Size;

@Schema(description = "管理后台 - 字典类型分页列表 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class SystemDictDataPageReqVO extends PageParam {

    @Schema(description = "字典标签", example = "男")
    @Size(max = 100, message = "字典标签长度不能超过 100 个字符")
    private String label;

    @Schema(description = "字典类型，模糊匹配", example = "system_user_sex")
    @Size(max = 100, message = "字典类型类型长度不能超过 100 个字符")
    private String dictType;

    @Schema(description = "展示状态，参见 CommonStatusEnum 枚举类", example = "1")
    @InEnum(value = CommonStatusEnum.class, message = "修改状态必须是 {value}")
    private Integer status;
}
