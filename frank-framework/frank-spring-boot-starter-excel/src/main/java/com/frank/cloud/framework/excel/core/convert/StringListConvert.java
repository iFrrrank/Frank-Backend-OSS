package com.frank.cloud.framework.excel.core.convert;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.idev.excel.converters.Converter;
import cn.idev.excel.metadata.GlobalConfiguration;
import cn.idev.excel.metadata.data.ReadCellData;
import cn.idev.excel.metadata.data.WriteCellData;
import cn.idev.excel.metadata.property.ExcelContentProperty;

import java.util.Collections;
import java.util.List;

public class StringListConvert implements Converter<List<String>> {

    @Override
    public List<String> convertToJavaData(ReadCellData<?> value, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
        String text = value == null ? null : value.getStringValue();
        if (StrUtil.isBlank(text)) {
            return Collections.emptyList();
        }
        return StrUtil.splitTrim(text.replace('，', ',').replace('、', ',').replace('/', ','), ',');
    }

    @Override
    public WriteCellData<String> convertToExcelData(List<String> value, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
        return new WriteCellData<>(CollUtil.isEmpty(value) ? "" : String.join("/", value));
    }
}
