package com.frank.cloud.framework.excel.dict.core;

import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import lombok.Data;

@Data
public class DictDataRespDTO {

    private String label;

    private String value;

    private String dictType;

    /**
     * 参见 CommonStatusEnum 枚举
     *
     * @see CommonStatusEnum
     */
    private Integer status;
}
