package com.frank.cloud.module.crm.framework.operatelog.core;

import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.excel.dict.core.DictFrameworkUtils;
import com.frank.cloud.module.constants.DictTypeConstants;
import com.mzt.logapi.service.IParseFunction;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 产品状态的 {@link IParseFunction} 实现类
 */
@Component
@Slf4j
public class CrmProductStatusParseFunction implements IParseFunction {

    public static final String NAME = "getProductStatusName";

    @Override
    public boolean executeBefore() {
        return true;
    }

    @Override
    public String functionName() {
        return NAME;
    }

    @Override
    public String apply(Object value) {
        if (StrUtil.isEmptyIfStr(value)) {
            return "";
        }
        return DictFrameworkUtils.parseDictDataLabel(DictTypeConstants.CRM_PRODUCT_STATUS, value.toString());
    }
}
