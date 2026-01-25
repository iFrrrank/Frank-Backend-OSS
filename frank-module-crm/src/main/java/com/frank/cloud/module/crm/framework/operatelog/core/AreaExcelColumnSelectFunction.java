package com.frank.cloud.module.crm.framework.operatelog.core;

import com.frank.cloud.framework.excel.core.function.ExcelColumnSelectFunction;
import com.frank.cloud.framework.ip.Area;
import com.frank.cloud.framework.ip.utils.AreaUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 地区下拉框数据源的 {@link ExcelColumnSelectFunction} 实现类
 */
@Service
public class AreaExcelColumnSelectFunction implements ExcelColumnSelectFunction {

    // 防止和别的模块重名
    public static final String NAME = "getCrmAreaNameList";

    @Override
    public String getName() {
        return NAME;
    }

    @Override
    public List<String> getOptions() {
        // 获取地区下拉数据
        Area area = AreaUtils.getArea(Area.ID_CHINA);
        return AreaUtils.getAreaNodePathList(area.getChildren());
    }
}
