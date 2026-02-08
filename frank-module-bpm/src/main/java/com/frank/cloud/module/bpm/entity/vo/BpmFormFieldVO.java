package com.frank.cloud.module.bpm.entity.vo;

import lombok.Data;

@Data
public class BpmFormFieldVO {

    /**
     * 字段类型
     */
    private String type;

    /**
     * 字段标识
     */
    private String field;

    /**
     * 字段标题
     */
    private String title;
}
