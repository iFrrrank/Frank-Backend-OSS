package com.frank.cloud.module.hrm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.framework.mybatis.core.query.QueryWrapperX;
import com.frank.cloud.module.hrm.entity.HrmSalarySlipTemplateDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HrmSalarySlipTemplateMapper extends BaseMapperX<HrmSalarySlipTemplateDO> {

    default List<HrmSalarySlipTemplateDO> selectListByDefaultStatusDesc() {
        return selectList(new LambdaQueryWrapperX<HrmSalarySlipTemplateDO>()
                .orderByDesc(HrmSalarySlipTemplateDO::getDefaultStatus)
                .orderByDesc(HrmSalarySlipTemplateDO::getId));
    }

    /**
     * 获取平台级默认工资条模板
     *
     * @return 平台级默认工资条模板
     */
    default HrmSalarySlipTemplateDO selectGlobalDefaultTemplate() {
        return selectOne(new QueryWrapperX<HrmSalarySlipTemplateDO>()
                .eq("tenant_id", 0L)
                .eq("default_status", true)
                .orderByDesc("id")
                .limitN(1));
    }
}
