package com.frank.cloud.module.crm.framework.operatelog.core;

import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.excel.dict.core.DictFrameworkUtils;
import com.mzt.logapi.service.IParseFunction;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import static com.frank.cloud.module.constants.DictTypeConstants.CRM_CUSTOMER_INDUSTRY;

/**
 * 行业的 {@link IParseFunction} 实现类
 */
@Component
@Slf4j
public class CrmCustomerIndustryParseFunction implements IParseFunction {

    public static final String NAME = "getCustomerIndustry";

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
        return DictFrameworkUtils.parseDictDataLabel(CRM_CUSTOMER_INDUSTRY, value.toString());
    }
}
